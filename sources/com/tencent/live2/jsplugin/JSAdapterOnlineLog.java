package com.tencent.live2.jsplugin;

import android.text.TextUtils;
import com.tencent.liteav.base.logger.OnlineLoggerAndroid;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.live2.impl.V2TXLiveUtils;
import com.tencent.mapsdk.internal.rv;
import java.net.URLDecoder;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes12.dex */
public class JSAdapterOnlineLog {
    private static final String TAG = "JSAdapterOnlineLog";
    private static volatile JSAdapterOnlineLog instance;
    private OnlineLoggerAndroid mOnlineLogger;
    private OnlineLoggerAndroid.b mLoggerLevel = OnlineLoggerAndroid.b.kApi;
    private int mMaxCacheLogNumber = 10;
    private boolean mIsInitted = false;
    private OnlineLoggerAndroid.a mBusinessName = OnlineLoggerAndroid.a.kLive;
    private int mSDkAppId = 0;
    private String mRoomId = "";
    private String mUserId = "";
    private ConcurrentLinkedQueue<String> mLoggerQueue = new ConcurrentLinkedQueue<>();

    private JSAdapterOnlineLog() {
    }

    private boolean checkNeedInit(OnlineLoggerAndroid.a aVar, int i16, String str, String str2) {
        return (this.mBusinessName == aVar && this.mSDkAppId == i16 && this.mRoomId.equals(str) && this.mUserId.equals(str2)) ? false : true;
    }

    public static JSAdapterOnlineLog getInstance() {
        if (instance == null) {
            synchronized (JSAdapterOnlineLog.class) {
                if (instance == null) {
                    instance = new JSAdapterOnlineLog();
                }
            }
        }
        return instance;
    }

    private void insertCacheLog(String str) {
        while (this.mLoggerQueue.size() >= this.mMaxCacheLogNumber) {
            this.mLoggerQueue.poll();
        }
        this.mLoggerQueue.add(str);
    }

    private void reportCacheLog() {
        if (this.mLoggerQueue.isEmpty()) {
            return;
        }
        while (!this.mLoggerQueue.isEmpty()) {
            this.mOnlineLogger.log(this.mLoggerLevel, this.mLoggerQueue.poll());
        }
    }

    public synchronized void log(String str, boolean z16) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mIsInitted) {
            this.mOnlineLogger.log(this.mLoggerLevel, str);
        } else {
            insertCacheLog(str);
        }
    }

    public synchronized void updateUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            OnlineLoggerAndroid onlineLoggerAndroid = this.mOnlineLogger;
            if (onlineLoggerAndroid != null) {
                onlineLoggerAndroid.destroy();
            }
            this.mOnlineLogger = null;
            this.mIsInitted = false;
            this.mBusinessName = OnlineLoggerAndroid.a.kLive;
            this.mSDkAppId = 0;
            this.mRoomId = "";
            this.mUserId = "";
            return;
        }
        try {
            String strDecode = URLDecoder.decode(str, rv.f32703b);
            OnlineLoggerAndroid.a aVar = OnlineLoggerAndroid.a.kLive;
            if (strDecode.startsWith(V2TXLiveUtils.TRTC_ADDRESS1) || strDecode.startsWith(V2TXLiveUtils.TRTC_ADDRESS2) || strDecode.startsWith("trtc://")) {
                aVar = OnlineLoggerAndroid.a.kTRTC;
            }
            String uRLParams = "0";
            String uRLParams2 = "";
            String uRLParams3 = "";
            if (strDecode.startsWith("rtmp")) {
                uRLParams2 = LiveURLParser.getStreamId(strDecode);
                uRLParams3 = LiveURLParser.getStreamId(strDecode);
            } else if (strDecode.startsWith("trtc://")) {
                uRLParams = LiveURLParser.getURLParams(strDecode, "sdkappid");
                uRLParams3 = LiveURLParser.getURLParams(strDecode, "userId");
                uRLParams2 = LiveURLParser.getStreamId(strDecode);
            } else if (strDecode.startsWith("room://")) {
                uRLParams = LiveURLParser.getURLParams(strDecode, "sdkappid");
                uRLParams2 = LiveURLParser.getURLParams(strDecode, "roomid");
                uRLParams3 = LiveURLParser.getURLParams(strDecode, "userid");
            }
            int i16 = Integer.parseInt(uRLParams);
            if (checkNeedInit(aVar, i16, uRLParams2, uRLParams3)) {
                OnlineLoggerAndroid onlineLoggerAndroid2 = this.mOnlineLogger;
                if (onlineLoggerAndroid2 != null) {
                    onlineLoggerAndroid2.destroy();
                    this.mOnlineLogger = null;
                }
                this.mBusinessName = aVar;
                this.mSDkAppId = i16;
                this.mRoomId = uRLParams2;
                this.mUserId = uRLParams3;
                this.mOnlineLogger = new OnlineLoggerAndroid(aVar, i16, uRLParams2, uRLParams3);
                this.mIsInitted = true;
                reportCacheLog();
            }
        } catch (Exception unused) {
            LiteavLog.e(TAG, "updateUrl fail, url:".concat(String.valueOf(str)));
        }
    }
}
