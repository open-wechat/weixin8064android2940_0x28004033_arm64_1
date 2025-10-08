package om0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f320819d;

    public w(r0 r0Var) {
        this.f320819d = r0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j(this.f320819d.f320795t, "delay check frameDraw: " + this.f320819d.f320777f0, null);
        if (this.f320819d.f320777f0) {
            return;
        }
        m2.e(this.f320819d.f320795t, "after 1000 ms, first frame stil not draw!!!", null);
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxFrameDrawTimeout", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 54L, 1L);
    }
}
