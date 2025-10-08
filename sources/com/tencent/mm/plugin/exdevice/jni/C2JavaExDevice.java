package com.tencent.mm.plugin.exdevice.jni;

import com.tencent.mm.plugin.exdevice.model.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import nh5.a;
import yv1.c;
import yv1.e;
import yv1.f;
import yv1.i;
import yv1.l;
import yv1.m;
import yv1.n;
import yv1.o;
import yv1.p;

/* loaded from: classes10.dex */
public final class C2JavaExDevice {
    private static final String TAG = "MicroMsg.exdevice.C2JavaExDevice";

    public static void C2Java_onStateChange(long j16, int i16, int i17, int i18) {
        a.d(null, i.f439910h);
        m2.j("MicroMsg.exdevice.BTDeviceManager", "onStateChange channelId = " + j16 + " oldState = " + i16 + " newState = " + i17 + " errCode = " + i18, null);
        long jE = i.f439910h.e(j16);
        if (-1 == jE) {
            m2.e("MicroMsg.exdevice.BTDeviceManager", "Cannot find deviceId by channelId", null);
            return;
        }
        e eVar = new e(null);
        eVar.f439892a = jE;
        eVar.f439895d = i18;
        eVar.f439894c = i17;
        eVar.f439893b = i16;
        q3 q3Var = i.f439910h.f439913f;
        a.g(null, q3Var.sendMessage(q3Var.obtainMessage(4, 0, 0, eVar)));
    }

    public static void C2Java_onTaskEnd(long j16, int i16, int i17, String str, byte[] bArr) {
        a.d(null, i.f439910h);
        m2.j("MicroMsg.exdevice.BTDeviceManager", "onTaskEnd taskId = " + j16 + " errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        f fVar = new f();
        fVar.f439898a = j16;
        fVar.f439900c = i17;
        fVar.f439899b = i16;
        fVar.f439901d = str;
        q3 q3Var = i.f439910h.f439913f;
        a.g(null, q3Var.sendMessage(q3Var.obtainMessage(3, 0, 0, fVar)));
    }

    public static boolean connect(long j16) {
        m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "---connect--- aSessionId = %d", Long.valueOf(j16));
        p pVarB = p.b();
        boolean zPost = pVarB.f439951e.post(new n(pVarB, j16));
        if (!zPost) {
            m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "connect: instance.mHandler.post failed!!!", null);
        }
        return zPost;
    }

    public static void createSession(long j16, long j17) {
        m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "---createSession--- aDeviceId = %d, aChannelId = %d", Long.valueOf(j16), Long.valueOf(j17));
        p pVarB = p.b();
        if (pVarB.f439951e.post(new l(pVarB, j16, j17))) {
            return;
        }
        m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "createSession: instance.mHandler.post failed!!!", null);
    }

    public static void destroySession(long j16) {
        m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "---destroySession--- aSessionId = %d", Long.valueOf(j16));
        p pVarB = p.b();
        if (pVarB.f439951e.post(new o(pVarB, j16))) {
            return;
        }
        m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "destroySession: instance.mHandler.post failed!!!", null);
    }

    public static void onAirKissCallback(int i16, int i17) {
        c2.a().b(0, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public static void onDeviceRequest(long j16, short s16, short s17, byte[] bArr, int i16) {
        Object[] objArr = new Object[5];
        objArr[0] = Long.valueOf(j16);
        objArr[1] = Short.valueOf(s16);
        objArr[2] = Short.valueOf(s17);
        objArr[3] = Integer.valueOf(bArr == null ? -1 : bArr.length);
        objArr[4] = Integer.valueOf(i16);
        m2.j("MicroMsg.exdevice.BTDeviceManager", "onDeviceRequest channelId = %d, seq = %d, cmdId =%d, datain len = %d, errCode = %d", objArr);
        a.d(null, i.f439910h);
        m2.j("MicroMsg.exdevice.BTDeviceManager", "onDeviceRequest channelId = " + j16 + " seq = " + ((int) s16) + "cmdId = " + ((int) s17) + "errCode = " + i16, null);
        long jE = i.f439910h.e(j16);
        if (-1 == jE) {
            m2.e("MicroMsg.exdevice.BTDeviceManager", "Cannot find deviceId by channelId", null);
            return;
        }
        c cVar = new c(null);
        cVar.f439884a = jE;
        cVar.f439887d = bArr;
        cVar.f439886c = s17;
        cVar.f439885b = s16;
        q3 q3Var = i.f439910h.f439913f;
        a.g(null, q3Var.sendMessage(q3Var.obtainMessage(5, i16, 0, cVar)));
    }

    public static void onReceiveWCLanDeviceDiscPackage(byte[] bArr) {
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(bArr == null ? 0 : bArr.length);
        m2.j(TAG, "onReceiveWCLanDeviceDiscPackage, dataLen(%d).", objArr);
        c2.a().b(10, bArr);
    }

    public static void onReceiveWCLanDeviceProfile(byte[] bArr) {
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(bArr == null ? 0 : bArr.length);
        m2.j(TAG, "onReceiveWCLanDeviceProfile, data(%d).", objArr);
        c2.a().b(14, bArr);
    }

    public static void onWCLanDeviceConnectStateNotify(String str, int i16) {
        m2.j(TAG, "onWCLanDeviceConnectStateNotify, devclassinfo(%s), stateCode(%d).", str, Integer.valueOf(i16));
        c2.a().b(13, str, Integer.valueOf(i16));
    }

    public static void onWCLanDeviceUdpError(int i16) {
        m2.j(TAG, "onWCLanDeviceUdpError, errCode(%d).", Integer.valueOf(i16));
        c2.a().b(11, Integer.valueOf(i16));
    }

    public static void onWCLanFileTransferUpdate(int i16, byte[] bArr) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(bArr != null ? bArr.length : 0);
        m2.j(TAG, "onWCLanFileTransferUpdate, cmdId(%d), data(%d).", objArr);
        c2.a().b(15, Integer.valueOf(i16), bArr);
    }

    public static void onWCLanReceiveNotify(String str, byte[] bArr) {
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(bArr != null ? bArr.length : 0);
        m2.j(TAG, "onWCLanReceiveNotify, devclassinfo(%s), data(%d).", objArr);
        c2.a().b(16, str, bArr);
    }

    public static void onWCLanReceiveResponse(int i16, byte[] bArr) {
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        objArr[1] = Integer.valueOf(bArr != null ? bArr.length : 0);
        m2.j(TAG, "onWCLanReceiveResponse, cmdId(%d), data(%d).", objArr);
        c2.a().b(12, Integer.valueOf(i16), bArr);
    }

    public static boolean sendData(long j16, byte[] bArr) {
        Object[] objArr = new Object[2];
        objArr[0] = Long.valueOf(j16);
        objArr[1] = Integer.valueOf(bArr != null ? bArr.length : 0);
        m2.j("MicroMsg.exdevice.BluetoothSDKAdapter", "----sendData---- aSessionId = %d, datalength = %d", objArr);
        a.d(null, bArr);
        p pVarB = p.b();
        boolean zPost = pVarB.f439951e.post(new m(pVarB, j16, bArr));
        if (!zPost) {
            m2.e("MicroMsg.exdevice.BluetoothSDKAdapter", "sendData: instance.mHandler.post failed!!!", null);
        }
        return zPost;
    }
}
