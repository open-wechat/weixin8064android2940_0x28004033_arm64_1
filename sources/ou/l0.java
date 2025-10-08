package ou;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f322411d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(o0 o0Var) {
        super(0);
        this.f322411d = o0Var;
    }

    @Override // di5.a
    public Object invoke() {
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_magic_brand_card_recreate_config, "\n            {\"disconnect_as_crash_frequency_threshold_in_microseconds\": 30000,\n            \"max_crash_limit_before_close_feature\": 3,\n            \"recover_feature_switch_after_in_seconds\": 86400}\n        ", true);
        d0 d0Var = e0.f322378d;
        kotlin.jvm.internal.o.d(strFa);
        e0 e0VarA = d0Var.a(strFa);
        m2.j(this.f322411d.Ra(), "hy: getting recreation config " + e0VarA, null);
        return e0VarA;
    }
}
