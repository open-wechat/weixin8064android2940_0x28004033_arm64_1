package fk;

import com.eclipsesource.mmv8.SharedV8ArrayBuffer;

/* loaded from: classes8.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f230029d;

    public l0(m0 m0Var) {
        this.f230029d = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SharedV8ArrayBufferMgr", "SharedBuffer do release", null);
        SharedV8ArrayBuffer sharedV8ArrayBuffer = this.f230029d.f230043d;
        if (sharedV8ArrayBuffer == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SharedV8ArrayBufferMgr", "SharedBuffer do release mV8Buffer null", null);
        } else {
            sharedV8ArrayBuffer.manualRelease();
        }
    }
}
