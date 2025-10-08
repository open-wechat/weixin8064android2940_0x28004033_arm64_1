package qw4;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.plugin.appbrand.service.z4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import h21.b5;
import h21.f5;
import h21.m3;

/* loaded from: classes8.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public i1 f340772a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f340773b;

    /* renamed from: c, reason: collision with root package name */
    public y f340774c;

    /* renamed from: e, reason: collision with root package name */
    public String f340776e;

    /* renamed from: h, reason: collision with root package name */
    public int f340779h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f340780i;

    /* renamed from: d, reason: collision with root package name */
    public WxaExposedParams f340775d = new f5().a();

    /* renamed from: f, reason: collision with root package name */
    public String f340777f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f340778g = "";

    public z(Context context) {
        this.f340773b = context;
    }

    public static void a(z zVar, int i16) {
        if (x8.K0(zVar.d())) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13798, Integer.valueOf(i16), zVar.d(), 0, zVar.f340778g, Long.valueOf(x8.i1()));
    }

    public static String b(z zVar) {
        WxaExposedParams wxaExposedParams = zVar.f340775d;
        if (wxaExposedParams == null) {
            return "";
        }
        if (x8.K0(wxaExposedParams.f73060h)) {
            if (!x8.K0(zVar.f340775d.f73059g)) {
                WxaExposedParams wxaExposedParams2 = zVar.f340775d;
                wxaExposedParams2.f73060h = c0.c(wxaExposedParams2.f73059g);
            }
            if (x8.K0(zVar.f340775d.f73060h)) {
                zVar.f340775d.f73060h = "";
            }
        }
        return zVar.f340773b.getString(R.string.f45988ii, zVar.f340775d.f73060h);
    }

    public final void c(int i16, int i17) {
        if (x8.K0(d())) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13918, d(), Integer.valueOf(i16), this.f340778g, Integer.valueOf(i17), Long.valueOf(x8.i1()));
    }

    public final String d() {
        if (x8.K0(this.f340776e)) {
            return null;
        }
        if (x8.K0(this.f340777f)) {
            b5 b5VarDa = ((m3) ((z4) bv4.n0.c(z4.class))).da(this.f340776e);
            if (b5VarDa != null) {
                this.f340777f = b5VarDa.field_appId;
            }
        }
        return this.f340777f;
    }

    public void e(int i16) {
        this.f340772a = new i1(this.f340773b, 1, true);
        switch (i16) {
            case 1:
                this.f340774c = new p(this);
                break;
            case 2:
                this.f340774c = new q(this);
                break;
            case 3:
                this.f340774c = new w(this);
                break;
            case 4:
                this.f340774c = new x(this);
                break;
            case 5:
                this.f340774c = new u(this);
                break;
            case 6:
                this.f340774c = new v(this);
                break;
            default:
                return;
        }
        y yVar = this.f340774c;
        if (yVar == null) {
            m2.e("MicroMsg.AppBrandServiceActionSheet", "resetTitleView, state is null", null);
        } else {
            View viewA = yVar.a();
            if (viewA != null) {
                this.f340772a.r(viewA, false);
            }
        }
        i1 i1Var = this.f340772a;
        i1Var.f198461i = new o(this);
        i1Var.f198469q = new n(this);
        i1Var.A = new m(this);
        i1Var.u();
    }
}
