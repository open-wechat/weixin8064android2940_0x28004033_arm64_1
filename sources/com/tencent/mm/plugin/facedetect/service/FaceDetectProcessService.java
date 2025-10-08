package com.tencent.mm.plugin.facedetect.service;

import android.content.Intent;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.os.SystemClock;
import com.tencent.mm.plugin.facedetect.FaceProNative;
import com.tencent.mm.plugin.facedetect.model.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.service.MMService;
import mz1.e;
import mz1.f;

/* loaded from: classes13.dex */
public class FaceDetectProcessService extends MMService {

    /* renamed from: i, reason: collision with root package name */
    public z f94510i;

    /* renamed from: m, reason: collision with root package name */
    public Messenger f94511m;

    /* renamed from: n, reason: collision with root package name */
    public f f94512n;

    public FaceDetectProcessService() {
        new e(this);
        this.f94510i = null;
        this.f94511m = null;
        this.f94512n = null;
    }

    @Override // com.tencent.mm.service.MMService
    public String b() {
        return "MicroMsg.FaceDetectProcessService";
    }

    @Override // com.tencent.mm.service.MMService
    public IBinder c(Intent intent) {
        m2.j("MicroMsg.FaceDetectProcessService", "service onBind hashCode: %d", Integer.valueOf(hashCode()));
        return new e(this);
    }

    @Override // com.tencent.mm.service.MMService
    public void d() {
        m2.j("MicroMsg.FaceDetectProcessService", "service onCreate hashCode: %d", Integer.valueOf(hashCode()));
        super.d();
        this.f94510i = new z();
    }

    @Override // com.tencent.mm.service.MMService
    public void e() {
        m2.j("MicroMsg.FaceDetectProcessService", "service onDestroy", null);
        super.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1  */
    @Override // com.tencent.mm.service.MMService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int g(android.content.Intent r12, int r13, int r14) throws android.os.RemoteException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.facedetect.service.FaceDetectProcessService.g(android.content.Intent, int, int):int");
    }

    @Override // com.tencent.mm.service.MMService
    public boolean h(Intent intent) {
        m2.j("MicroMsg.FaceDetectProcessService", "service onUnbind", null);
        super.h(intent);
        return false;
    }

    public final void j(int i16, int i17) {
        m2.j("MicroMsg.FaceDetectProcessService", "replyToClient requestCode: %d, resultCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        Message message = new Message();
        message.what = i16;
        message.arg1 = i17;
        k(message);
    }

    public final void k(Message message) throws RemoteException {
        try {
            if (this.f94511m != null) {
                m2.j("MicroMsg.FaceDetectProcessService", "serivce send msg to client: %d, msg: %s, client hashCode: %d", Integer.valueOf(message.what), message.toString(), Integer.valueOf(this.f94511m.hashCode()));
                this.f94511m.send(message);
            }
        } catch (RemoteException e16) {
            m2.n("MicroMsg.FaceDetectProcessService", e16, "", new Object[0]);
        }
    }

    public FaceProNative.FaceResult l() {
        z zVar = this.f94510i;
        if (zVar.f94509a == null) {
            m2.e("MicroMsg.FaceDetectNativeManager", "hy: release out not init", null);
            return null;
        }
        try {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            FaceProNative.FaceResult faceResultEngineReleaseOut = zVar.f94509a.engineReleaseOut();
            m2.j("MicroMsg.FaceDetectNativeManager", "hy: uninitialize result : %d, using: %d ms", Integer.valueOf(faceResultEngineReleaseOut.result), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            zVar.f94509a = null;
            return faceResultEngineReleaseOut;
        } catch (Throwable th6) {
            m2.n("MicroMsg.FaceDetectNativeManager", th6, "hy: face lib release crash!!!", new Object[0]);
            zVar.f94509a.engineRelease();
            zVar.f94509a = null;
            return null;
        }
    }
}
