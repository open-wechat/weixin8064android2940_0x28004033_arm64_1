package com.tencent.mm.plugin.finder.profile.uic;

import android.content.ComponentCallbacks2;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.wallet_core.utils.WCPaySessionInfoRecorder$JsApiPayInfo;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.la0;
import wq4.t41;
import wq4.vi2;

/* loaded from: classes3.dex */
public final class jf extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rf f116997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f116998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f116999f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f117000g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ vi2 f117001h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f117002i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f117003m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf(rf rfVar, sf2.j5 j5Var, String str, String str2, vi2 vi2Var, c75.s0 s0Var, String str3) {
        super(1);
        this.f116997d = rfVar;
        this.f116998e = j5Var;
        this.f116999f = str;
        this.f117000g = str2;
        this.f117001h = vi2Var;
        this.f117002i = s0Var;
        this.f117003m = str3;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String string;
        t41 t41Var = (t41) obj;
        boolean z16 = (t41Var != null ? t41Var.getInteger(3) : 0) == 1 && (t41Var != null ? t41Var.getInteger(2) : 0) == 1;
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            vi2 vi2Var = this.f117001h;
            String string2 = vi2Var.getString(2);
            if (string2 == null) {
                string2 = "";
            }
            jSONObject.put("feedId", string2);
            String string3 = vi2Var.getString(3);
            if (string3 == null) {
                string3 = "";
            }
            jSONObject.put("nonceId", string3);
            string = jSONObject.toString();
        } else {
            string = "";
        }
        kotlin.jvm.internal.o.d(string);
        StringBuilder sb6 = new StringBuilder("profile_shop::");
        rf rfVar = this.f116997d;
        sb6.append(rfVar.getUsername());
        sb6.append("::");
        sb6.append(com.tencent.mm.sdk.platformtools.x8.r0());
        sb6.append(':');
        sf2.b5 b5Var = (sf2.b5) this.f116998e;
        sb6.append(b5Var.f355273d.getString(17));
        sb6.append(":");
        String string4 = sb6.toString();
        String str = "feed.productInfo.product_path_cookie:" + b5Var.f355273d.getString(27);
        String str2 = rfVar.f117287i;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        j11.w0 w0Var = new j11.w0();
        AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
        lf0.g gVar = new lf0.g();
        String string5 = b5Var.f355273d.getString(27);
        if (string5 == null) {
            string5 = "";
        }
        gVar.h("cookies", string5);
        appBrandLaunchReferrer.f72894d = 1;
        appBrandLaunchReferrer.f72897g = gVar.toString();
        w0Var.f275975s = appBrandLaunchReferrer;
        if (z16) {
            w0Var.U = com.tencent.mm.plugin.finder.view.fi.class;
            w0Var.V = string;
        }
        int intExtra = rfVar.getIntent().getIntExtra("report_scene", 0);
        String stringExtra = rfVar.getIntent().getStringExtra("from_user");
        String stringExtra2 = rfVar.getIntent().getStringExtra("key_from_user_name");
        String str3 = this.f116999f;
        if (intExtra == 1 || intExtra == 2) {
            com.tencent.mm.plugin.wallet_core.utils.u0.f170955a.a(str3, new WCPaySessionInfoRecorder$JsApiPayInfo(stringExtra, stringExtra2, 0, "", ""));
        } else if (intExtra == 3) {
            com.tencent.mm.plugin.wallet_core.utils.u0.f170955a.a(str3, new WCPaySessionInfoRecorder$JsApiPayInfo(stringExtra, ""));
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "scene :" + intExtra + " fromUser:" + stringExtra + " fromUserName\uff1a" + stringExtra2, null);
        md2.w wVar = md2.w.f304256a;
        String username = rfVar.getUsername();
        wVar.a(username != null ? username : "", this.f117000g, w0Var);
        la0 la0Var = (la0) b5Var.f355273d.getCustom(9);
        boolean z17 = (la0Var != null ? la0Var.getInteger(5) : 1) == 1;
        String str4 = rfVar.f117287i;
        ComponentCallbacks2 context = rfVar.getContext();
        us4.i.c(new LifecycleScope(str4, context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null, 0, 4, null), null, new Cif(this.f116997d, this.f116998e, this.f117002i, this.f116999f, this.f117003m, string4, this.f117000g, z17, w0Var, null), 1, null);
        return oh5.f0.f319900a;
    }
}
