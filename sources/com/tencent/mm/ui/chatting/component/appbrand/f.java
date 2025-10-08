package com.tencent.mm.ui.chatting.component.appbrand;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.component.tb;
import h21.b5;
import h21.m3;
import hx4.r0;
import qw4.c0;
import qw4.z;
import wq4.e83;
import wq4.f83;

/* loaded from: classes7.dex */
public class f extends h {

    /* renamed from: e */
    public int f187005e;

    /* renamed from: f */
    public int f187006f;

    /* renamed from: g */
    public WxaExposedParams f187007g;

    /* renamed from: h */
    public String f187008h;

    /* renamed from: i */
    public String f187009i;

    /* renamed from: m */
    public String f187010m;

    /* renamed from: n */
    public String f187011n;

    /* renamed from: o */
    public String f187012o;

    /* renamed from: p */
    public String f187013p;

    /* renamed from: q */
    public boolean f187014q;

    /* renamed from: r */
    public final IListener f187015r = new AppBrandServiceComponent$1(this, b0.f50648d);

    /* renamed from: s */
    public String f187016s = "";

    /* renamed from: t */
    public z f187017t;

    /* renamed from: u */
    public String f187018u;

    @Override // hx4.a
    public void B() {
        boolean z16;
        m2.j("MicroMsg.AppBrandServiceComponent", "updateStaticTitle()", null);
        this.f187016s = c0.c(c0.b(this.f187020d.v()));
        if (x8.K0(this.f187011n)) {
            nx4.c cVar = this.f187020d;
            cVar.f315264l.setMMTitle(cVar.u());
        } else {
            this.f187020d.f315264l.setMMTitle(this.f187011n);
        }
        if (!x8.K0(this.f187012o)) {
            this.f187020d.f315264l.setMMSubTitle(this.f187012o);
            z16 = this.f187012o.equals(this.f187016s);
        } else if (x8.K0(this.f187016s)) {
            this.f187020d.f315264l.setMMSubTitle(R.string.qr);
        } else {
            this.f187020d.f315264l.setMMSubTitle(a3.f181960a.getString(R.string.qr) + "-" + this.f187016s);
        }
        x3.h(new e(this, null));
        ((tb) ((r0) this.f187020d.f315255c.a(r0.class))).z0(z16, new b(this), a3.f181960a.getString(R.string.qk));
        if (this.f187014q) {
            ((tb) ((r0) this.f187020d.f315255c.a(r0.class))).D0(0);
        } else {
            ((tb) ((r0) this.f187020d.f315255c.a(r0.class))).D0(8);
        }
    }

    @Override // hx4.a
    public String D() {
        return this.f187013p;
    }

    @Override // com.tencent.mm.ui.chatting.component.appbrand.h, ym.l
    public void a() {
        this.f187005e = this.f187020d.f315264l.getIntExtra("app_brand_chatting_from_scene", 1);
        this.f187006f = this.f187020d.f315264l.getIntExtra("app_brand_chatting_from_scene_new", 3);
        this.f187007g = (WxaExposedParams) this.f187020d.f315264l.getParcelableExtra("app_brand_chatting_expose_params");
        String stringExtra = this.f187020d.f315264l.getStringExtra("key_scene_id");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f187008h = stringExtra;
        m2.j("MicroMsg.AppBrandServiceComponent", "onChattingInit() fromScene:%d newScene:%d wxaExposedParams:%s mSceneId:%s", Integer.valueOf(this.f187005e), Integer.valueOf(this.f187006f), this.f187007g, this.f187008h);
        String stringExtra2 = this.f187020d.f315264l.getStringExtra("keyPrivateAppId");
        this.f187009i = stringExtra2;
        if (!x8.K0(stringExtra2)) {
            this.f187010m = this.f187020d.f315264l.getStringExtra("keyPrivateUserName");
            this.f187011n = this.f187020d.f315264l.getStringExtra("keyPrivateTitle");
            this.f187012o = this.f187020d.f315264l.getStringExtra("keyPrivateSubTitle");
            String stringExtra3 = this.f187020d.f315264l.getStringExtra("keyPrivateHeadImage");
            this.f187013p = stringExtra3;
            m2.j("MicroMsg.AppBrandServiceComponent", "onChattingInit customized appId:%s, username:%s, title:%s, subtitle:%s, headImage:%s", this.f187009i, this.f187010m, this.f187011n, this.f187012o, stringExtra3);
        }
        this.f187017t = new z(this.f187020d.g());
        b5 b5VarDa = ((m3) ((z4) n0.c(z4.class))).da(this.f187020d.v());
        this.f187014q = b5VarDa != null && (b5VarDa.field_appOpt & 2) > 0;
        String strV = this.f187020d.v();
        String strB = b();
        l lVar = new l();
        lVar.f66577d = 2912;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/wxabusiness/getkefusessioninfo";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        e83 e83Var = new e83();
        String strB2 = c0.b(strV);
        if (x8.K0(strB2)) {
            e83Var.f398023d = strB;
            e83Var.f398024e = "";
        } else {
            e83Var.f398023d = c0.a(strB2);
            e83Var.f398024e = strB;
        }
        lVar.f66574a = e83Var;
        lVar.f66575b = new f83();
        c3.d(lVar.a(), new qw4.b0(), false);
    }

    public String b() {
        if (!x8.K0(this.f187009i)) {
            this.f187018u = this.f187009i;
        }
        if (x8.K0(this.f187018u)) {
            b5 b5VarDa = ((m3) ((z4) n0.c(z4.class))).da(this.f187020d.v());
            this.f187018u = b5VarDa == null ? null : b5VarDa.field_appId;
        }
        if (x8.K0(this.f187018u)) {
            m2.e("MicroMsg.AppBrandServiceComponent", "error, appId is null", null);
        }
        return this.f187018u;
    }

    @Override // hx4.a
    public void u() {
        this.f187020d.f315264l.addIconOptionMenu(0, R.string.nz, R.raw.icons_outlined_more, new d(this));
    }

    @Override // com.tencent.mm.ui.chatting.component.appbrand.h, ym.l
    public void w() {
        this.f187015r.alive();
    }

    @Override // com.tencent.mm.ui.chatting.component.appbrand.h, ym.l
    public void x() {
        this.f187015r.dead();
    }
}
