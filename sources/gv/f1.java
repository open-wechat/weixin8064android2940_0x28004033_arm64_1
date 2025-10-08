package gv;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f256268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(i1 i1Var) {
        super(0);
        this.f256268d = i1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_magic_brand_card_recreate_config, "\n            {\"disconnect_as_crash_frequency_threshold_in_microseconds\": 30000,\n            \"max_crash_limit_before_close_feature\": 3,\n            \"recover_feature_switch_after_in_seconds\": 86400}\n        ", true);
        w0 w0Var = x0.f256348d;
        kotlin.jvm.internal.o.d(strFa);
        x0 x0VarA = w0Var.a(strFa);
        m2.j(this.f256268d.hb(), "hy: getting recreation config " + x0VarA, null);
        return x0VarA;
    }
}
