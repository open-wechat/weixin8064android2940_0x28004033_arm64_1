package om0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r0 f320754d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(r0 r0Var) {
        super(0);
        this.f320754d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f320754d;
        m2.j(r0Var.f320795t, "onEncodeEnd: " + r0Var.Y, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 162L, 1L, false);
        jm0.b bVar = r0Var.C;
        if (bVar != null) {
            bVar.e();
        }
        r0Var.g(true);
        return oh5.f0.f319900a;
    }
}
