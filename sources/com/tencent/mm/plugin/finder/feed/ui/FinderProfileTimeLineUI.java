package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.ap;
import com.tencent.mm.plugin.finder.feed.bp;
import com.tencent.mm.plugin.finder.feed.cp;
import com.tencent.mm.plugin.finder.feed.dp;
import com.tencent.mm.plugin.finder.feed.gp;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.feed.mp;
import com.tencent.mm.plugin.finder.feed.qp;
import com.tencent.mm.plugin.finder.feed.tp;
import com.tencent.mm.plugin.finder.feed.xo;
import com.tencent.mm.plugin.finder.feed.zo;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI;
import com.tencent.mm.plugin.finder.view.ContactUninterestEventListener;
import com.tencent.mm.plugin.finder.view.FinderFavDrawer;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderProfileDrawerUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.qy;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.ws3;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderProfileTimeLineUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderFeedDetailUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public class FinderProfileTimeLineUI extends MMFinderFeedDetailUI implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int L = 0;
    public Boolean A;
    public boolean B;
    public boolean C;
    public long D;
    public int F;
    public ws3 H;

    /* renamed from: r */
    public gp f103729r;

    /* renamed from: s */
    public RefreshLoadMoreLayout f103730s;

    /* renamed from: t */
    public FinderLikeDrawer f103731t;

    /* renamed from: u */
    public FinderLikeDrawer f103732u;

    /* renamed from: v */
    public FinderFavDrawer f103733v;

    /* renamed from: w */
    public tp f103734w;

    /* renamed from: x */
    public String f103735x;

    /* renamed from: y */
    public boolean f103736y;

    /* renamed from: z */
    public long f103737z;

    /* renamed from: q */
    public final String f103728q = "Finder.FinderProfileTimeLineUI";
    public String E = "";
    public String G = "";
    public String I = "";

    /* renamed from: J */
    public final oh5.g f103727J = oh5.h.a(new fh(this));
    public final dh K = new dh();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        boolean z16 = kotlin.jvm.internal.o.b(getIntent().getStringExtra("finder_username"), np2.c.e(this)) && getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false);
        int intExtra = getIntent().getIntExtra("KEY_SPECIFY_COMMENTSCENE", 0);
        return intExtra != 0 ? intExtra : z16 ? 8 : 1;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    public gp T6(MMActivity context, String username, boolean z16, long j16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(username, "username");
        return new gp(context, username, z16, j16, this.C, this.D, this.E, this.F, this.G, this.H, this.I);
    }

    public final y32.o U6() {
        return (y32.o) ((oh5.n) this.f103727J).getValue();
    }

    public final void V6() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f103728q, "goBack", null);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (((com.tencent.mm.plugin.finder.viewmodel.component.ni) zVar.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.ni.class)).onBackPressed()) {
            return;
        }
        com.tencent.mm.plugin.finder.playlist.x1 x1Var = (com.tencent.mm.plugin.finder.playlist.x1) zVar.a(this).e(com.tencent.mm.plugin.finder.playlist.x1.class);
        if (x1Var != null && x1Var.onBackPressed()) {
            return;
        }
        FinderProfileDrawerUIC finderProfileDrawerUIC = (FinderProfileDrawerUIC) zVar.a(this).e(FinderProfileDrawerUIC.class);
        if (finderProfileDrawerUIC != null && finderProfileDrawerUIC.onBackPressed()) {
            return;
        }
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.z7 z7Var = (com.tencent.mm.plugin.finder.viewmodel.component.z7) zVar.a(context2).e(com.tencent.mm.plugin.finder.viewmodel.component.z7.class);
        if (z7Var != null && z7Var.B3()) {
            return;
        }
        gp gpVar = this.f103729r;
        if (gpVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.view.s4 s4VarC2 = gpVar.c2();
        if (s4VarC2 != null && s4VarC2.b()) {
            s4VarC2.a();
            return;
        }
        FinderLikeDrawer finderLikeDrawer = this.f103731t;
        if (finderLikeDrawer == null) {
            kotlin.jvm.internal.o.o("likeDrawer");
            throw null;
        }
        if (finderLikeDrawer.q()) {
            FinderLikeDrawer finderLikeDrawer2 = this.f103731t;
            if (finderLikeDrawer2 != null) {
                finderLikeDrawer2.u();
                return;
            } else {
                kotlin.jvm.internal.o.o("likeDrawer");
                throw null;
            }
        }
        FinderLikeDrawer finderLikeDrawer3 = this.f103732u;
        if (finderLikeDrawer3 == null) {
            kotlin.jvm.internal.o.o("friendLikeDrawer");
            throw null;
        }
        if (finderLikeDrawer3.q()) {
            FinderLikeDrawer finderLikeDrawer4 = this.f103732u;
            if (finderLikeDrawer4 != null) {
                finderLikeDrawer4.u();
                return;
            } else {
                kotlin.jvm.internal.o.o("friendLikeDrawer");
                throw null;
            }
        }
        FinderFavDrawer finderFavDrawer = this.f103733v;
        if (finderFavDrawer == null) {
            kotlin.jvm.internal.o.o("friendFavDrawer");
            throw null;
        }
        if (!finderFavDrawer.q()) {
            androidx.lifecycle.c1 c1VarA = zVar.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            if (((com.tencent.mm.plugin.finder.viewmodel.component.pg) c1VarA).C3(false)) {
                return;
            }
            finish();
            return;
        }
        FinderFavDrawer finderFavDrawer2 = this.f103733v;
        if (finderFavDrawer2 == null) {
            kotlin.jvm.internal.o.o("friendFavDrawer");
            throw null;
        }
        if (finderFavDrawer2.q()) {
            finderFavDrawer2.n(true);
        }
    }

    public void W6() {
        gp gpVar = this.f103729r;
        if (gpVar != null) {
            AbstractList dataListJustForAdapter = gpVar.n().getDataListJustForAdapter();
            Iterator it = dataListJustForAdapter.iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                kotlin.jvm.internal.o.f(next, "next(...)");
                sf2.j5 j5Var = (sf2.j5) next;
                if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getIsProfileAdFeed()) {
                    it.remove();
                }
            }
            Intent intent = getIntent();
            gp gpVar2 = this.f103729r;
            if (gpVar2 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            j42.z.b(intent, 0, dataListJustForAdapter, gpVar2.n().getLastBuffer(), null);
            setResult(-1, getIntent());
        }
    }

    public final void X6() {
        if (!com.tencent.mm.ui.oj.y()) {
            U6().f429274l.setVisibility(8);
            U6().f429273k.setVisibility(8);
            U6().f429269g.setVisibility(8);
            return;
        }
        U6().f429274l.setVisibility(0);
        U6().f429273k.setVisibility(0);
        U6().f429269g.setVisibility(4);
        if (com.tencent.mm.ui.oj.t0()) {
            if (com.tencent.mm.ui.ui.b(this)) {
                U6().f429275m.setImageResource(R.raw.icons_outlined_merge);
            } else {
                U6().f429275m.setImageResource(R.raw.icons_outlined_sperated);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        a20 a20Var = a20.f118939a;
        if ((((Number) ((o32.g) ((oh5.n) a20.f119046h1).getValue()).p()).intValue() == 1 && this.B && kotlin.jvm.internal.o.b(this.A, Boolean.TRUE)) ? false : true) {
            W6();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(this.f103728q, "can't save loader data,because hasFinish=" + this.B + ",needBackData=" + this.A, null);
        }
        super.finish();
        this.B = true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b7e;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{com.tencent.mm.plugin.finder.viewmodel.component.di.class, FinderBulletUIC.class, j70.class, FinderSpeedControlUIC.class, qy.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, f73.n.class, dj2.h.class, xo2.f.class, com.tencent.mm.plugin.finder.viewmodel.component.f4.class, com.tencent.mm.plugin.finder.viewmodel.component.pg.class, com.tencent.mm.plugin.finder.viewmodel.component.ni.class, com.tencent.mm.plugin.finder.viewmodel.component.y7.class, com.tencent.mm.plugin.finder.viewmodel.component.z7.class, d05.a0.a(kotlin.jvm.internal.i0.a(pp2.s8.class))});
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj;
        h42.c cVarO0;
        h42.c cVarO02;
        h42.c cVarO03;
        b32.g gVar = b32.h.f11556a;
        String str = this.f103735x;
        kotlin.jvm.internal.o.d(str);
        b32.s1 s1VarB = gVar.b(str);
        setMMTitle(s1VarB != null ? s1VarB.G0() : "");
        View viewFindViewById = findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103730s = (RefreshLoadMoreLayout) viewFindViewById;
        setBackBtn(new ah(this));
        String str2 = this.f103735x;
        kotlin.jvm.internal.o.d(str2);
        gp gpVarT6 = T6(this, str2, this.f103736y, this.f103737z);
        this.f103729r = gpVarT6;
        if (gpVarT6 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        tp tpVar = new tp(this, gpVarT6);
        gp gpVar = this.f103729r;
        if (gpVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        gpVar.f100977u = tpVar;
        int i16 = gpVar.f100965f ? 8 : 1;
        FinderProfileFeedLoader finderProfileFeedLoaderN = gpVar.n();
        if (!(finderProfileFeedLoaderN instanceof FinderProfileFeedLoader)) {
            finderProfileFeedLoaderN = null;
        }
        if (finderProfileFeedLoaderN != null) {
            finderProfileFeedLoaderN.setFetchEndCallback(new zo(gpVar));
        }
        FinderProfileFeedLoader finderProfileFeedLoaderN2 = gpVar.n();
        if (!(finderProfileFeedLoaderN2 instanceof FinderProfileFeedLoader)) {
            finderProfileFeedLoaderN2 = null;
        }
        if (finderProfileFeedLoaderN2 != null) {
            finderProfileFeedLoaderN2.setTopFetchEndCallback(new ap(gpVar));
        }
        gpVar.F.alive();
        gpVar.G.alive();
        gpVar.H.alive();
        ContactUninterestEventListener contactUninterestEventListener = new ContactUninterestEventListener(gpVar.n());
        gpVar.C = contactUninterestEventListener;
        contactUninterestEventListener.alive();
        xm2.j7 j7Var = gpVar.E;
        tp tpVar2 = gpVar.f100977u;
        kotlin.jvm.internal.o.d(tpVar2);
        xm2.j7.t0(j7Var, tpVar2.f103242d, null, new xo(gpVar), false, 8, null);
        boolean z16 = ((Boolean) ((q32.a) ((oh5.n) a20.f119015f0).getValue()).p()).booleanValue() || ((Boolean) ((q32.a) ((oh5.n) a20.f119030g0).getValue()).p()).booleanValue();
        MMActivity activity = gpVar.f100963d;
        if (z16) {
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            f73.n nVar = (f73.n) zVar.a(activity).a(f73.n.class);
            DataBuffer dataListJustForAdapter = gpVar.n().getDataListJustForAdapter();
            xm2.j7 j7Var2 = gpVar.E;
            jz jzVar = (jz) zVar.a(activity).a(jz.class);
            nVar.C3(dataListJustForAdapter, 0, j7Var2, jzVar != null ? pp2.k9.O0(jzVar, 0, 1, null) : null, -1);
        }
        bp bpVar = new bp(gpVar);
        int i17 = gpVar.f100982z;
        com.tencent.mm.plugin.finder.feed.model.m0 m0Var = gpVar.f100979w;
        m0Var.v0(i17, i16, bpVar);
        tp tpVar3 = gpVar.f100977u;
        RecyclerView recyclerView = tpVar3 != null ? tpVar3.getRecyclerView() : null;
        FinderRecyclerView finderRecyclerView = recyclerView instanceof FinderRecyclerView ? (FinderRecyclerView) recyclerView : null;
        if (finderRecyclerView != null) {
            finderRecyclerView.setSkipsTouchInterceptionListener(gpVar.f100962J);
        }
        fz fzVar = jz.f126821y1;
        jz jzVarF = fzVar.f(activity);
        if (jzVarF != null && (cVarO03 = pp2.k9.O0(jzVarF, 0, 1, null)) != null) {
            cVarO03.a(m0Var);
        }
        d05.z zVar2 = d05.z.f207384a;
        gpVar.D = new fk2.m3(((jz) zVar2.a(activity).a(jz.class)).J3()).f230475b;
        jz jzVarF2 = fzVar.f(activity);
        if (jzVarF2 != null && (cVarO02 = pp2.k9.O0(jzVarF2, 0, 1, null)) != null) {
            h42.d dVar = gpVar.D;
            if (dVar == null) {
                kotlin.jvm.internal.o.o("observerForExposeReport");
                throw null;
            }
            cVarO02.a(dVar);
        }
        pp2.i7 i7Var = gpVar.f100980x;
        cp cpVar = new cp(gpVar);
        tp tpVar4 = gpVar.f100977u;
        com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) i7Var;
        e4Var.x0(cpVar, tpVar4 != null ? tpVar4.getRecyclerView() : null);
        jz jzVarF3 = fzVar.f(activity);
        if (jzVarF3 != null && (cVarO0 = pp2.k9.O0(jzVarF3, 0, 1, null)) != null) {
            e4Var.getClass();
            cVarO0.a(e4Var);
        }
        ((FinderFeedMegaVideoBtnAnimUIC) zVar2.a(activity).a(FinderFeedMegaVideoBtnAnimUIC.class)).C3(tpVar.getRecyclerView());
        RefreshLoadMoreLayout refreshLoadMoreLayout = tpVar.f103245g;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.setActionCallback(new mp(tpVar));
        Pattern pattern = ah0.v.f3296a;
        ah0.v.I(e65.u.d(), new qp(tpVar));
        int iIntValue = ((Number) a20.f118939a.w().p()).intValue();
        RecyclerView recyclerView2 = tpVar.f103246h;
        if (iIntValue == -1) {
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            o35.x.e(recyclerView2, ph5.c0.i(new int[]{4, 6}, new int[]{2, 3}), null, null, 6, null);
        }
        MMActivity activity2 = tpVar.f103242d;
        kotlin.jvm.internal.o.g(activity2, "activity");
        androidx.lifecycle.c1 c1VarA = zVar2.a(activity2).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        h42.n nVarM3 = ((jz) c1VarA).M3(-1);
        if (nVarM3 != null) {
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            nVarM3.d(recyclerView2);
        }
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        if ((recyclerView2 instanceof FinderRecyclerView) && (recyclerView2.getLayoutManager() instanceof LinearLayoutManager)) {
            FinderRecyclerView finderRecyclerView2 = (FinderRecyclerView) recyclerView2;
            RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            obj = null;
            FinderRecyclerView.h1(finderRecyclerView2, (LinearLayoutManager) layoutManager, null, 2, null);
        } else {
            obj = null;
        }
        Dispatcher.register$default(tpVar.f103244f.n(), tpVar.f103248m, false, 2, obj);
        this.f103734w = tpVar;
        com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
        this.f103731t = pbVar.a(this, getWindow(), 2, false);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f103732u = pbVar.a(context, getWindow(), 1, false);
        com.tencent.mm.plugin.finder.view.r8 r8Var = FinderFavDrawer.B;
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        this.f103733v = r8Var.a(context2, getWindow(), 0);
        AppCompatActivity context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        pbVar.a(context3, getWindow(), 4, false);
        View viewFindViewById2 = findViewById(R.id.ggn);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderProfileTimeLineUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/FinderProfileTimeLineUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        findViewById(R.id.aa9).setOnClickListener(new bh(this));
        TextView textView = (TextView) findViewById(R.id.ggl);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context4 = getContext();
        String strG0 = s1VarB != null ? s1VarB.G0() : "";
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context4, strG0));
        View decorView = getWindow().getDecorView();
        kotlin.jvm.internal.o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1024 | 256);
        getWindow().setStatusBarColor(0);
        getController().W0(this, getResources().getColor(R.color.a9e));
        com.tencent.mm.ui.t0.a(this, false);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.w(new ColorDrawable(0));
            supportActionBar.o();
        }
        ((ViewGroup) findViewById(R.id.ggn)).setPadding(0, com.tencent.mm.ui.nk.h(this), 0, 0);
        X6();
        U6().f429274l.setOnClickListener(new zg(this));
        getController().O0(true);
        setNavigationbarColor(-16777216);
        ((ViewGroup) findViewById(R.id.m67)).setBackgroundColor(getResources().getColor(R.color.rk));
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f103730s;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.bs8, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout2.setLoadMoreFooter(viewInflate);
        WeImageView weImageView = (WeImageView) findViewById(R.id.aa4);
        if (weImageView != null) {
            weImageView.setIconColor(getResources().getColor(R.color.u4));
        }
        View viewFindViewById3 = findViewById(R.id.g8o);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderProfileTimeLineUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/feed/ui/FinderProfileTimeLineUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setOnClickListener(new ch(this));
        com.tencent.mm.plugin.finder.viewmodel.component.pg pgVar = (com.tencent.mm.plugin.finder.viewmodel.component.pg) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.viewmodel.component.pg.class);
        gp gpVar2 = this.f103729r;
        if (gpVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        pgVar.f127399n = gpVar2.n();
        pgVar.I3(getIntent().getExtras());
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        V6();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        X6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, JSONException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        qq1.c cVar = qq1.c.FinderProfileTimelineUI;
        ((kq1.a) vVar).Ld(this, cVar);
        this.f103735x = getIntent().getStringExtra("finder_username");
        boolean zEquals = false;
        this.f103736y = getIntent().getBooleanExtra("KEY_FINDER_SELF_FLAG", false);
        this.f103737z = getIntent().getLongExtra("KEY_FROM_TOPIC_ID", 0L);
        this.C = getIntent().getBooleanExtra("key_from_profile_search", false);
        this.D = getIntent().getLongExtra("feed_encrypted_object_id", 0L);
        String stringExtra = getIntent().getStringExtra("feed_object_nonceId");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.E = stringExtra;
        this.F = getIntent().getIntExtra("key_reuqest_scene", 0);
        this.G = getIntent().getStringExtra("key_session_id");
        ws3 ws3Var = new ws3();
        ws3Var.set(0, Integer.valueOf(getIntent().getIntExtra("KEY_JSAPI_SOURCE_TYPE", 0)));
        String stringExtra2 = getIntent().getStringExtra("KEY_JSAPI_SOURCE_BUFFER");
        if (stringExtra2 != null) {
            ws3Var.set(1, stringExtra2);
        }
        this.H = ws3Var;
        String stringExtra3 = getIntent().getStringExtra("feed_encrypted_object_id");
        this.I = stringExtra3 != null ? stringExtra3 : "";
        if (getIntent().hasExtra("KEY_REQUEST_BACK_DATA")) {
            this.A = Boolean.valueOf(getIntent().getBooleanExtra("KEY_REQUEST_BACK_DATA", false));
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f103728q, "username " + this.f103735x + ", selfFlag " + this.f103736y + ", topicId " + this.f103737z + ", needBackData " + this.A, null);
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f103735x)) {
            finish();
            return;
        }
        String str = this.f103735x;
        if (str != null) {
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            zEquals = str.equals(np2.c.e(context));
        }
        if (zEquals) {
            boolean z16 = this.f103736y;
        }
        initView();
        tp tpVar = this.f103734w;
        if (tpVar != null) {
            tpVar.getRecyclerView().f(this.K);
        }
        if (getIntent().hasExtra("key_extra_info")) {
            long longExtra = getIntent().getLongExtra("KEY_FINDER_FEEDID", 0L);
            AppCompatActivity context2 = getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
            if (jzVar != null) {
                jzVar.f4(longExtra, this.f103735x);
            }
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, cVar);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).sd(this, qq1.a.Finder);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Rd(this, getClass().getSimpleName());
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(this, 40, 24184);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(this, new eh(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        tp tpVar = this.f103734w;
        if (tpVar != null) {
            tpVar.getRecyclerView().U0(this.K);
        }
        super.onDestroy();
        tp tpVar2 = this.f103734w;
        if (tpVar2 != null) {
            gp gpVar = tpVar2.f103244f;
            gpVar.n().unregister(tpVar2.f103248m);
            gpVar.onDetach();
            tpVar2.getRecyclerView().setAdapter(null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        tp tpVar = this.f103734w;
        pp2.qa.K3(qaVar, tpVar != null ? tpVar.getRecyclerView() : null, yc2.u1.f434586f, "1", yc2.w.f434644f, 0, 0L, 0, 112, null);
        rz.p pVar = (rz.p) bv4.n0.c(rz.p.class);
        String strYa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya();
        String simpleName = getClass().getSimpleName();
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i16 = rz.p.S0;
        long j16 = jCurrentTimeMillis - rz.o.f350842a;
        long j17 = rz.o.f350842a;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE = fx1.b.e();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strE2 = ay1.c.g().e();
        ux1.j[] jVarArr = ux1.j.f376747d;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        String str = rz.m.f350841a;
        kotlin.jvm.internal.o.d(strC);
        ((qz.k) pVar).aa(new vx1.g(strYa, simpleName, j16, j17, jCurrentTimeMillis2, strE, strE2, 0, false, str, null, strC, false, 0, false, 0, 0, null, 259328, null));
        tp tpVar2 = this.f103734w;
        if (tpVar2 != null) {
            tpVar2.f103244f.A.getClass();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        gp gpVar;
        tp tpVar;
        super.onResume();
        rj.l lVar = sf2.f0.f355334a;
        String str = this.f103735x;
        if (str == null) {
            str = "";
        }
        sf2.f0.f355335b = str;
        tp tpVar2 = this.f103734w;
        if (tpVar2 != null && (tpVar = (gpVar = tpVar2.f103244f).f100977u) != null) {
            tpVar.getRecyclerView().post(new dp(gpVar));
        }
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        tp tpVar3 = this.f103734w;
        pp2.qa.K3(qaVar, tpVar3 != null ? tpVar3.getRecyclerView() : null, yc2.u1.f434586f, "1", yc2.w.f434643e, 0, 0L, 0, 112, null);
        int i16 = rz.p.S0;
        rz.o.f350842a = System.currentTimeMillis();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f103728q, "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }
}
