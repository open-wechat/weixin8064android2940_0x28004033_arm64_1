package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f80732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f80733e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f80734f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f80735g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, JSONObject jSONObject, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        super(1);
        this.f80732d = sVar;
        this.f80733e = jSONObject;
        this.f80734f = lVar;
        this.f80735g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMActivity activity = (MMActivity) obj;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f80734f;
        int i16 = this.f80735g;
        s sVar = this.f80732d;
        activity.mmSetOnActivityResultCallback(new q(lVar, i16, sVar, activity));
        Intent intentC = sVar.C(this.f80733e);
        if (intentC == null) {
            if (lVar != null) {
                lVar.a(i16, sVar.o("fail:invalid data"));
            }
            activity.finish();
        } else {
            oq4.l.n(activity, oa.b.LOCATION, ".ui.RedirectUI", intentC, je.a.a(sVar));
        }
        return f0.f319900a;
    }
}
