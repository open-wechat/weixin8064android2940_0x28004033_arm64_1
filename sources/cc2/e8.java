package cc2;

import android.app.Activity;
import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.qa;
import com.tencent.mm.plugin.finder.live.widget.xy;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.n85;
import wq4.rz3;

/* loaded from: classes.dex */
public final class e8 {

    /* renamed from: a */
    public final d7 f22200a;

    /* renamed from: b */
    public final boolean f22201b;

    /* renamed from: c */
    public com.tencent.mm.ui.widget.dialog.i1 f22202c;

    /* renamed from: d */
    public com.tencent.mm.ui.widget.dialog.i1 f22203d;

    /* renamed from: e */
    public i6 f22204e;

    /* renamed from: f */
    public i6 f22205f;

    /* renamed from: g */
    public i6 f22206g;

    /* renamed from: h */
    public com.tencent.mm.plugin.finder.view.w2 f22207h;

    /* renamed from: i */
    public wc2.e0 f22208i;

    /* renamed from: j */
    public qa f22209j;

    /* renamed from: k */
    public qo4.w1 f22210k;

    /* renamed from: l */
    public xy f22211l;

    /* renamed from: m */
    public kotlinx.coroutines.e1 f22212m;

    /* renamed from: n */
    public com.tencent.mm.plugin.webview.ui.tools.widget.q1 f22213n;

    /* renamed from: o */
    public final List f22214o;

    /* renamed from: p */
    public final List f22215p;

    /* renamed from: q */
    public final List f22216q;

    /* renamed from: r */
    public final tw4.t4 f22217r;

    /* renamed from: s */
    public final tw4.t4 f22218s;

    /* renamed from: t */
    public final tw4.t4 f22219t;

    /* renamed from: u */
    public final tw4.s4 f22220u;

    /* renamed from: v */
    public final /* synthetic */ p8 f22221v;

    public e8(p8 p8Var, d7 livingDep) {
        kotlin.jvm.internal.o.g(livingDep, "livingDep");
        this.f22221v = p8Var;
        this.f22200a = livingDep;
        this.f22201b = true;
        this.f22214o = new ArrayList();
        this.f22215p = new ArrayList();
        this.f22216q = new ArrayList();
        boolean zG = md2.j4.f304079a.g();
        this.f22201b = zG;
        com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, "enableVisitorRoleEntrance:" + zG, null);
        this.f22217r = new m7(p8Var, this);
        this.f22218s = new f7(p8Var, this);
        this.f22219t = new c8(p8Var, this);
        this.f22220u = new d8(p8Var);
    }

    public static final void a(e8 e8Var, tw4.g4 g4Var, Activity activity) throws JSONException {
        vh0.g gVar;
        rz3 rz3Var;
        p8 p8Var = e8Var.f22221v;
        String str = p8Var.f22515a;
        StringBuilder sb6 = new StringBuilder("prepareAnchorMenuItems: business(LiveCommonSlice::class.java).liveFinderObject.id:");
        FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
        sb6.append(finderObject != null ? Long.valueOf(finderObject.getId()) : null);
        sb6.append(" hlsUrl:");
        vh0.i iVar = ((zd2.x0) p8Var.c(zd2.x0.class)).f444319s;
        sb6.append((iVar == null || (gVar = iVar.f381704b) == null || (rz3Var = gVar.f381695o) == null) ? null : rz3Var.f409457z);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        Iterator it = ((ArrayList) e8Var.f22215p).iterator();
        while (it.hasNext()) {
            ((dc2.g) it.next()).t(g4Var);
        }
        a6.a(p8Var, g4Var);
    }

    public final void b(dc2.g gVar) {
        ((ArrayList) this.f22215p).add(gVar);
        dc2.e eVar = this.f22221v.f22529h;
        if (eVar != null) {
            eVar.a(gVar);
        }
    }

    public final void c(dc2.g gVar) {
        ((ArrayList) this.f22216q).add(gVar);
        dc2.e eVar = this.f22221v.f22529h;
        if (eVar != null) {
            eVar.a(gVar);
        }
    }

    public final void d(dc2.g gVar) {
        ((ArrayList) this.f22214o).add(gVar);
        dc2.e eVar = this.f22221v.f22529h;
        if (eVar != null) {
            eVar.a(gVar);
        }
    }

    public final void e() throws Resources.NotFoundException {
        vh0.g gVar;
        rz3 rz3Var;
        p8 p8Var = this.f22221v;
        MMActivity mMActivity = p8Var.f22521d;
        md2.k4 k4Var = md2.k4.f304092a;
        boolean zB1 = k4Var.B1();
        tw4.t4 t4Var = this.f22217r;
        if (zB1) {
            if (this.f22204e == null) {
                this.f22204e = new i6(mMActivity, p8Var.h());
            }
            i6 i6Var = this.f22204e;
            if (i6Var != null) {
                int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.n5);
                TextView textView = i6Var.a().f125228u;
                if (textView != null) {
                    textView.setTextColor(color);
                }
            }
            i6 i6Var2 = this.f22204e;
            if (i6Var2 != null) {
                i6Var2.f22334p = new n7(this, mMActivity);
            }
            if (i6Var2 != null) {
                i6Var2.f22335q = new o7(this);
            }
            if (i6Var2 != null) {
                i6Var2.f22336r = new p7(p8Var);
            }
            if (i6Var2 != null) {
                i6Var2.f22329k.f22137e = t4Var;
            }
            if (i6Var2 != null) {
                i6Var2.f22330l.f22137e = t4Var;
            }
            if (i6Var2 != null) {
                i6Var2.f22331m.setVisibility(8);
                i6Var2.f22326h.setVisibility(8);
            }
            i6 i6Var3 = this.f22204e;
            if (i6Var3 != null) {
                i6Var3.a().f125225r = new g7(this, p8Var);
            }
            u6.a(p8Var);
            i6 i6Var4 = this.f22204e;
            if (i6Var4 != null) {
                i6Var4.d();
                return;
            }
            return;
        }
        if (k4Var.A1()) {
            if (this.f22206g == null) {
                this.f22206g = new i6(mMActivity, p8Var.h());
            }
            i6 i6Var5 = this.f22206g;
            if (i6Var5 != null) {
                int color2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.n5);
                TextView textView2 = i6Var5.a().f125228u;
                if (textView2 != null) {
                    textView2.setTextColor(color2);
                }
            }
            i6 i6Var6 = this.f22206g;
            if (i6Var6 != null) {
                i6Var6.f22334p = new u7(this, mMActivity);
            }
            if (i6Var6 != null) {
                i6Var6.f22335q = new v7(this);
            }
            if (i6Var6 != null) {
                i6Var6.f22329k.f22137e = t4Var;
            }
            if (i6Var6 != null) {
                i6Var6.f22330l.f22137e = t4Var;
            }
            if (i6Var6 != null) {
                i6Var6.f22331m.setVisibility(8);
                i6Var6.f22326h.setVisibility(8);
            }
            i6 i6Var7 = this.f22206g;
            if (i6Var7 != null) {
                i6Var7.a().f125225r = new k7(this, p8Var);
            }
            u6.a(p8Var);
            i6 i6Var8 = this.f22206g;
            if (i6Var8 != null) {
                i6Var8.d();
                return;
            }
            return;
        }
        if (((zd2.v0) p8Var.c(zd2.v0.class)).Q) {
            if (this.f22205f == null) {
                this.f22205f = new i6(mMActivity, p8Var.h());
            }
            i6 i6Var9 = this.f22205f;
            if (i6Var9 != null) {
                int color3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.Link_100);
                TextView textView3 = i6Var9.a().f125228u;
                if (textView3 != null) {
                    textView3.setTextColor(color3);
                }
            }
            StringBuilder sb6 = new StringBuilder("buildAssistantBottomSheet: business(LiveCommonSlice::class.java).liveFinderObject.id:");
            FinderObject finderObject = ((zd2.v0) p8Var.c(zd2.v0.class)).f444180m;
            sb6.append(finderObject != null ? Long.valueOf(finderObject.getId()) : null);
            sb6.append(" hlsUrl:");
            vh0.i iVar = ((zd2.x0) p8Var.c(zd2.x0.class)).f444319s;
            sb6.append((iVar == null || (gVar = iVar.f381704b) == null || (rz3Var = gVar.f381695o) == null) ? null : rz3Var.f409457z);
            com.tencent.mm.sdk.platformtools.m2.j(p8Var.f22515a, sb6.toString(), null);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.hb((yc2.p0) mVarC, 11, null, 2, null);
            i6 i6Var10 = this.f22205f;
            if (i6Var10 != null) {
                i6Var10.f22333o = new r7(this);
            }
            if (i6Var10 != null) {
                i6Var10.f22334p = new s7(this);
            }
            if (i6Var10 != null) {
                i6Var10.f22335q = new t7(this);
            }
            if (i6Var10 != null) {
                i6Var10.f22328j.f22137e = t4Var;
            }
            if (i6Var10 != null) {
                i6Var10.f22329k.f22137e = t4Var;
            }
            if (i6Var10 != null) {
                i6Var10.f22330l.f22137e = t4Var;
            }
            if (i6Var10 != null) {
                i6Var10.a().f125225r = new j7(this, p8Var);
            }
            i6 i6Var11 = this.f22205f;
            if (i6Var11 != null) {
                i6Var11.d();
                return;
            }
            return;
        }
        if (this.f22202c == null) {
            l6 l6Var = new l6(mMActivity, 0, true);
            l6Var.f22417i2 = p8Var;
            this.f22202c = l6Var;
            l6Var.O1 = p8Var.h();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f22202c;
            if (i1Var != null) {
                i1Var.L1 = true;
            }
            if (i1Var != null) {
                i1Var.M1 = true;
            }
        }
        if (this.f22210k == null) {
            ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
            this.f22210k = new com.tencent.mm.pluginsdk.forward.m();
            n85 n85Var = (n85) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da(mMActivity, 14, n85.class);
            if (n85Var != null) {
                n85Var.f405505i = 8;
            }
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = this.f22202c;
        if (i1Var2 != null) {
            i1Var2.U1 = false;
        }
        if (i1Var2 != null) {
            i1Var2.f198461i = new w7(this);
        }
        if (i1Var2 != null) {
            i1Var2.f198463m = new x7(this, mMActivity);
        }
        if (i1Var2 != null) {
            i1Var2.f198464n = new y7(this, p8Var);
        }
        if (i1Var2 != null) {
            i1Var2.f198483x = new z7(p8Var);
        }
        if (i1Var2 != null) {
            i1Var2.f198469q = t4Var;
        }
        if (i1Var2 != null) {
            i1Var2.f198475t = t4Var;
        }
        if (i1Var2 != null) {
            i1Var2.f198477u = this.f22219t;
        }
        if (i1Var2 != null) {
            i1Var2.f198479v = this.f22220u;
        }
        if (i1Var2 != null) {
            i1Var2.p(new l7(this, p8Var, mMActivity));
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var3 = this.f22202c;
        if (i1Var3 != null) {
            i1Var3.u();
        }
    }

    public final com.tencent.mm.plugin.webview.ui.tools.widget.q1 f() {
        com.tencent.mm.plugin.webview.ui.tools.widget.q1 q1Var = this.f22213n;
        if (q1Var != null) {
            return q1Var;
        }
        kotlin.jvm.internal.o.o("magicLiveCardDebugHalfWebViewDialog");
        throw null;
    }

    public final void g() {
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f22202c;
        if (i1Var != null) {
            i1Var.t();
        }
        i6 i6Var = this.f22204e;
        if (i6Var != null) {
            i6Var.c();
        }
        i6 i6Var2 = this.f22205f;
        if (i6Var2 != null) {
            i6Var2.c();
        }
        i6 i6Var3 = this.f22206g;
        if (i6Var3 != null) {
            i6Var3.c();
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var2 = this.f22203d;
        if (i1Var2 != null) {
            i1Var2.t();
        }
    }

    public final void h() {
        wc2.v vVar;
        xy xyVar = this.f22211l;
        if (xyVar != null) {
            xyVar.f113665e = false;
            xyVar.f113664d = null;
            xyVar.f113663c = null;
        }
        wc2.e0 e0Var = this.f22208i;
        if (e0Var != null && (vVar = (wc2.v) ((oh5.n) e0Var.f390472k).getValue()) != null) {
            vVar.a();
        }
        if (md2.j4.f304079a.E() && this.f22213n != null && f().isShowing()) {
            ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) f()).dismiss();
            String str = this.f22221v.f22515a;
        }
    }
}
