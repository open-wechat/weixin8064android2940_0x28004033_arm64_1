package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.GridLayoutManager;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavTagAddNotifyEvent;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;
import com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavFeedFragment;
import com.tencent.mm.plugin.finder.ui.fav.FinderGlobalFavLoaderMoreFooter;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import wq4.gm0;

/* loaded from: classes3.dex */
public final class q7 {

    /* renamed from: a */
    public final MMActivity f95674a;

    /* renamed from: b */
    public final View f95675b;

    /* renamed from: c */
    public final View f95676c;

    /* renamed from: d */
    public final View f95677d;

    /* renamed from: e */
    public final View f95678e;

    /* renamed from: f */
    public final LinearLayout f95679f;

    /* renamed from: g */
    public final FavTopTagPanel f95680g;

    /* renamed from: h */
    public final View f95681h;

    /* renamed from: i */
    public final View f95682i;

    /* renamed from: j */
    public final ScrollView f95683j;

    /* renamed from: k */
    public final View f95684k;

    /* renamed from: l */
    public final View f95685l;

    /* renamed from: m */
    public MaxHeightFrameLayout f95686m;

    /* renamed from: n */
    public final InputMethodManager f95687n;

    /* renamed from: o */
    public p8 f95688o;

    /* renamed from: p */
    public final ArrayList f95689p;

    /* renamed from: q */
    public boolean f95690q;

    /* renamed from: r */
    public kt4.a f95691r;

    /* renamed from: s */
    public IListener f95692s;

    public q7(MMActivity context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f95674a = context;
        View viewFindViewById = context.findViewById(R.id.dvw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f95675b = viewFindViewById;
        View viewFindViewById2 = context.findViewById(R.id.du4);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f95676c = viewFindViewById2;
        View viewFindViewById3 = context.findViewById(R.id.dvc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f95677d = viewFindViewById3;
        View viewFindViewById4 = context.findViewById(R.id.hx0);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f95678e = viewFindViewById4;
        View viewFindViewById5 = context.findViewById(R.id.dww);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f95679f = (LinearLayout) viewFindViewById5;
        View viewFindViewById6 = context.findViewById(R.id.dwx);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f95680g = (FavTopTagPanel) viewFindViewById6;
        View viewFindViewById7 = context.findViewById(R.id.m6r);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f95681h = viewFindViewById7;
        View viewFindViewById8 = context.findViewById(R.id.ii5);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f95682i = viewFindViewById8;
        View viewFindViewById9 = context.findViewById(R.id.dwy);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f95683j = (ScrollView) viewFindViewById9;
        View viewFindViewById10 = context.findViewById(R.id.dwv);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f95684k = viewFindViewById10;
        View viewFindViewById11 = context.findViewById(R.id.dtf);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f95685l = viewFindViewById11;
        Object systemService = context.getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.f95687n = (InputMethodManager) systemService;
        this.f95689p = new ArrayList();
    }

    public static final void a(q7 q7Var) {
        a12.f0 searchInfo = q7Var.f95680g.getSearchInfo();
        MMActivity activity = q7Var.f95674a;
        kotlin.jvm.internal.o.g(activity, "activity");
        r9 r9Var = (r9) d05.z.f207384a.a(activity).a(r9.class);
        ArrayList types = searchInfo.f448a;
        ArrayList tags = searchInfo.f449b;
        ArrayList keys = searchInfo.f450c;
        r9Var.getClass();
        kotlin.jvm.internal.o.g(types, "types");
        kotlin.jvm.internal.o.g(tags, "tags");
        kotlin.jvm.internal.o.g(keys, "keys");
        if (com.tencent.mm.sdk.platformtools.x8.L0(types) && com.tencent.mm.sdk.platformtools.x8.L0(tags) && com.tencent.mm.sdk.platformtools.x8.L0(keys)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[changeCoreList] types and tags and keys all empty", null);
            r9Var.D3().setVisibility(0);
            r9Var.E3().setVisibility(8);
            View viewF3 = r9Var.F3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewF3, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "changeCoreList", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "changeCoreList", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var = r9Var.f95721i;
            if (i0Var == null) {
                kotlin.jvm.internal.o.o("mFavGallery");
                throw null;
            }
            i0Var.g(8);
            Object value = ((oh5.n) r9Var.f95720h).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            View view = (View) value;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "changeCoreList", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "changeCoreList", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            r9Var.f95729t = false;
            return;
        }
        r9Var.f95729t = true;
        ArrayList arrayList3 = new ArrayList();
        if (!com.tencent.mm.sdk.platformtools.x8.L0(types)) {
            Iterator it = types.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                kotlin.jvm.internal.o.d(str);
                int i16 = kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cdd)) ? 22 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cd9)) ? 21 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cd2)) ? 20 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cdf)) ? 5 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cda)) ? 7 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cdh)) ? 3 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cd1)) ? 8 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cde)) ? 17 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cdc)) ? 18 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.cd_)) ? 6 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.ccy)) ? 19 : kotlin.jvm.internal.o.b(str, is4.a.r(r9Var.getContext(), R.string.ccz)) ? 23 : -1;
                if (i16 == -1) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[getTypeIntValue] fail, typeName = ".concat(str), null);
                }
                if (i16 != -1) {
                    arrayList3.add(Integer.valueOf(i16));
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[changeCoreList] types = " + types, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[changeCoreList] intTypes = " + arrayList3, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[changeCoreList] tags = " + tags, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[changeCoreList] keys = " + keys, null);
        r9Var.f95735z = arrayList3;
        com.tencent.mm.plugin.fav.ui.adapter.c cVar = r9Var.f95722m;
        if (cVar == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        cVar.d(arrayList3, keys, tags);
        com.tencent.mm.plugin.fav.ui.adapter.c cVar2 = r9Var.f95722m;
        if (cVar2 == null) {
            kotlin.jvm.internal.o.o("mResultAdapter");
            throw null;
        }
        cVar2.notifyDataSetChanged();
        StringBuilder sb6 = new StringBuilder("[changeCoreList] shouldShowGridList = ");
        sb6.append(!com.tencent.mm.sdk.platformtools.x8.L0(arrayList3) && arrayList3.contains(21));
        sb6.append(", shouldShowFinderFrameLayout = ");
        sb6.append(!com.tencent.mm.sdk.platformtools.x8.L0(arrayList3) && arrayList3.contains(20));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", sb6.toString(), null);
        if (!com.tencent.mm.sdk.platformtools.x8.L0(arrayList3) && arrayList3.contains(21)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[refreshGridResult]", null);
            r9Var.D3().setVisibility(8);
            View viewF32 = r9Var.F3();
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewF32, arrayList4.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshGridResult", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF32.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewF32, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshGridResult", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            r9Var.E3().setVisibility(8);
            com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var2 = r9Var.f95721i;
            if (i0Var2 == null) {
                kotlin.jvm.internal.o.o("mFavGallery");
                throw null;
            }
            i0Var2.g(0);
            Object value2 = ((oh5.n) r9Var.f95720h).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            View view2 = (View) value2;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view2, arrayList5.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshGridResult", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshGridResult", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            w2 w2Var = r9Var.f95723n;
            if (w2Var == null) {
                kotlin.jvm.internal.o.o("mFavFinderManager");
                throw null;
            }
            w2Var.f95831d.setVisibility(8);
            w2Var.f95837m = false;
            com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var3 = r9Var.f95721i;
            if (i0Var3 == null) {
                kotlin.jvm.internal.o.o("mFavGallery");
                throw null;
            }
            if (i0Var3.f95374a != null) {
                i0Var3.f95389p = System.currentTimeMillis();
                com.tencent.mm.plugin.fav.ui.gallery.g1 g1Var = i0Var3.f95374a;
                int i17 = i0Var3.f95383j;
                com.tencent.mm.plugin.fav.ui.gallery.r1 r1Var = (com.tencent.mm.plugin.fav.ui.gallery.r1) g1Var;
                r1Var.f95443d.f95360h = true;
                ((com.tencent.mm.plugin.fav.ui.gallery.i0) r1Var.f95440a).f(true, null);
                ((rd5.t0) rd5.t0.f344539d).p(new com.tencent.mm.plugin.fav.ui.gallery.o1(r1Var, true, keys, tags, arrayList3, i17));
                return;
            }
            return;
        }
        if (!(!com.tencent.mm.sdk.platformtools.x8.L0(arrayList3) && arrayList3.contains(20))) {
            if (!(!com.tencent.mm.sdk.platformtools.x8.L0(arrayList3) && arrayList3.contains(7) && tags.isEmpty() && keys.isEmpty())) {
                r9Var.G3();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[removeTingSkipItem] has ting header = " + r9Var.A, null);
                if (r9Var.A) {
                    r9Var.E3().removeHeaderView(r9Var.B);
                    r9Var.A = false;
                    return;
                }
                return;
            }
            r9Var.G3();
            if (!vz1.o1.D()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[addTingSkipItem] use musicList false, return", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavSearchManager", "[addTingSkipItem] has ting header = " + r9Var.A, null);
            if (r9Var.A) {
                return;
            }
            if (r9Var.B == null) {
                View viewInflate = LayoutInflater.from(r9Var.getContext()).inflate(R.layout.ac2, (ViewGroup) null);
                r9Var.B = viewInflate;
                kotlin.jvm.internal.o.d(viewInflate);
                viewInflate.setOnClickListener(new q8(r9Var));
            }
            r9Var.E3().addHeaderView(r9Var.B);
            r9Var.A = true;
            return;
        }
        r9Var.D3().setVisibility(8);
        View viewF33 = r9Var.F3();
        ArrayList arrayList6 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList6.add(8);
        Collections.reverse(arrayList6);
        ie0.a.d(viewF33, arrayList6.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshFinderFrameLayout", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewF33.setVisibility(((Integer) arrayList6.get(0)).intValue());
        ie0.a.f(viewF33, "com/tencent/mm/plugin/fav/ui/FavTopSearchUIC", "refreshFinderFrameLayout", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        r9Var.E3().setVisibility(8);
        com.tencent.mm.plugin.fav.ui.gallery.i0 i0Var4 = r9Var.f95721i;
        if (i0Var4 == null) {
            kotlin.jvm.internal.o.o("mFavGallery");
            throw null;
        }
        i0Var4.g(8);
        w2 w2Var2 = r9Var.f95723n;
        if (w2Var2 == null) {
            kotlin.jvm.internal.o.o("mFavFinderManager");
            throw null;
        }
        FrameLayout frameLayout = w2Var2.f95831d;
        frameLayout.setVisibility(0);
        int iD3 = w2Var2.a().D3();
        w2Var2.a();
        b3 b3VarA = b3.f94946c.a();
        b3VarA.getClass();
        ArrayList arrayList7 = b3VarA.f94949b;
        arrayList7.clear();
        com.tencent.mm.sdk.platformtools.r4 r4Var = vz1.o1.f387406a;
        ArrayList arrayList8 = new ArrayList(1);
        arrayList8.add(20);
        List listV3 = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).cb().V3(keys, tags, arrayList8);
        if (listV3 == null) {
            listV3 = new ArrayList();
        }
        arrayList7.addAll(listV3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderStorage", "[loadFavIdList] favIdList size = " + arrayList7.size(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavFinderManager", "[initContentView] data size = " + iD3, null);
        FragmentManager supportFragmentManager = w2Var2.f95832e.getSupportFragmentManager();
        kotlin.jvm.internal.o.f(supportFragmentManager, "getSupportFragmentManager(...)");
        androidx.fragment.app.i2 i2VarBeginTransaction = supportFragmentManager.beginTransaction();
        kotlin.jvm.internal.o.f(i2VarBeginTransaction, "beginTransaction(...)");
        int id6 = frameLayout.getId();
        FinderGlobalFavFeedFragment finderGlobalFavFeedFragment = (FinderGlobalFavFeedFragment) w2Var2.f95833f;
        finderGlobalFavFeedFragment.getClass();
        i2VarBeginTransaction.k(id6, finderGlobalFavFeedFragment, null);
        finderGlobalFavFeedFragment.f121455w = w2Var2;
        i2VarBeginTransaction.d();
        if (!(iD3 == 0)) {
            com.tencent.mm.plugin.finder.ui.fav.u uVar = finderGlobalFavFeedFragment.f121454v;
            if (uVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            com.tencent.mm.plugin.finder.ui.fav.a aVar = uVar.f121523c;
            aVar.s();
            aVar.n();
            androidx.recyclerview.widget.c2 adapter = uVar.d().getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
            WxRecyclerView wxRecyclerViewD = uVar.d();
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(wxRecyclerViewD, arrayList9.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "refreshAllData", "()V", "Undefined", "scrollToPosition", "(I)V");
            wxRecyclerViewD.Z0(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(wxRecyclerViewD, "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback", "refreshAllData", "()V", "Undefined", "scrollToPosition", "(I)V");
            FinderGlobalFavLoaderMoreFooter finderGlobalFavLoaderMoreFooter = uVar.f121534n;
            if (finderGlobalFavLoaderMoreFooter != null) {
                finderGlobalFavLoaderMoreFooter.k();
            }
        }
        w2Var2.f95837m = true;
    }

    public static final Animation b(q7 q7Var) {
        q7Var.getClass();
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.startNow();
        translateAnimation.setAnimationListener(new u6(q7Var));
        return translateAnimation;
    }

    public final void c() {
        FavTopTagPanel favTopTagPanel = this.f95680g;
        favTopTagPanel.f();
        d();
        if (favTopTagPanel.M.size() == 0 && com.tencent.mm.sdk.platformtools.x8.K0(favTopTagPanel.getEditText())) {
            View view = this.f95681h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter", "showSearchMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavTopFilter", "showSearchMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f95675b;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter", "showSearchMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavTopFilter", "showSearchMask", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final void d() {
        StringBuilder sb6 = new StringBuilder("[hideSoftInput], context.currentFocus = ");
        MMActivity mMActivity = this.f95674a;
        sb6.append(mMActivity);
        sb6.append(".currentFocus");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", sb6.toString(), null);
        if (mMActivity.getCurrentFocus() != null) {
            View currentFocus = mMActivity.getCurrentFocus();
            kotlin.jvm.internal.o.d(currentFocus);
            this.f95687n.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
        }
    }

    public final void e() throws Resources.NotFoundException {
        ArrayList arrayList;
        View view = this.f95678e;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavTopFilter", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f95677d;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/fav/ui/FavTopFilter", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        h7 h7Var = new h7(this);
        FavTopTagPanel favTopTagPanel = this.f95680g;
        favTopTagPanel.getClass();
        favTopTagPanel.U = h7Var;
        this.f95681h.setOnClickListener(new i7(this));
        favTopTagPanel.Q = new k7(this);
        favTopTagPanel.R = new m7(this);
        favTopTagPanel.S = new n7(this);
        favTopTagPanel.T = new o7(this);
        View view3 = this.f95684k;
        WxRecyclerView wxRecyclerView = (WxRecyclerView) view3.findViewById(R.id.dvt);
        View viewFindViewById = view3.findViewById(R.id.duj);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f95686m = (MaxHeightFrameLayout) viewFindViewById;
        ArrayList arrayList4 = this.f95689p;
        if (vz1.o1.E()) {
            List listC = a02.b.f63a.c();
            arrayList = new ArrayList();
            ArrayList arrayList5 = (ArrayList) listC;
            Iterator it = arrayList5.iterator();
            while (it.hasNext()) {
                a02.a aVar = (a02.a) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(aVar.field_name)) {
                    arrayList.add(aVar);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[getTagList] tagInfos size = " + arrayList5.size() + ", result size = " + arrayList.size(), null);
            ql3.f.INSTANCE.c(29434, 1, 1);
        } else {
            List<gm0> listA = new o6().a();
            arrayList = new ArrayList();
            for (gm0 gm0Var : listA) {
                a02.a aVar2 = new a02.a();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(gm0Var.f400044d)) {
                    aVar2.field_id = -1;
                    aVar2.field_name = gm0Var.f400044d;
                    arrayList.add(aVar2);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[getTagList] oldTagInfos size = " + arrayList.size(), null);
            ql3.f.INSTANCE.c(29434, 1, 0);
        }
        p8 p8Var = new p8(arrayList4, arrayList);
        this.f95688o = p8Var;
        final MMActivity owner = this.f95674a;
        kotlin.jvm.internal.o.g(owner, "context");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(owner) { // from class: com.tencent.mm.plugin.fav.ui.FavTopMenuAdapter$getLayoutManager$layoutManager$1
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public void onLayoutChildren(androidx.recyclerview.widget.w2 w2Var, androidx.recyclerview.widget.e3 e3Var) {
                try {
                    super.onLayoutChildren(w2Var, e3Var);
                } catch (Exception unused) {
                }
            }
        };
        gridLayoutManager.B = new c8(p8Var);
        p8 p8Var2 = this.f95688o;
        b8 b8Var = p8Var2 != null ? new b8(p8Var2) : null;
        wxRecyclerView.setAdapter(p8Var2);
        wxRecyclerView.setLayoutManager(gridLayoutManager);
        kotlin.jvm.internal.o.d(b8Var);
        wxRecyclerView.N(b8Var);
        int i16 = owner.getResources().getDisplayMetrics().heightPixels;
        int height = this.f95678e.getHeight();
        LinearLayout linearLayout = this.f95679f;
        int height2 = height - linearLayout.getHeight();
        int iC = eo.a.c(owner);
        int i17 = (int) (((i16 - iC) * 0.75d) - height2);
        MaxHeightFrameLayout maxHeightFrameLayout = this.f95686m;
        if (maxHeightFrameLayout == null) {
            kotlin.jvm.internal.o.o("mFlRvContains");
            throw null;
        }
        maxHeightFrameLayout.setMaxHeight(i17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "maxViewHeight = " + i17 + ", screen height = " + i16 + ", topFilterHeight = " + height2 + ", actionBarHeight = " + iC, null);
        p8 p8Var3 = this.f95688o;
        if (p8Var3 != null) {
            p8Var3.f95656g = new z6(this);
        }
        if (p8Var3 != null) {
            p8Var3.f95657h = new a7(this);
        }
        if (p8Var3 != null) {
            p8Var3.f95658i = new f7(this);
        }
        linearLayout.removeAllViews();
        if (w9.f95850a.b()) {
            f(w9.f95854e);
        } else {
            linearLayout.post(new y6(this));
        }
        int iF = is4.a.f(owner, R.dimen.cz);
        View view4 = this.f95676c;
        Object parent = view4.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        View view5 = (View) parent;
        view5.post(new t6(view4, iF, view5));
        view4.setOnClickListener(new w6(this));
        this.f95685l.setOnClickListener(new x6(this));
        this.f95690q = true;
        p7 p7Var = new p7(this);
        this.f95691r = p7Var;
        a02.b bVar = a02.b.f63a;
        kotlin.jvm.internal.o.g(owner, "owner");
        gl.m3.f250890q.observe(owner, p7Var);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<FavTagAddNotifyEvent> iListener = new IListener<FavTagAddNotifyEvent>(b0Var) { // from class: com.tencent.mm.plugin.fav.ui.FavTopFilter$initListener$2
            {
                this.__eventId = 1790401535;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FavTagAddNotifyEvent event = (FavTagAddNotifyEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                List list = event.f51588g.f214632a;
                if (list == null) {
                    return true;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[favTagAddListener] tags = " + list, null);
                ArrayList arrayList6 = new ArrayList();
                Iterator it5 = ((ArrayList) list).iterator();
                while (it5.hasNext()) {
                    Object next = it5.next();
                    a02.a aVar3 = new a02.a();
                    aVar3.field_id = -1;
                    aVar3.field_name = (String) next;
                    arrayList6.add(aVar3);
                }
                p8 p8Var4 = this.f94880d.f95688o;
                if (p8Var4 == null) {
                    return true;
                }
                s65.a1.f(new x7(arrayList6, p8Var4));
                return true;
            }
        };
        this.f95692s = iListener;
        iListener.alive();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[favTagStorageListener] init & register", null);
    }

    public final void f(int i16) throws Resources.NotFoundException {
        ArrayList arrayList;
        View view;
        int i17 = 0;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        LinearLayout linearLayout = this.f95679f;
        linearLayout.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        StringBuilder sb6 = new StringBuilder("menu line width = ");
        View view2 = this.f95677d;
        sb6.append(view2.getMeasuredWidth());
        sb6.append(", down menu width = ");
        View view3 = this.f95676c;
        sb6.append(view3.getMeasuredWidth());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", sb6.toString(), null);
        float measuredWidth = view2.getMeasuredWidth() - view3.getMeasuredWidth();
        MMActivity mMActivity = this.f95674a;
        float fB = s65.x.b(mMActivity, measuredWidth) - 28;
        ArrayList arrayList2 = this.f95689p;
        int size = arrayList2.size();
        int i18 = 0;
        int i19 = 0;
        while (i18 < size) {
            Object obj = arrayList2.get(i18);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            String str = (String) obj;
            TextView textView = new TextView(mMActivity);
            textView.setText(str);
            textView.setTextColor(is4.a.d(mMActivity, R.color.fp));
            textView.setTextSize(i17, is4.a.f(mMActivity, R.dimen.h2));
            textView.setSingleLine(true);
            textView.measure(View.MeasureSpec.makeMeasureSpec(i17, i17), View.MeasureSpec.makeMeasureSpec(i17, i17));
            float fB2 = s65.x.b(mMActivity, Integer.valueOf(textView.getMeasuredWidth()).intValue());
            int iF = is4.a.f(mMActivity, R.dimen.bl);
            textView.setPadding(iF, iF, iF, iF);
            int i26 = i19 + 8;
            if (i18 != 0) {
                view = new View(mMActivity);
                arrayList = arrayList2;
                view.setLayoutParams(new LinearLayout.LayoutParams(is4.a.f(mMActivity, R.dimen.cz), 1));
                i26 += 24;
            } else {
                arrayList = arrayList2;
                view = null;
            }
            textView.setBackground(is4.a.i(mMActivity, R.drawable.u9));
            i19 = i26 + ((int) fB2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[handleFlowView] index = " + i18 + ", currWidth = " + i19 + ", totalWidth = " + fB + ", endIndex = " + i16, null);
            if (i16 != -1 && i16 + 1 == i18) {
                return;
            }
            if (i16 == -1 && i19 >= fB) {
                return;
            }
            if (view != null) {
                linearLayout.addView(view);
            }
            linearLayout.addView(textView);
            w9 w9Var = w9.f95850a;
            w9.f95854e = i18;
            textView.setOnClickListener(new g7(str, this));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[handleFlowView] flow layout add fav type = ".concat(str), null);
            i18++;
            arrayList2 = arrayList;
            i17 = 0;
        }
    }

    public final void g(List list, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(list, "list");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[setFavTypeList] = " + list + ", notify = " + z16, null);
        ArrayList arrayList = this.f95689p;
        arrayList.clear();
        arrayList.add(is4.a.r(this.f95674a, R.string.cdd));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(list);
        arrayList.addAll(linkedHashSet);
        if (z16) {
            p8 p8Var = this.f95688o;
            if (p8Var != null) {
                p8Var.notifyDataSetChanged();
            }
            this.f95679f.removeAllViews();
            f(-1);
        }
    }

    public final void h(int i16) {
        View view = this.f95678e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter", "setFilterVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavTopFilter", "setFilterVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void i(int i16) {
        View view = this.f95677d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavTopFilter", "setMenuLineVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/FavTopFilter", "setMenuLineVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
