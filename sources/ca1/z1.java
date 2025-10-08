package ca1;

import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.service.b5;
import java.lang.ref.WeakReference;
import java.util.Map;
import xp4.l3;

/* loaded from: classes.dex */
public class z1 extends p53.a {

    /* renamed from: e */
    public final /* synthetic */ String f21257e;

    /* renamed from: f */
    public final /* synthetic */ String f21258f;

    /* renamed from: g */
    public final /* synthetic */ String f21259g;

    /* renamed from: h */
    public final /* synthetic */ String f21260h;

    /* renamed from: i */
    public final /* synthetic */ WeakReference f21261i;

    /* renamed from: m */
    public final /* synthetic */ int f21262m;

    /* renamed from: n */
    public final /* synthetic */ long f21263n;

    /* renamed from: o */
    public final /* synthetic */ String f21264o;

    /* renamed from: p */
    public final /* synthetic */ int f21265p;

    /* renamed from: q */
    public final /* synthetic */ Map f21266q;

    /* renamed from: r */
    public final /* synthetic */ Bundle f21267r;

    /* renamed from: s */
    public final /* synthetic */ WeakReference f21268s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(a2 a2Var, int i16, l3 l3Var, String str, String str2, String str3, String str4, WeakReference weakReference, int i17, long j16, String str5, int i18, Map map, Bundle bundle, WeakReference weakReference2) {
        super(i16, l3Var);
        this.f21257e = str;
        this.f21258f = str2;
        this.f21259g = str3;
        this.f21260h = str4;
        this.f21261i = weakReference;
        this.f21262m = i17;
        this.f21263n = j16;
        this.f21264o = str5;
        this.f21265p = i18;
        this.f21266q = map;
        this.f21267r = bundle;
        this.f21268s = weakReference2;
    }

    @Override // p53.a
    public void a(View view) {
        byte[] bArrDecode;
        String str = this.f21257e;
        String str2 = this.f21258f;
        String str3 = this.f21259g;
        String str4 = this.f21260h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaSysTemplateMsgHandler", "On Span clicked(title : %s, username : %s, path : %s, talker : %s)", str, str2, str3, str4);
        Bundle bundle = new Bundle();
        bundle.putInt("stat_scene", this.f21262m);
        bundle.putString("stat_msg_id", "msg_" + Long.toString(this.f21263n));
        bundle.putString("stat_chat_talker_username", str4);
        bundle.putString("stat_send_msg_user", this.f21264o);
        AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
        appBrandStatObject.f82713f = 1088;
        appBrandStatObject.f82714g = "";
        appBrandStatObject.f82711d = com.tencent.mm.plugin.appbrand.report.w0.a(1088, bundle);
        appBrandStatObject.f82712e = com.tencent.mm.plugin.appbrand.report.w0.b(appBrandStatObject.f82713f, bundle);
        ((oc) ((b5) bv4.n0.c(b5.class))).Fa(view.getContext(), this.f21258f, null, this.f21265p, 0, (str3 == null || str3.length() <= 0 || (bArrDecode = Base64.decode(str3, 2)) == null) ? "" : new String(bArrDecode), appBrandStatObject);
        ((a63.e) ((p53.j1) bv4.n0.c(p53.j1.class))).ga("link_view_wxapp", this.f21266q, this.f21267r, this.f21261i, this.f21268s);
    }
}
