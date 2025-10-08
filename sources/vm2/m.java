package vm2;

import android.content.res.Resources;
import android.view.View;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderJumperView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import dz0.d2;
import dz0.pa;
import h21.e3;
import h21.f3;
import j11.w0;
import java.util.List;
import pp2.k9;
import rg0.j1;
import sf2.r1;
import t42.j3;
import y42.l0;
import y42.t2;

/* loaded from: classes2.dex */
public final class m extends b {

    /* renamed from: s, reason: collision with root package name */
    public static final c f384655s = new c(null);

    /* renamed from: h, reason: collision with root package name */
    public String f384656h;

    /* renamed from: i, reason: collision with root package name */
    public i80.v f384657i;

    /* renamed from: m, reason: collision with root package name */
    public int f384658m;

    /* renamed from: n, reason: collision with root package name */
    public int f384659n;

    /* renamed from: o, reason: collision with root package name */
    public View f384660o;

    /* renamed from: p, reason: collision with root package name */
    public j3 f384661p;

    /* renamed from: q, reason: collision with root package name */
    public FinderJumpInfo f384662q;

    /* renamed from: r, reason: collision with root package name */
    public final ValueCallback f384663r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(AppCompatActivity activity, FinderJumperView jumpView) {
        super(activity, jumpView);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(jumpView, "jumpView");
        this.f384658m = -1;
        this.f384659n = -1;
        m(jumpView.getTipsTv(), "product_title_too_long_tips", -1);
        this.f384663r = new g(this, activity);
    }

    public static final void l(m mVar) {
        FinderJumpInfo finderJumpInfo;
        View view = mVar.f384660o;
        if (view == null || (finderJumpInfo = mVar.f384641f) == null) {
            return;
        }
        s0 s0Var = new s0(view);
        l0 l0Var = new l0(finderJumpInfo);
        if (mVar.f384661p == null) {
            mVar.f384661p = new j3();
        }
        j3 j3Var = mVar.f384661p;
        if (j3Var != null) {
            j3Var.p(new r1(new FinderItem()), s0Var, view, l0Var, "");
        }
    }

    @Override // vm2.b, vm2.j0
    public void b() {
        ((w00.e) n0.c(w00.e.class)).getClass();
        rj2.t tVar = rj2.t.f346601a;
        ValueCallback valueCallback = this.f384663r;
        FinderJumpInfo finderJumpInfo = this.f384662q;
        AppCompatActivity context = this.f384639d;
        kotlin.jvm.internal.o.g(context, "context");
        if (finderJumpInfo == null) {
            ho.j jVarB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b();
            String strD = jVarB.d("FinderMiniAppShopAppId");
            if (strD == null) {
                strD = "wx2bff878c51bab23b";
            }
            String str = strD;
            String strD2 = jVarB.d("FinderMiniAppShopAppPath");
            if (strD2 == null) {
                strD2 = "/pages/commodityToAdd/index.html?from=post";
            }
            rj2.t.f(tVar, context, str, strD2, 0, valueCallback, 8, null);
            return;
        }
        w0 w0Var = new w0();
        w0Var.f275971o = valueCallback;
        w0Var.L = true;
        MiniAppInfo mini_app_info = finderJumpInfo.getMini_app_info();
        if (mini_app_info != null && mini_app_info.getTransparent_mode()) {
            w0Var.H = f3.TRANSPARENT;
            e3 e3Var = e3.DISABLED;
            w0Var.R = e3Var;
            w0Var.S = e3Var;
        }
        l0 l0Var = new l0(finderJumpInfo);
        l0Var.f429623m = w0Var;
        t2.g(t2.f429717a, context, l0Var, 0, null, 12, null);
    }

    @Override // vm2.b
    public boolean c() {
        FinderJumpInfo finderJumpInfo = this.f384641f;
        if (finderJumpInfo == null || finderJumpInfo == null || finderJumpInfo.getMini_app_info() == null || finderJumpInfo.getJumpinfo_type() != 1) {
            return false;
        }
        return finderJumpInfo.getBusiness_type() == 1 || finderJumpInfo.getBusiness_category() == 1;
    }

    @Override // vm2.b
    public void d(FinderJumpInfo jumpInfo) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        super.d(jumpInfo);
        int business_type = jumpInfo.getBusiness_type();
        FinderJumperView finderJumperView = this.f384640e;
        if (business_type == 112) {
            finderJumperView.setFilledIconId(R.raw.icons_buy_group_filled);
        } else {
            finderJumperView.setFilledIconId(R.raw.icons_filled_shop);
        }
        String wording = jumpInfo.getWording();
        if (wording == null) {
            wording = "";
        }
        FinderJumperView.c(finderJumperView, wording, false, 2, null);
        n(this.f384656h);
    }

    @Override // vm2.b
    public void e() {
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(this.f384639d), false, 2, null);
        this.f384662q = bVarT != null ? (FinderJumpInfo) bVarT.D0().getCustom(53) : null;
    }

    @Override // vm2.b
    public void f() throws Resources.NotFoundException {
        super.f();
        String string = this.f384639d.getString(R.string.eeq);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        FinderJumperView finderJumperView = this.f384640e;
        finderJumperView.setDefaultTitle(string);
        finderJumperView.setDefaultIconId(R.raw.icons_outlined_shop);
        finderJumperView.setFilledIconId(R.raw.icons_filled_shop);
    }

    @Override // vm2.b
    public void i() {
        f384655s.a(this.f384639d, true, this.f384641f != null);
    }

    @Override // vm2.b
    public void j() {
        f384655s.a(this.f384639d, false, this.f384641f != null);
    }

    @Override // vm2.b
    public void k() {
        List listK = ph5.c0.k(new hp2.f(1, 0, 0, new k(this), null, 22, null), new hp2.f(2, 0, R.string.csu, new l(this), null, 18, null));
        String str = this.f384656h;
        if ((str != null ? str.length() : 0) > 15) {
            listK.add(1, new hp2.f(3, 0, R.string.eoo, new i(this), new j(this), 2, null));
        }
        hp2.j.f264186a.a(this.f384639d, listK, null);
    }

    public final void m(View view, String str, int i16) {
        kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        aVar.pe(view, str);
        if (i16 != -1) {
            aVar.ae(view, i16, 25496);
        }
        k9 k9VarWc = ((d2) ((pa) n0.c(pa.class))).Wc(this.f384639d);
        aVar.da(view, new f(k9VarWc != null ? ((jz) k9VarWc).J3() : null));
    }

    public final void n(String str) {
        boolean z16 = (str != null ? str.length() : 0) > 15;
        FinderJumperView finderJumperView = this.f384640e;
        if (!z16) {
            int i16 = FinderJumperView.f123379t;
            finderJumperView.a(null);
        } else {
            Resources resources = this.f384639d.getResources();
            finderJumperView.a(resources != null ? resources.getString(R.string.evt) : null);
            ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).hc("view_exp", finderJumperView.getTipsTv(), null, 25496);
        }
    }
}
