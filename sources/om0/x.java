package om0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r0 f320835d;

    public x(r0 r0Var) {
        this.f320835d = r0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j(this.f320835d.f320795t, "decode end after 1000, isFinishEncode:" + this.f320835d.f320781h0, null);
        if (this.f320835d.f320781h0) {
            return;
        }
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxEndWithFrameNumberCheckTimeout", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 91L, 1L);
        this.f320835d.f();
    }
}
