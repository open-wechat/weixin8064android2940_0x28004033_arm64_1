package om0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class q0 extends de5.b {

    /* renamed from: e */
    public final /* synthetic */ r0 f320763e;

    public q0(r0 r0Var) {
        this.f320763e = r0Var;
    }

    @Override // de5.g
    public String getKey() {
        return "MediaCodecRemuxer#timeoutInvoke";
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.e(this.f320763e.f320795t, "remux error! handing one frame time out ,isInvokeEndCallback:" + this.f320763e.U, null);
        if (this.f320763e.U) {
            return;
        }
        this.f320763e.i(!r0.f320775e0, true);
    }
}
