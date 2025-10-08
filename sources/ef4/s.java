package ef4;

import android.app.Dialog;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.wj;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.UUID;
import wq4.fy6;
import wq4.si3;

/* loaded from: classes10.dex */
public final class s implements af4.k {

    /* renamed from: a */
    public final FragmentActivity f221078a;

    /* renamed from: b */
    public final af4.n f221079b;

    /* renamed from: c */
    public com.tencent.mm.ui.widget.dialog.v1 f221080c;

    /* renamed from: d */
    public v f221081d;

    /* renamed from: e */
    public final df4.h f221082e;

    /* renamed from: f */
    public final boolean f221083f;

    /* renamed from: g */
    public d f221084g;

    /* renamed from: h */
    public d f221085h;

    /* renamed from: i */
    public View f221086i;

    /* renamed from: j */
    public TextView f221087j;

    /* renamed from: k */
    public com.tencent.mm.ui.widget.dialog.r3 f221088k;

    /* renamed from: l */
    public boolean f221089l;

    /* renamed from: m */
    public af4.j f221090m;

    /* renamed from: n */
    public af4.e f221091n;

    public s(final FragmentActivity context, af4.n params) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(params, "params");
        this.f221078a = context;
        this.f221079b = params;
        this.f221083f = false;
        df4.i iVar = new df4.i(params);
        if (params.f2928m) {
            this.f221082e = (df4.h) iVar.a(df4.h.class);
        } else {
            androidx.lifecycle.c1 c1VarA = androidx.lifecycle.k1.a(context, iVar).a(df4.h.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            this.f221082e = (df4.h) c1VarA;
        }
        df4.h hVar = this.f221082e;
        hVar.getClass();
        hVar.f210980o = ff4.h.d(params.f2916a);
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        hVar.f210982q = string;
        int i16 = params.f2916a;
        if (i16 != 0 && ((i16 != 1 && i16 != 2) || (string = params.f2918c) == null)) {
            string = "";
        }
        hVar.f210981p = string;
        df4.h hVar2 = this.f221082e;
        hVar2.f210974f.removeObservers(context);
        hVar2.f210975g.removeObservers(context);
        hVar2.f210973e.removeObservers(context);
        hVar2.f210976h.removeObservers(context);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = params.f2924i;
        this.f221080c = v1Var == null ? new com.tencent.mm.ui.widget.dialog.v1(context, 0, false, true) : v1Var;
        si3 si3Var = null;
        if (context.getResources().getConfiguration().orientation == 2) {
            com.tencent.mm.ui.widget.dialog.v1 v1Var2 = this.f221080c;
            if (v1Var2 == null) {
                kotlin.jvm.internal.o.o("mBottomSheet");
                throw null;
            }
            v1Var2.l(Boolean.TRUE);
        }
        com.tencent.mm.ui.widget.dialog.v1 v1Var3 = this.f221080c;
        if (v1Var3 == null) {
            kotlin.jvm.internal.o.o("mBottomSheet");
            throw null;
        }
        v1Var3.n(false);
        com.tencent.mm.ui.widget.dialog.v1 v1Var4 = this.f221080c;
        if (v1Var4 == null) {
            kotlin.jvm.internal.o.o("mBottomSheet");
            throw null;
        }
        v1Var4.m(new k(this));
        com.tencent.mm.ui.widget.dialog.v1 v1Var5 = this.f221080c;
        if (v1Var5 == null) {
            kotlin.jvm.internal.o.o("mBottomSheet");
            throw null;
        }
        l lVar = new l(this);
        Dialog dialog = v1Var5.f198616d;
        if (dialog != null) {
            dialog.setOnCancelListener(lVar);
        }
        androidx.recyclerview.widget.i0 i0Var = new androidx.recyclerview.widget.i0(context, 0);
        i0Var.h(context.getResources().getDrawable(R.drawable.bb8, null));
        View viewInflate = View.inflate(context, R.layout.o8, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f221086i = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.gyf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f221087j = (TextView) viewFindViewById;
        View view = this.f221086i;
        if (view == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        View viewFindViewById2 = view.findViewById(R.id.b4m);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View view2 = this.f221086i;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        View viewFindViewById3 = view2.findViewById(R.id.pk9);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById3;
        oj.o0(textView.getPaint(), 0.8f);
        ff4.h.m(textView, 15);
        TextView textView2 = this.f221087j;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("headerDesc");
            throw null;
        }
        ff4.h.m(textView2, 10);
        if (params.f2924i != null) {
            weImageView.setImageResource(R.raw.icons_outlined_back);
        } else {
            weImageView.setImageResource(R.raw.icons_outlined_close);
        }
        int i17 = params.f2916a;
        if (i17 == 2 || i17 == 4 || i17 == 8 || i17 == 10 || i17 == 12 || i17 == 14 || i17 == 16 || i17 == 18 || i17 == 20) {
            textView.setText(R.string.l91);
        }
        weImageView.setOnClickListener(new j(this));
        View view3 = this.f221086i;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        View viewFindViewById4 = view3.findViewById(R.id.avc);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById4;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context) { // from class: com.tencent.mm.plugin.wallet.wecoin.ui.BuyGoodsBottomDialog$initCustomView$layoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollHorizontally */
            public boolean getF92972n() {
                return false;
            }
        };
        linearLayoutManager.Q(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.N(i0Var);
        d dVar = new d(this);
        this.f221084g = dVar;
        recyclerView.setAdapter(dVar);
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(context) { // from class: com.tencent.mm.plugin.wallet.wecoin.ui.BuyGoodsBottomDialog$initCustomView$secondLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            /* renamed from: canScrollHorizontally */
            public boolean getF92972n() {
                return false;
            }
        };
        linearLayoutManager2.Q(0);
        View view4 = this.f221086i;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        View viewFindViewById5 = view4.findViewById(R.id.avg);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        RecyclerView recyclerView2 = (RecyclerView) viewFindViewById5;
        recyclerView2.setLayoutManager(linearLayoutManager2);
        recyclerView2.N(i0Var);
        d dVar2 = new d(this);
        this.f221085h = dVar2;
        recyclerView2.setAdapter(dVar2);
        View view5 = this.f221086i;
        if (view5 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        lq1.a.h(view5, "buy_coin_view");
        View view6 = this.f221086i;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        lq1.a.j(view6, ph5.c1.k(new oh5.l("coin_report_session_id", af4.r.f2940c), new oh5.l("coin_business_id", Integer.valueOf(af4.r.f2938a))));
        View view7 = this.f221086i;
        if (view7 == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        lq1.a.k(view7, 32, 25955);
        c(Boolean.TRUE);
        df4.h hVar3 = this.f221082e;
        hVar3.f210973e.observe(context, new e(this));
        hVar3.f210974f.observe(context, new f(this));
        hVar3.f210975g.observe(context, new g(this));
        hVar3.f210976h.observe(context, new h(this));
        df4.h hVar4 = this.f221082e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RechargeProductsDialogViewModel", "getCacheData, isCacheDataLoaded: %s", Boolean.valueOf(hVar4.f210979n));
        if (!hVar4.f210979n) {
            hVar4.f210979n = true;
            int iA = af4.s.a(hVar4.f210972d.f2916a);
            String str = (String) rg0.j1.u().d().p(iA + "USERINFO_WECOIN_PRICE_LIST_RESPONSE_STRING_SYNC", "");
            if (!(str == null || str.length() == 0)) {
                si3 si3Var2 = new si3();
                byte[] bytes = str.getBytes(wk5.c.f393262c);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                try {
                    si3Var2.parseFrom(bytes);
                    si3Var = si3Var2;
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            androidx.lifecycle.j0 j0Var = hVar4.f210976h;
            if (si3Var != null) {
                j0Var.postValue(si3Var);
            }
            si3 si3Var3 = (si3) j0Var.getValue();
            if (si3Var3 != null) {
                hVar4.f210978m = si3Var3.f409886g;
            }
            long jI = ff4.h.i();
            if (jI > 0) {
                hVar4.f210974f.postValue(Long.valueOf(jI));
            }
        }
        af4.n nVar = this.f221079b;
        int i18 = nVar.f2916a;
        int i19 = nVar.f2917b;
        int i26 = (int) nVar.f2926k;
        hVar4.A3(8, 1, 0, "");
        bf4.g gVar = new bf4.g(i19 >= 1 ? i19 : af4.s.a(i18), i18, Integer.valueOf(i26));
        hVar4.f210977i = gVar;
        ma5.g gVarJ = gVar.j();
        if (gVarJ != null) {
            gVarJ.s(new df4.g(hVar4, i19));
        }
        new bf4.e().j().s(new df4.f(hVar4));
    }

    public static final void a(s sVar, fy6 info) throws Resources.NotFoundException {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarX0;
        View view = sVar.f221086i;
        if (view == null) {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
        boolean zIsChecked = ((CheckBox) view.findViewById(R.id.lmb)).isChecked();
        df4.h hVar = sVar.f221082e;
        if (zIsChecked) {
            sVar.f221089l = true;
            af4.j jVar = sVar.f221090m;
            if (jVar != null) {
                jVar.a(sVar, Boolean.FALSE);
            }
            af4.e eVar = sVar.f221091n;
            if (eVar != null && (k0VarX0 = ((wj) eVar).f108883a.X0()) != null) {
                k0VarX0.changeScreenToPortrait();
            }
            com.tencent.mm.ui.widget.dialog.v1 v1Var = sVar.f221080c;
            if (v1Var == null) {
                kotlin.jvm.internal.o.o("mBottomSheet");
                throw null;
            }
            v1Var.o();
            ((qz.k) ((rz.p) bv4.n0.c(rz.p.class))).da();
            int i16 = sVar.f221079b.f2916a;
            hVar.getClass();
            FragmentActivity context = sVar.f221078a;
            kotlin.jvm.internal.o.g(context, "context");
            kotlin.jvm.internal.o.g(info, "info");
            af4.n nVar = new af4.n();
            nVar.f2921f = info.f399505d;
            nVar.f2920e = hVar.f210978m;
            nVar.f2916a = i16;
            String str = hVar.f210981p;
            if (str == null) {
                kotlin.jvm.internal.o.o("mSceneSessionID");
                throw null;
            }
            nVar.f2918c = str;
            af4.n nVar2 = hVar.f210972d;
            nVar.f2919d = nVar2.f2919d;
            nVar.f2917b = nVar2.f2917b;
            nVar.f2926k = nVar2.f2926k;
            nVar.f2927l = (si3) hVar.f210976h.getValue();
            nVar.f2923h = info.f399506e;
            df4.i0.f210986e.c(context, nVar);
        } else {
            sVar.b();
        }
        hVar.B3(5);
    }

    public final void b() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f221078a, R.anim.y);
        View view = this.f221086i;
        if (view != null) {
            ((LinearLayout) view.findViewById(R.id.lmc)).startAnimation(animationLoadAnimation);
        } else {
            kotlin.jvm.internal.o.o("mCustomView");
            throw null;
        }
    }

    public final void c(Boolean bool) {
        com.tencent.mm.ui.widget.dialog.r3 r3VarG;
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            FragmentActivity fragmentActivity = this.f221078a;
            r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(fragmentActivity, fragmentActivity.getString(R.string.ggc), true, 3, new n(this));
        } else {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f221088k;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            r3VarG = null;
        }
        this.f221088k = r3VarG;
    }

    public void d() {
        com.tencent.mm.ui.widget.dialog.v1 v1Var = this.f221080c;
        if (v1Var != null) {
            v1Var.o();
        } else {
            kotlin.jvm.internal.o.o("mBottomSheet");
            throw null;
        }
    }
}
