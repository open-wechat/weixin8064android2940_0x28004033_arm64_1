package ca1;

import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.platformtools.x8;
import h21.m3;
import xp4.l3;

/* loaded from: classes7.dex */
public class m1 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ vn0.d f21183e;

    /* renamed from: f */
    public final /* synthetic */ String f21184f;

    /* renamed from: g */
    public final /* synthetic */ int f21185g;

    /* renamed from: h */
    public final /* synthetic */ long f21186h;

    /* renamed from: i */
    public final /* synthetic */ String f21187i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(o1 o1Var, int i16, l3 l3Var, vn0.d dVar, String str, int i17, long j16, String str2) {
        super(i16, l3Var);
        this.f21183e = dVar;
        this.f21184f = str;
        this.f21185g = i17;
        this.f21186h = j16;
        this.f21187i = str2;
    }

    @Override // p53.a
    public void a(View view) {
        byte[] bArrDecode;
        vn0.d dVar = this.f21183e;
        String str = dVar.f385002a;
        String str2 = dVar.f385006e;
        String str3 = dVar.f385007f;
        String str4 = this.f21184f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaSubscribeMsgService", "On Span clicked(title : %s, username : %s, path : %s, talker : %s)", str, str2, str3, str4);
        Bundle bundle = new Bundle();
        bundle.putInt("stat_scene", this.f21185g);
        bundle.putString("stat_msg_id", "msg_" + Long.toString(this.f21186h));
        bundle.putString("stat_chat_talker_username", str4);
        bundle.putString("stat_send_msg_user", this.f21187i);
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1231;
        appBrandStatObject.f82714g = "0";
        appBrandStatObject.f82711d = com.tencent.mm.plugin.appbrand.report.w0.a(1231, bundle);
        appBrandStatObject.f82712e = com.tencent.mm.plugin.appbrand.report.w0.b(appBrandStatObject.f82713f, bundle);
        String str5 = dVar.f385007f;
        String str6 = (str5 == null || str5.length() <= 0 || (bArrDecode = Base64.decode(dVar.f385007f, 2)) == null) ? "" : new String(bArrDecode);
        vn0.e eVarDa = ((k2) ((vt0.q0) bv4.n0.c(vt0.q0.class))).da(dVar.f385009h);
        if (eVarDa == null || eVarDa.field_msgType != 1) {
            ((oc) ((b5) bv4.n0.c(b5.class))).Fa(view.getContext(), dVar.f385006e, null, dVar.f385008g, 0, str6, appBrandStatObject);
            ((m3) ((z4) bv4.n0.c(z4.class))).fa(dVar.f385006e, new l1(this));
            return;
        }
        j11.w0 w0Var = new j11.w0();
        w0Var.f275967k = 1231;
        w0Var.f275950a = dVar.f385006e;
        w0Var.f275954c = dVar.f385008g;
        w0Var.f275960f = str6;
        w0Var.f275977u = str4;
        String str7 = eVarDa.field_weAppSourceUserName;
        w0Var.f275951a0 = str7;
        if (x8.K0(str7)) {
            w0Var.f275953b0 = new AppBrandLaunchModeParams("");
        } else {
            w0Var.f275953b0 = new AppBrandLaunchModeParams("subpackage");
        }
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(view.getContext(), w0Var);
    }
}
