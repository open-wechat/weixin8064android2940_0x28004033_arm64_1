package com.tencent.mm.plugin.finder.assist;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class i0 implements pp2.l9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j0 f96750a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.q f96751b;

    public i0(j0 j0Var, di5.q qVar) {
        this.f96750a = j0Var;
        this.f96751b = qVar;
    }

    @Override // pp2.l9
    public boolean a(long j16, long j17, String str, Object obj, int i16) {
        if (!kotlin.jvm.internal.o.b(str, "postChooseShopPromotionLiteAction")) {
            return true;
        }
        di5.q qVar = this.f96751b;
        this.f96750a.getClass();
        if (!(obj instanceof JSONObject)) {
            return true;
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "[postChooseShopPromotionLiteAction] data:" + obj, null);
            String strOptString = ((JSONObject) obj).optString("poiId");
            String strOptString2 = ((JSONObject) obj).optString("productId");
            boolean zOptBoolean = ((JSONObject) obj).optBoolean("multiStorePromotion");
            kotlin.jvm.internal.o.d(strOptString);
            kotlin.jvm.internal.o.d(strOptString2);
            qVar.invoke(strOptString, strOptString2, Boolean.valueOf(zOptBoolean));
            return true;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.ActivityRouter", String.valueOf(e16.getMessage()), null);
            return true;
        }
    }
}
