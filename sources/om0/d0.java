package om0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f320694d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(r0 r0Var) {
        super(0);
        this.f320694d = r0Var;
    }

    @Override // di5.a
    public Object invoke() throws InterruptedException {
        m2.j(this.f320694d.f320795t, "onDrawFrameOnFrameAvailableFailed!! force use request draw", null);
        this.f320694d.f320779g0 = true;
        im0.g gVar = this.f320694d.B;
        if (gVar != null) {
            gVar.d(false);
        }
        m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxOnFrameAvailableDrawFailed", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(986L, 86L, 1L);
        k kVar = this.f320694d.F;
        if (kVar != null) {
            kVar.f320742q = null;
        }
        return oh5.f0.f319900a;
    }
}
