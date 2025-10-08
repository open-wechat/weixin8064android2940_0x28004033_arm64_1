package av;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f9470d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(a2 a2Var) {
        super(0);
        this.f9470d = a2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf = Boolean.valueOf(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_tl_first_screen_card_info_report, 0) == 1);
        boolean zBooleanValue = boolValueOf.booleanValue();
        m2.j(this.f9470d.f9372d, "openFirstScreenCardExposeReport " + zBooleanValue, null);
        return boolValueOf;
    }
}
