package com.tencent.tmassistantsdk.downloadclient;

import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.tmassistantsdk.util.ParamPair;
import com.tencent.tmassistantsdk.util.TMLog;
import ee5.b;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class TMAssistantDownloadSDKMessageThread extends q3 {
    private static TMAssistantDownloadSDKMessageThread mInstance = null;
    private static HandlerThread mMessagehandlerThread = null;
    private static final int postActionResult = 4;
    private static final int postSDKServiceInvalidMessage = 3;
    private static final int postTaskProgressChangedMessage = 2;
    private static final int postTaskStateChangedMessage = 1;

    private TMAssistantDownloadSDKMessageThread(b bVar) {
        super(bVar);
    }

    public static synchronized TMAssistantDownloadSDKMessageThread getInstance() {
        if (mInstance == null) {
            mInstance = new TMAssistantDownloadSDKMessageThread(b.a("TMAssistantDownloadSDKMessageThread"));
        }
        return mInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 == 1) {
            ParamPair paramPair = (ParamPair) message.obj;
            TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient = (TMAssistantDownloadSDKClient) paramPair.mFirstParam;
            ITMAssistantDownloadSDKClientListener iTMAssistantDownloadSDKClientListener = (ITMAssistantDownloadSDKClientListener) paramPair.mSecondParam;
            Bundle data = message.getData();
            String string = data.getString("url");
            int i17 = data.getInt("state");
            int i18 = data.getInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE);
            String string2 = data.getString(OpenSDKTool4Assistant.EXTRA_ERROR_MSG);
            boolean z16 = data.getBoolean("hasChangeUrl");
            boolean z17 = data.getBoolean("autoRetry");
            if (iTMAssistantDownloadSDKClientListener != null) {
                iTMAssistantDownloadSDKClientListener.OnDownloadSDKTaskStateChanged(tMAssistantDownloadSDKClient, string, i17, i18, string2, z16, z17);
                return;
            }
            return;
        }
        if (i16 == 2) {
            ParamPair paramPair2 = (ParamPair) message.obj;
            TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient2 = (TMAssistantDownloadSDKClient) paramPair2.mFirstParam;
            ITMAssistantDownloadSDKClientListener iTMAssistantDownloadSDKClientListener2 = (ITMAssistantDownloadSDKClientListener) paramPair2.mSecondParam;
            Bundle data2 = message.getData();
            String string3 = data2.getString("url");
            long j16 = data2.getLong("receiveDataLen");
            long j17 = data2.getLong("totalDataLen");
            if (iTMAssistantDownloadSDKClientListener2 != null) {
                iTMAssistantDownloadSDKClientListener2.OnDownloadSDKTaskProgressChanged(tMAssistantDownloadSDKClient2, string3, j16, j17);
                return;
            }
            return;
        }
        if (i16 == 3) {
            ParamPair paramPair3 = (ParamPair) message.obj;
            TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient3 = (TMAssistantDownloadSDKClient) paramPair3.mFirstParam;
            ITMAssistantDownloadSDKClientListener iTMAssistantDownloadSDKClientListener3 = (ITMAssistantDownloadSDKClientListener) paramPair3.mSecondParam;
            if (iTMAssistantDownloadSDKClientListener3 != null) {
                iTMAssistantDownloadSDKClientListener3.OnDwonloadSDKServiceInvalid(tMAssistantDownloadSDKClient3);
                return;
            }
            return;
        }
        if (i16 != 4) {
            return;
        }
        ParamPair paramPair4 = (ParamPair) message.obj;
        byte[] bArr = (byte[]) paramPair4.mFirstParam;
        ArrayList arrayList = (ArrayList) paramPair4.mSecondParam;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IAssistantOnActionListener iAssistantOnActionListener = (IAssistantOnActionListener) it.next();
                if (iAssistantOnActionListener != null) {
                    iAssistantOnActionListener.onActionResult(bArr);
                }
            }
        }
    }

    public void postActionResult(byte[] bArr, ArrayList<IAssistantOnActionListener> arrayList) {
        if (bArr == null || arrayList == null) {
            return;
        }
        Message messageObtainMessage = getInstance().obtainMessage();
        messageObtainMessage.what = 4;
        messageObtainMessage.obj = new ParamPair(bArr, arrayList);
        messageObtainMessage.sendToTarget();
    }

    public void postSDKServiceInvalidMessage(TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient, ITMAssistantDownloadSDKClientListener iTMAssistantDownloadSDKClientListener) {
        if (iTMAssistantDownloadSDKClientListener == null || tMAssistantDownloadSDKClient == null) {
            return;
        }
        Message messageObtainMessage = getInstance().obtainMessage();
        messageObtainMessage.what = 3;
        messageObtainMessage.obj = new ParamPair(tMAssistantDownloadSDKClient, iTMAssistantDownloadSDKClientListener);
        messageObtainMessage.sendToTarget();
    }

    public void postTaskProgressChangedMessage(TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient, ITMAssistantDownloadSDKClientListener iTMAssistantDownloadSDKClientListener, String str, long j16, long j17) {
        if (iTMAssistantDownloadSDKClientListener == null || tMAssistantDownloadSDKClient == null) {
            TMLog.i("TMAssistantDownloadSDKMessageThread", "listenr:" + iTMAssistantDownloadSDKClientListener + " === sdkClient" + tMAssistantDownloadSDKClient);
            return;
        }
        Message messageObtainMessage = getInstance().obtainMessage();
        messageObtainMessage.what = 2;
        messageObtainMessage.obj = new ParamPair(tMAssistantDownloadSDKClient, iTMAssistantDownloadSDKClientListener);
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putLong("receiveDataLen", j16);
        bundle.putLong("totalDataLen", j17);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }

    public void postTaskStateChangedMessage(TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient, ITMAssistantDownloadSDKClientListener iTMAssistantDownloadSDKClientListener, String str, int i16, int i17, String str2, boolean z16, boolean z17) {
        if (iTMAssistantDownloadSDKClientListener == null || tMAssistantDownloadSDKClient == null) {
            return;
        }
        Message messageObtainMessage = getInstance().obtainMessage();
        messageObtainMessage.what = 1;
        messageObtainMessage.obj = new ParamPair(tMAssistantDownloadSDKClient, iTMAssistantDownloadSDKClientListener);
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putInt("state", i16);
        bundle.putInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, i17);
        bundle.putString(OpenSDKTool4Assistant.EXTRA_ERROR_MSG, str2);
        bundle.putBoolean("hasChangeUrl", z16);
        bundle.putBoolean("autoRetry", z17);
        messageObtainMessage.setData(bundle);
        messageObtainMessage.sendToTarget();
    }
}
