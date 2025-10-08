package com.tencent.wxmm;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class v2service {
    private static final String TAG = "WXMM.Voip";
    private byte _hellAccFlag_;
    private IVoipCallBack mUiCallBack = null;
    public int defaultWidth = 704;
    public int defaultHeight = 544;
    public byte[] remoteImgBuffer = null;
    public byte[] callbackOutData = null;
    public int field_remoteImgLength = 0;
    public int field_remoteImgHeight = 0;
    public int field_remoteImgWidth = 0;
    public int field_remoteScreenImgLength = 0;
    public int field_remoteScreenImgWidth = 0;
    public int field_remoteScreenImgHeight = 0;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("c++_shared");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/wxmm/v2service", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/wxmm/v2service", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add("marsbridgexlog");
        Object obj2 = new Object();
        Collections.reverse(arrayList2);
        a.d(obj2, arrayList2.toArray(), "com/tencent/wxmm/v2service", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList2.get(0));
        a.f(obj2, "com/tencent/wxmm/v2service", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add("marsbridgenetwork");
        Object obj3 = new Object();
        Collections.reverse(arrayList3);
        a.d(obj3, arrayList3.toArray(), "com/tencent/wxmm/v2service", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList3.get(0));
        a.f(obj3, "com/tencent/wxmm/v2service", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add("voipService");
        Object obj4 = new Object();
        Collections.reverse(arrayList4);
        a.d(obj4, arrayList4.toArray(), "com/tencent/wxmm/v2service", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList4.get(0));
        a.f(obj4, "com/tencent/wxmm/v2service", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
    }

    private native int Init(byte[] bArr, int i16);

    private native int UnInit();

    public native int Accept(int i16);

    public native int Ack();

    public byte[] ByteArrayCallbackFromVoipSDK(int i16, int i17, byte[] bArr) {
        IVoipCallBack iVoipCallBack = this.mUiCallBack;
        if (iVoipCallBack != null) {
            return iVoipCallBack.callBackFromVoip2(i16, i17, bArr);
        }
        return null;
    }

    public native int Hangup(int i16);

    public int InitSDK(byte[] bArr, int i16, IVoipCallBack iVoipCallBack) throws IOException {
        this.mUiCallBack = iVoipCallBack;
        this.remoteImgBuffer = new byte[((this.defaultWidth * this.defaultHeight) * 3) / 2];
        int iInit = Init(bArr, i16);
        v2helper.Logd(TAG, "protocal init ret :" + iInit + " " + i16);
        return iInit;
    }

    public int IntCallbackFromVoipSDK(int i16, int i17, byte[] bArr) {
        IVoipCallBack iVoipCallBack = this.mUiCallBack;
        if (iVoipCallBack == null) {
            return 0;
        }
        iVoipCallBack.callBackFromVoip1(i16, i17, bArr);
        return 0;
    }

    public native int Invite(int i16, byte[] bArr, int i17, int i18);

    public native int OnNetworkChange(int i16);

    public native int RecvNotify(byte[] bArr, int i16, int i17);

    public native int SwitchAVCmd(int i16);

    public int UninitSDK() {
        this.mUiCallBack = null;
        UnInit();
        return 0;
    }

    public native int UpdateAuthKey(byte[] bArr, int i16);

    public native int playCallback(byte[] bArr, int i16);

    public native int recordCallback(byte[] bArr, int i16);

    public int setAppCmd(int i16) throws IOException {
        int appCmd = setAppCmd(i16, new byte[]{0}, 1);
        if (appCmd < 0) {
            v2helper.Logd(TAG, "setAppCmd: type:" + appCmd + ":ret:" + appCmd);
        }
        return appCmd;
    }

    public native int setAppCmd(int i16, byte[] bArr, int i17);

    public native int videoDecode(byte[] bArr);

    public native int videoEncodeToSend(byte[] bArr, int i16, int i17, int i18, int i19);
}
