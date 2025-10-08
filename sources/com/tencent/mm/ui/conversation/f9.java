package com.tencent.mm.ui.conversation;

import android.app.Activity;
import com.tencent.mm.R;
import org.json.JSONObject;
import wq4.mp4;
import wq4.vi2;

/* loaded from: classes7.dex */
public final class f9 implements p5 {

    /* renamed from: a, reason: collision with root package name */
    public static final f9 f194796a = new f9();

    @Override // com.tencent.mm.ui.conversation.p5
    public boolean a(x8 context, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(context, "context");
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuQuickBubbleDefaultHandler", "handle, can not, customExtraInfo is null", null);
            return false;
        }
        nx4.c cVar = context.f195297a;
        mp4 mp4Var = context.f195298b;
        byte[] bArr = context.f195299c;
        boolean zOptBoolean = jSONObject.optBoolean("isOrderMsg");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("orderParam");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("orderID") : null;
        boolean zOptBoolean2 = jSONObject.optBoolean("isProductMsg");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("productParam");
        String strOptString2 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("productID") : null;
        String strOptString3 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("finderUsername") : null;
        String strOptString4 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("ecSource") : null;
        if (strOptString != null && zOptBoolean) {
            rn0.q qVar = new rn0.q();
            qVar.f347423f = mp4Var.f405076e;
            qVar.f347435i = 96;
            qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
            qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f48243gj0);
            ((com.tencent.mm.feature.finder.live.j6) ((s00.b1) bv4.n0.c(s00.b1.class))).ya(context.f195297a.g(), strOptString, new d9(qVar, cVar));
            return true;
        }
        if (zOptBoolean2) {
            if (!(strOptString2 == null || strOptString2.length() == 0)) {
                vi2 vi2Var = new vi2();
                vi2Var.set(7, strOptString2);
                vi2Var.set(17, strOptString4);
                vi2Var.set(1, strOptString3);
                s00.b1 b1Var = (s00.b1) bv4.n0.c(s00.b1.class);
                Activity activityG = context.f195297a.g();
                kotlin.jvm.internal.o.f(activityG, "getContext(...)");
                e9 e9Var = new e9(vi2Var, cVar, context);
                ((com.tencent.mm.feature.finder.live.j6) b1Var).getClass();
                md2.w.k(md2.w.f304256a, activityG, vi2Var, e9Var, false, 0, 24, null);
                return true;
            }
        }
        rn0.q qVar2 = new rn0.q();
        qVar2.f347423f = mp4Var.f405076e;
        qVar2.f347435i = 33;
        String str = mp4Var.f405082n;
        if (str == null) {
            str = "";
        }
        qVar2.f347430g2 = str;
        qVar2.f347426f2 = mp4Var.f405077f;
        String str2 = mp4Var.f405081m;
        if (str2 == null) {
            str2 = "";
        }
        qVar2.f347434h2 = str2;
        qVar2.f347494w2 = mp4Var.f405085q;
        qVar2.f347498x2 = mp4Var.f405086r;
        String str3 = mp4Var.f405087s;
        if (str3 == null) {
            str3 = "";
        }
        qVar2.f347442j2 = str3;
        qVar2.f347438i2 = 2;
        String str4 = mp4Var.f405090v;
        if (str4 == null) {
            str4 = "";
        }
        qVar2.f347439j = str4;
        String str5 = mp4Var.f405084p;
        if (str5 == null) {
            str5 = "";
        }
        qVar2.f347502y2 = str5;
        qVar2.I1 = "wxapp_" + mp4Var.f405081m + mp4Var.f405089u;
        String str6 = mp4Var.f405082n;
        if (str6 == null) {
            str6 = "";
        }
        qVar2.f347487v = str6;
        String str7 = mp4Var.f405083o;
        if (str7 == null) {
            str7 = "";
        }
        qVar2.f347491w = str7;
        c9 c9Var = new c9();
        String str8 = mp4Var.f405081m;
        c9Var.f194715e = str8 != null ? str8 : "";
        c9Var.f194714d = qVar2;
        c9Var.f194719i = mp4Var.f405076e;
        c9Var.f194717g = mp4Var.f405078g;
        c9Var.f194716f = mp4Var.f405080i;
        c9Var.f194718h = cVar.v();
        c9Var.f194720m = mp4Var.f405079h;
        c9Var.f194721n = bArr;
        ((rd5.t0) rd5.t0.f344539d).g(c9Var);
        return true;
    }
}
