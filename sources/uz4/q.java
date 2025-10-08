package uz4;

import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import java.util.Arrays;
import java.util.Map;
import k32.u0;
import pp2.xa;
import pz4.l0;
import s00.o0;
import s00.x0;
import tw4.t4;
import wq4.ms0;
import wq4.z92;
import y00.w0;
import yc2.p0;

/* loaded from: classes9.dex */
public final class q implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f377263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f377264e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx4.c f377265f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i8 f377266g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Map f377267h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f377268i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f377269m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f377270n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f377271o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f377272p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ int f377273q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ i f377274r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ String f377275s;

    public q(f0 f0Var, String str, nx4.c cVar, i8 i8Var, Map map, String str2, long j16, String str3, long j17, boolean z16, int i16, i iVar, String str4) {
        this.f377263d = f0Var;
        this.f377264e = str;
        this.f377265f = cVar;
        this.f377266g = i8Var;
        this.f377267h = map;
        this.f377268i = str2;
        this.f377269m = j16;
        this.f377270n = str3;
        this.f377271o = j17;
        this.f377272p = z16;
        this.f377273q = i16;
        this.f377274r = iVar;
        this.f377275s = str4;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Class cls;
        Map map;
        String str;
        Map map2;
        i8 i8Var;
        int itemId = menuItem.getItemId();
        f0 f0Var = this.f377263d;
        f0Var.getClass();
        j62.c cVar = j62.c.f277626a;
        String str2 = this.f377275s;
        i iVar = this.f377274r;
        boolean z16 = this.f377272p;
        String str3 = this.f377270n;
        Map map3 = this.f377267h;
        i8 i8Var2 = this.f377266g;
        String str4 = this.f377268i;
        String str5 = this.f377264e;
        nx4.c cVar2 = this.f377265f;
        if (itemId == 2) {
            if (str5 != null) {
                i8Var = i8Var2;
                long j16 = this.f377269m;
                long j17 = this.f377271o;
                map2 = map3;
                int i17 = this.f377273q;
                if (str3.equals("6")) {
                    ms0 ms0VarFa = ((com.tencent.mm.feature.finder.live.a) ((o0) n0.c(o0.class))).fa(false, str5);
                    ((com.tencent.mm.feature.finder.live.a) ((o0) n0.c(o0.class))).aa(j16, j17, ms0VarFa.getInteger(0), ms0VarFa).j().K(new k(iVar, str5));
                } else if (z16) {
                    f0Var.f377211d = new l(f0Var, iVar, str2, cVar2);
                    ((x0) n0.c(x0.class)).getClass();
                    cVar.a(str5, true, i17, j17, f0Var.f377211d);
                } else {
                    f0Var.f377210c = new m(f0Var, iVar, str5, cVar2);
                    ((x0) n0.c(x0.class)).getClass();
                    xa xaVar = f0Var.f377210c;
                    j62.b bVar = j62.b.f277624e;
                    bVar.getClass();
                    z92 z92Var = new z92();
                    z92Var.set(0, str5);
                    z92Var.set(1, 1);
                    u0.r(bVar, z92Var, xaVar, false, false, null, null, 60, null);
                }
            } else {
                map2 = map3;
                i8Var = i8Var2;
            }
            ((p0) ((w0) n0.c(w0.class))).Ie(true, true);
            if (l0.f331997a.a()) {
                ix4.l0.b(cVar2, i8Var, map2, 8);
            }
            rw0.e.b(8, f0Var.f377212e, f0Var.f377213f, str4);
            return;
        }
        f0Var.getClass();
        if (itemId != 3) {
            f0Var.getClass();
            if (itemId == 1) {
                f0Var.getClass();
                String str6 = String.format("https://weixin110.qq.com/security/readtemplate?t=weixin_report/w_type&scene=62&liveid=%s&liveidentityid=%s&wechat_real_lang=%s", Arrays.copyOf(new Object[]{Long.valueOf(this.f377269m), str5, k2.d()}, 3));
                kotlin.jvm.internal.o.f(str6, "format(...)");
                m2.j(f0Var.d(), "go to complain page", null);
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str6);
                com.tencent.mm.ui.chatting.viewitems.a0.f(intent, cVar2.v());
                oq4.l.j(a3.f181960a, "webview", ".ui.tools.WebViewUI", intent, null);
                rw0.e.b(5, f0Var.f377212e, f0Var.f377213f, str4);
                if (l0.f331997a.a()) {
                    ix4.l0.b(cVar2, i8Var2, map3, 5);
                    return;
                }
                return;
            }
            return;
        }
        if (str5 != null) {
            str = str4;
            long j18 = this.f377269m;
            cls = w0.class;
            map = map3;
            long j19 = this.f377271o;
            int i18 = this.f377273q;
            if (str3.equals("6")) {
                ms0 ms0VarFa2 = ((com.tencent.mm.feature.finder.live.a) ((o0) n0.c(o0.class))).fa(true, str5);
                ((com.tencent.mm.feature.finder.live.a) ((o0) n0.c(o0.class))).aa(j18, j19, ms0VarFa2.getInteger(0), ms0VarFa2).j().K(new n(iVar, str5));
            } else if (z16) {
                f0Var.f377211d = new o(f0Var, iVar, str2, cVar2);
                ((x0) n0.c(x0.class)).getClass();
                cVar.a(str5, false, i18, j19, f0Var.f377211d);
            } else {
                f0Var.f377210c = new p(f0Var, iVar, str5, cVar2);
                ((x0) n0.c(x0.class)).getClass();
                xa xaVar2 = f0Var.f377210c;
                j62.b bVar2 = j62.b.f277624e;
                bVar2.getClass();
                z92 z92Var2 = new z92();
                z92Var2.set(0, str5);
                z92Var2.set(1, 0);
                u0.r(bVar2, z92Var2, xaVar2, false, false, null, null, 60, null);
            }
        } else {
            cls = w0.class;
            map = map3;
            str = str4;
        }
        if (l0.f331997a.a()) {
            ix4.l0.b(cVar2, i8Var2, map, 9);
        }
        rw0.e.b(9, f0Var.f377212e, f0Var.f377213f, str);
        ((p0) ((w0) n0.c(cls))).Ie(true, false);
    }
}
