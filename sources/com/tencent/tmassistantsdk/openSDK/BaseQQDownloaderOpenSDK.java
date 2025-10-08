package com.tencent.tmassistantsdk.openSDK;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.tencent.tmassistantsdk.channel.TMAssistantSDKChannel;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import ie0.a;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class BaseQQDownloaderOpenSDK {
    protected static final String TAG = "BaseQQDownloaderOpenSDK";
    private byte _hellAccFlag_;
    protected int sdkAPILevel = 1;
    protected Context mContext = null;
    protected String hostPackageName = null;
    protected int hostVersionCode = 0;
    protected TMAssistantSDKChannel sdkChannel = new TMAssistantSDKChannel();
    protected ReferenceQueue<ITMQQDownloaderOpenSDKListener> mListenerQueue = new ReferenceQueue<>();
    protected ArrayList<WeakReference<ITMQQDownloaderOpenSDKListener>> mWeakListenerArrayList = new ArrayList<>();

    public static int getQQDownloadApiLevel(Context context) throws PackageManager.NameNotFoundException {
        Bundle bundle;
        if (context == null) {
            return 0;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.tencent.android.qqdownloader", 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null) {
                return 0;
            }
            return bundle.getInt("com.tencent.android.qqdownloader.sdk.apilevel");
        } catch (Exception unused) {
            TMLog.i(TAG, "packagename not found\uff01");
            return 0;
        }
    }

    public abstract long addDownloadTaskFromAppDetail(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17);

    public abstract long addDownloadTaskFromAuthorize(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, String str);

    public abstract long addDownloadTaskFromTaskList(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17);

    public long addDownloadTaskFromWebview(String str) {
        HashMap map = new HashMap();
        map.put("url", str);
        String intentUriPath = formatIntentUriPath(5, map);
        long jCurrentTimeMillis = System.currentTimeMillis();
        TMLog.i(TAG, "addDownloadTaskFromTaskList,hostPackageName=" + this.hostPackageName + "; hostVersionCode=" + this.hostVersionCode + "; hostUserIdentity=; dataItemType=0;dataItemAction=" + intentUriPath);
        return this.sdkChannel.AddDataItem(this.hostPackageName, this.hostVersionCode, "", 0, intentUriPath, jCurrentTimeMillis, jCurrentTimeMillis + 300000, 0, null);
    }

    public long buildAddDBData(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17, String str, String str2, int i16) {
        Map<String, String> mapParams;
        if (TextUtils.isEmpty(str2)) {
            mapParams = formatMapParams(tMQQDownloaderOpenSDKParam, z16, z17);
        } else {
            mapParams = formatMapParams(tMQQDownloaderOpenSDKParam, true, true);
            mapParams.put("verifytype", str2);
        }
        String intentUriPath = formatIntentUriPath(i16, mapParams);
        long jCurrentTimeMillis = System.currentTimeMillis();
        TMLog.i(TAG, "addDownloadTaskFromTaskList,hostPackageName=" + this.hostPackageName + "; hostVersionCode=" + this.hostVersionCode + "; hostUserIdentity=; dataItemType=0;dataItemAction=" + intentUriPath);
        return this.sdkChannel.AddDataItem(this.hostPackageName, this.hostVersionCode, "", 0, intentUriPath, jCurrentTimeMillis, jCurrentTimeMillis + 300000, 0, null);
    }

    public int checkQQDownloaderInstalled() throws Exception {
        Context context = this.mContext;
        if (context == null) {
            throw new Exception("you must initial openSDK,by calling initQQDownloaderOpenSDK method!");
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                if (packageManager.getPackageInfo("com.tencent.android.qqdownloader", 0) != null) {
                    return this.sdkAPILevel > GlobalUtil.getInstance().getQQDownloaderAPILevel() ? 2 : 0;
                }
                return 1;
            } catch (PackageManager.NameNotFoundException unused) {
                TMLog.i(TAG, "packagename not found\uff01");
            }
        }
        return 1;
    }

    public abstract void destroyQQDownloaderOpenSDK();

    public String formatEncryptUrl(String str) {
        return "tmast://encrypt?encryptdata=" + URLEncoder.encode(OpenSDKTool4Assistant.encryptUri(str));
    }

    public String formatIntentUriPath(int i16, Map<String, String> map) {
        String str;
        if (i16 != 1) {
            str = "appdetails";
            if (i16 != 2 && i16 != 3) {
                if (i16 == 4) {
                    str = "updatedownload";
                } else if (i16 == 5) {
                    str = "webview";
                }
            }
        } else {
            str = "download";
        }
        String str2 = "tpmast://" + str + "?";
        String str3 = "";
        if (map != null && map.size() > 0) {
            int i17 = 0;
            String str4 = "";
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                    str4 = str4 + (i17 <= 0 ? "" : "&") + key + "=" + URLEncoder.encode(value);
                }
                i17++;
            }
            str3 = str4;
        }
        String str5 = str2 + str3;
        TMLog.i(TAG, "path:" + str5);
        return formatEncryptUrl(str5);
    }

    public Map<String, String> formatMapParams(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, boolean z16, boolean z17) {
        String oplist = formatOplist(z16, z17);
        HashMap map = new HashMap();
        map.put("hostpname", this.hostPackageName);
        map.put("hostversioncode", String.valueOf(this.hostVersionCode));
        map.put("sngappid", tMQQDownloaderOpenSDKParam.SNGAppId);
        map.put("appid", tMQQDownloaderOpenSDKParam.taskAppId);
        map.put("apkid", tMQQDownloaderOpenSDKParam.taskApkId);
        map.put("pname", tMQQDownloaderOpenSDKParam.taskPackageName);
        map.put(OpenSDKTool4Assistant.EXTRA_VIA, tMQQDownloaderOpenSDKParam.via);
        map.put("uin", tMQQDownloaderOpenSDKParam.uin);
        map.put("uintype", tMQQDownloaderOpenSDKParam.uinType);
        map.put("versioncode", String.valueOf(tMQQDownloaderOpenSDKParam.taskVersion));
        map.put("oplist", oplist);
        map.put("channelid", tMQQDownloaderOpenSDKParam.channelId);
        map.put("actionflag", tMQQDownloaderOpenSDKParam.actionFlag);
        map.put("sdkid", tMQQDownloaderOpenSDKParam.sdkId);
        return map;
    }

    public String formatOplist(boolean z16, boolean z17) {
        return (z16 && z17) ? "1;2" : z17 ? "2" : z16 ? "1" : "";
    }

    public abstract TMAssistantDownloadTaskInfo getDownloadTaskState(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam);

    public abstract void initQQDownloaderOpenSDK(Context context);

    public void onStateChanged(TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, int i16, int i17, String str) {
        Iterator<WeakReference<ITMQQDownloaderOpenSDKListener>> it = this.mWeakListenerArrayList.iterator();
        while (it.hasNext()) {
            ITMQQDownloaderOpenSDKListener iTMQQDownloaderOpenSDKListener = it.next().get();
            if (iTMQQDownloaderOpenSDKListener == null) {
                TMLog.i(TAG, "onDownloadStateChanged listener = null");
            } else {
                iTMQQDownloaderOpenSDKListener.OnDownloadTaskStateChanged(tMQQDownloaderOpenSDKParam, i16, i17, str);
            }
        }
    }

    public boolean registerListener(ITMQQDownloaderOpenSDKListener iTMQQDownloaderOpenSDKListener) {
        if (iTMQQDownloaderOpenSDKListener == null) {
            return false;
        }
        while (true) {
            Reference<? extends ITMQQDownloaderOpenSDKListener> referencePoll = this.mListenerQueue.poll();
            if (referencePoll == null) {
                break;
            }
            this.mWeakListenerArrayList.remove(referencePoll);
        }
        Iterator<WeakReference<ITMQQDownloaderOpenSDKListener>> it = this.mWeakListenerArrayList.iterator();
        while (it.hasNext()) {
            if (it.next().get() == iTMQQDownloaderOpenSDKListener) {
                return true;
            }
        }
        this.mWeakListenerArrayList.add(new WeakReference<>(iTMQQDownloaderOpenSDKListener, this.mListenerQueue));
        return true;
    }

    public boolean removeDownloadTask(long j16) {
        if (j16 >= 0) {
            return this.sdkChannel.delDataItem(j16);
        }
        return false;
    }

    public abstract void startToAuthorized(Context context, TMQQDownloaderOpenSDKParam tMQQDownloaderOpenSDKParam, String str);

    public void startToDownloadTaskList(Context context) throws Exception {
        if (context == null) {
            throw new Exception("you must input an application or activity context!");
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("tmast://download?hostpname=" + this.hostPackageName + "&hostversion=" + this.hostVersionCode));
        if (context instanceof Application) {
            intent.addFlags(268435456);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(context, arrayList.toArray(), "com/tencent/tmassistantsdk/openSDK/BaseQQDownloaderOpenSDK", "startToDownloadTaskList", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        a.f(context, "com/tencent/tmassistantsdk/openSDK/BaseQQDownloaderOpenSDK", "startToDownloadTaskList", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public abstract void startToWebView(Context context, String str);

    public boolean unregisterListener(ITMQQDownloaderOpenSDKListener iTMQQDownloaderOpenSDKListener) {
        if (iTMQQDownloaderOpenSDKListener == null) {
            return false;
        }
        Iterator<WeakReference<ITMQQDownloaderOpenSDKListener>> it = this.mWeakListenerArrayList.iterator();
        while (it.hasNext()) {
            if (it.next().get() == iTMQQDownloaderOpenSDKListener) {
                it.remove();
                return true;
            }
        }
        return false;
    }

    public long buildAddDBData(byte[] bArr) {
        if (bArr == null) {
            return -1L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return this.sdkChannel.AddDataItem(null, 0, null, 0, null, jCurrentTimeMillis, jCurrentTimeMillis + 300000, 1, bArr);
    }
}
