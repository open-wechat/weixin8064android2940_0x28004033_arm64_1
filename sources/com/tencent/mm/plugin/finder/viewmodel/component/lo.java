package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.refreshLayout.WxRefreshLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes2.dex */
public final class lo extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f127029d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f127030e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f127031f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f127032g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f127033h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f127034i;

    /* renamed from: m, reason: collision with root package name */
    public int f127035m;

    /* renamed from: n, reason: collision with root package name */
    public int f127036n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f127037o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f127038p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f127039q;

    /* renamed from: r, reason: collision with root package name */
    public long f127040r;

    /* renamed from: s, reason: collision with root package name */
    public long f127041s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f127042t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f127043u;

    /* renamed from: v, reason: collision with root package name */
    public final ho f127044v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127029d = oh5.h.a(new vn(this));
        oh5.h.a(new fo(this));
        this.f127030e = oh5.h.a(new jo(this));
        this.f127031f = oh5.h.a(new ko(this));
        this.f127032g = oh5.h.a(new io(this));
        this.f127034i = true;
        this.f127035m = -1;
        this.f127037o = true;
        this.f127038p = true;
        this.f127044v = new ho(this);
    }

    public final y32.r B3() {
        return (y32.r) this.f127029d.getValue();
    }

    public final com.tencent.mm.plugin.finder.feed.b7 C3() {
        return (com.tencent.mm.plugin.finder.feed.b7) this.f127032g.getValue();
    }

    public final RecyclerView D3() {
        return (RecyclerView) this.f127030e.getValue();
    }

    public final WxRefreshLayout E3() {
        return (WxRefreshLayout) this.f127031f.getValue();
    }

    public final void F3() throws XmlPullParserException, JSONException, Resources.NotFoundException, IOException {
        d05.u uVar = d05.u.f207372a;
        FinderItem finderItem = ((oo) uVar.b(getContext()).a(oo.class)).f127309e;
        if (finderItem == null) {
            finderItem = new FinderItem();
        }
        FinderItem finderItem2 = finderItem;
        D3().setLayoutManager(new LinearLayoutManager(getContext()));
        D3().N(C3().b(getContext()));
        int iF = j42.i0.F(finderItem2.getFeedObject());
        FinderCommentDrawer finderCommentDrawer = new FinderCommentDrawer(getContext());
        finderCommentDrawer.setPresenter(C3());
        tn2.n nVar = new tn2.n(C3());
        nVar.y(finderCommentDrawer);
        nVar.g(getContext(), finderCommentDrawer.getHeaderLayout(), false);
        nVar.v(getContext(), finderCommentDrawer.getCenterLayout());
        Activity context = getContext();
        FrameLayout placeholderDrawerFooter = B3().f429295g;
        kotlin.jvm.internal.o.f(placeholderDrawerFooter, "placeholderDrawerFooter");
        nVar.w(context, placeholderDrawerFooter, false);
        nVar.n().setHideFooterAtModeDefault(true);
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.f43932b, (ViewGroup) D3(), false);
        Activity context2 = getContext();
        View viewFindViewById = viewInflate.findViewById(R.id.gys);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        nVar.x(context2, (FrameLayout) viewFindViewById);
        B3().f429292d.setOnClickListener(new wn(this));
        C3().V.add(new zn(this));
        E3().setOnSimpleAction(new ao(this));
        eo eoVar = new eo(this, getContext());
        finderCommentDrawer.setCenterLayout(eoVar);
        nVar.f366031r = viewInflate;
        nVar.f366027n = eoVar;
        RecyclerView recyclerViewD3 = D3();
        kotlin.jvm.internal.o.f(recyclerViewD3, "<get-recyclerView>(...)");
        finderCommentDrawer.setRecyclerView(recyclerViewD3);
        finderCommentDrawer.setReason(10001);
        C3().Q(finderCommentDrawer, nVar, finderItem2, null, iF, false, 0L, null, true, false, 0L, false, false, false, 2);
        ((FinderBulletUIC) uVar.c(getActivity()).a(FinderBulletUIC.class)).f125464g = new co(this);
        getActivity().getWindow().getDecorView().postDelayed(new Cdo(this), 380L);
        B3().f429290b.a(new sn(this, B3().f429294f.findViewById(R.id.fs6)));
        AppBarLayout appbarLayout = B3().f429290b;
        kotlin.jvm.internal.o.f(appbarLayout, "appbarLayout");
        s65.a1.h(appbarLayout, new tn(this));
        RecyclerView recyclerView = B3().f429296h;
        kotlin.jvm.internal.o.f(recyclerView, "recyclerView");
        s65.a1.h(recyclerView, new un(this));
        zl2.x0 x0Var = (zl2.x0) uVar.b(getContext()).a(zl2.x0.class);
        FinderCommentDrawer finderCommentDrawer2 = C3().L;
        FinderCommentFooter footer = finderCommentDrawer2 != null ? finderCommentDrawer2.getFooter() : null;
        if (footer == null) {
            x0Var.getClass();
            return;
        }
        x0Var.f446150e.add(footer);
        com.tencent.mm.ui.tools.z3 z3Var = x0Var.f446149d;
        if (z3Var != null) {
            z3Var.e();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G3() {
        /*
            Method dump skipped, instructions count: 466
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.lo.G3():void");
    }

    public final void I3(boolean z16) {
        FinderCommentFooter footer;
        FinderCommentFooter footer2;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ImmersiveCommentUIC", "[showCommentFooter] isShow=" + z16, null);
        if (z16) {
            FinderCommentDrawer finderCommentDrawer = C3().L;
            if (finderCommentDrawer == null || (footer2 = finderCommentDrawer.getFooter()) == null) {
                return;
            }
            footer2.G(true);
            return;
        }
        FinderCommentDrawer finderCommentDrawer2 = C3().L;
        if (finderCommentDrawer2 == null || (footer = finderCommentDrawer2.getFooter()) == null) {
            return;
        }
        footer.u();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        FinderCommentFooter footer;
        if (C3().L == null) {
            return super.onBackPressed();
        }
        FinderCommentDrawer finderCommentDrawer = C3().L;
        if ((finderCommentDrawer == null || (footer = finderCommentDrawer.getFooter()) == null || footer.getFooterMode() != 0) ? false : true) {
            if (B3().f429290b.getHeight() - B3().f429290b.getBottom() == 0) {
                return super.onBackPressed();
            }
            B3().f429290b.d(true, true, true);
            return true;
        }
        FinderCommentDrawer finderCommentDrawer2 = C3().L;
        FinderCommentFooter footer2 = finderCommentDrawer2 != null ? finderCommentDrawer2.getFooter() : null;
        if (footer2 != null) {
            footer2.setFooterMode(0);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) throws XmlPullParserException, JSONException, Resources.NotFoundException, IOException {
        super.onCreateAfter(bundle);
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0.f270956a.a(this.f127044v);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderItem finderItem = ((oo) zVar.a((AppCompatActivity) context).a(oo.class)).f127309e;
        if (finderItem == null) {
            finderItem = new FinderItem();
        }
        if (!this.f127033h || finderItem.isPostFinish()) {
            F3();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        getActivity().getWindow().setSoftInputMode(48);
        this.f127033h = getIntent().getBooleanExtra("key_posting_scene", false);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() throws JSONException {
        C3().onDetach();
        ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
        im2.e0.f270956a.r(this.f127044v);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onWindowFocusChanged(boolean z16) {
        FinderCommentFooter footer;
        com.tencent.mm.ui.tools.z3 z3Var;
        super.onWindowFocusChanged(z16);
        if (!z16) {
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            zl2.x0 x0Var = (zl2.x0) zVar.a((AppCompatActivity) context).a(zl2.x0.class);
            FinderCommentDrawer finderCommentDrawer = C3().L;
            footer = finderCommentDrawer != null ? finderCommentDrawer.getFooter() : null;
            ArrayList arrayList = x0Var.f446150e;
            kotlin.jvm.internal.m0.a(arrayList).remove(footer);
            if (!arrayList.isEmpty() || (z3Var = x0Var.f446149d) == null) {
                return;
            }
            z3Var.d();
            return;
        }
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        zl2.x0 x0Var2 = (zl2.x0) zVar2.a((AppCompatActivity) context2).a(zl2.x0.class);
        FinderCommentDrawer finderCommentDrawer2 = C3().L;
        footer = finderCommentDrawer2 != null ? finderCommentDrawer2.getFooter() : null;
        if (footer == null) {
            x0Var2.getClass();
            return;
        }
        x0Var2.f446150e.add(footer);
        com.tencent.mm.ui.tools.z3 z3Var2 = x0Var2.f446149d;
        if (z3Var2 != null) {
            z3Var2.e();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127029d = oh5.h.a(new vn(this));
        oh5.h.a(new fo(this));
        this.f127030e = oh5.h.a(new jo(this));
        this.f127031f = oh5.h.a(new ko(this));
        this.f127032g = oh5.h.a(new io(this));
        this.f127034i = true;
        this.f127035m = -1;
        this.f127037o = true;
        this.f127038p = true;
        this.f127044v = new ho(this);
    }
}
