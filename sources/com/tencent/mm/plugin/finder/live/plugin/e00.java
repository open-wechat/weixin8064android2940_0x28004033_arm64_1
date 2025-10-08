package com.tencent.mm.plugin.finder.live.plugin;

import org.json.JSONException;
import org.json.JSONObject;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class e00 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i00 f106449d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f106450e;

    /* renamed from: f */
    public final /* synthetic */ ym2 f106451f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e00(i00 i00Var, rv1 rv1Var, ym2 ym2Var) {
        super(1);
        this.f106449d = i00Var;
        this.f106450e = rv1Var;
        this.f106451f = ym2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        com.tencent.mm.plugin.finder.view.wb couponCallback = (com.tencent.mm.plugin.finder.view.wb) obj;
        kotlin.jvm.internal.o.g(couponCallback, "couponCallback");
        i00 i00Var = this.f106449d;
        if (i00Var.f106940t) {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            String string = this.f106450e.getString(4);
            String string2 = this.f106451f.getString(1);
            p0Var.getClass();
            JSONObject jSONObject = new JSONObject();
            yc2.u3 u3Var = yc2.u3.f434607e;
            jSONObject.put("commerceAction", 1014);
            if (string == null) {
                string = "";
            }
            jSONObject.put("noticeid", string);
            if (string2 == null) {
                string2 = "";
            }
            jSONObject.put("coupon_id", string2);
            yc2.p0.Ma(p0Var, yc2.q3.f434379s, String.valueOf(jSONObject), 0L, null, null, null, null, null, 252, null);
        }
        ym2 ym2Var = couponCallback.f125251a;
        wq4.l1 l1Var = (wq4.l1) ym2Var.getCustom(19);
        if (l1Var != null) {
            com.tencent.mm.plugin.finder.assist.a.b(l1Var);
        }
        rv1 rv1Var = i00Var.f106938r;
        if (rv1Var != null) {
            md2.o.d(rv1Var, ym2Var);
        }
        i00Var.c();
        return oh5.f0.f319900a;
    }
}
