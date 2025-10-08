package com.tencent.mm.plugin.finder.search;

import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.util.ArrayMap;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.autogen.events.FinderFeedDislikeEvent;
import com.tencent.mm.plugin.finder.convert.ag;
import com.tencent.mm.plugin.finder.convert.ee;
import com.tencent.mm.plugin.finder.convert.mt;
import com.tencent.mm.plugin.finder.convert.xe;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.feed.j8;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.search.data.SearchHotWordListParcelable;
import com.tencent.mm.plugin.finder.search.data.SearchHotWordParcelable;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.o30;
import com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI;
import com.tencent.mm.plugin.finder.ui.i6;
import com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.view.pb;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderBulletUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderFeedMegaVideoBtnAnimUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.bu;
import com.tencent.mm.plugin.finder.viewmodel.component.cz;
import com.tencent.mm.plugin.finder.viewmodel.component.di;
import com.tencent.mm.plugin.finder.viewmodel.component.hs;
import com.tencent.mm.plugin.finder.viewmodel.component.j70;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.mw;
import com.tencent.mm.plugin.finder.viewmodel.component.ni;
import com.tencent.mm.plugin.finder.viewmodel.component.y7;
import com.tencent.mm.plugin.finder.viewmodel.component.z7;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.search.FTSSearchView;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.i7;
import pp2.k9;
import pp2.qa;
import wq4.al2;
import wq4.dm2;
import wq4.ox0;
import wq4.sw0;
import wq4.ud2;
import wq4.vl2;
import xm2.j7;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\r\u000eB\u0007\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016\u00a8\u0006\u000f"}, d2 = {"Lcom/tencent/mm/plugin/finder/search/FinderFeedSearchUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderFeedDetailUI;", "Lq35/v;", "Lq35/m;", "Lcom/tencent/mm/plugin/finder/feed/j8;", "Landroid/view/View;", "view", "Loh5/f0;", "onClickBackBtn", "onClickCancelBtn", "onClickClearTextBtn", "<init>", "()V", "com/tencent/mm/plugin/finder/search/u0", "com/tencent/mm/plugin/finder/search/v0", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderFeedSearchUI extends MMFinderFeedDetailUI implements q35.v, q35.m, j8 {
    public static final /* synthetic */ int J1 = 0;
    public int A;
    public final com.tencent.mm.sdk.platformtools.q3 A1;
    public Runnable B1;
    public TextView C1;
    public final long D1;
    public boolean E1;
    public boolean F;
    public final HashMap F1;
    public boolean G;
    public final HashMap G1;
    public int H;
    public String H1;
    public boolean I;
    public final HashSet I1;

    /* renamed from: J, reason: collision with root package name */
    public boolean f118095J;
    public RefreshLoadMoreLayout K;
    public RecyclerView L;
    public TextView M;
    public View N;
    public final j7 P;
    public FinderLikeDrawer R;
    public j4 S;
    public t4 T;
    public SearchHotWordListParcelable U;
    public com.tencent.mm.protobuf.g V;
    public com.tencent.mm.protobuf.g W;
    public int X;
    public qo4.w1 Y;
    public View Z;

    /* renamed from: l1, reason: collision with root package name */
    public sw0 f118096l1;

    /* renamed from: p0, reason: collision with root package name */
    public TextView f118097p0;

    /* renamed from: p1, reason: collision with root package name */
    public p2 f118098p1;

    /* renamed from: q, reason: collision with root package name */
    public FTSSearchView f118099q;

    /* renamed from: s1, reason: collision with root package name */
    public IListener f118104s1;

    /* renamed from: t, reason: collision with root package name */
    public int f118105t;

    /* renamed from: u, reason: collision with root package name */
    public int f118107u;

    /* renamed from: u1, reason: collision with root package name */
    public zo.p0 f118108u1;

    /* renamed from: v, reason: collision with root package name */
    public int f118109v;

    /* renamed from: v1, reason: collision with root package name */
    public zo.p0 f118110v1;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f118111w;

    /* renamed from: w1, reason: collision with root package name */
    public boolean f118112w1;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f118113x;

    /* renamed from: x0, reason: collision with root package name */
    public View f118114x0;

    /* renamed from: x1, reason: collision with root package name */
    public final FinderFeedSearchUI$feedDislikeListener$1 f118115x1;

    /* renamed from: y, reason: collision with root package name */
    public zo.v f118116y;

    /* renamed from: y0, reason: collision with root package name */
    public View f118117y0;

    /* renamed from: y1, reason: collision with root package name */
    public final FinderFeedSearchUI$feedExposeInfoChangeListener$1 f118118y1;

    /* renamed from: z, reason: collision with root package name */
    public final DataBuffer f118119z;

    /* renamed from: z1, reason: collision with root package name */
    public final a2 f118120z1;

    /* renamed from: r, reason: collision with root package name */
    public boolean f118101r = true;

    /* renamed from: s, reason: collision with root package name */
    public String f118103s = "";
    public String B = "";
    public final HashMap C = new HashMap();
    public final androidx.recyclerview.widget.v2 D = new androidx.recyclerview.widget.v2();
    public int E = 1;
    public final ArrayMap Q = new ArrayMap();

    /* renamed from: q1, reason: collision with root package name */
    public final oh5.g f118100q1 = oh5.h.a(new w0(this));

    /* renamed from: r1, reason: collision with root package name */
    public final oh5.g f118102r1 = oh5.h.a(new x0(this));

    /* renamed from: t1, reason: collision with root package name */
    public Runnable f118106t1 = new d2(this);

    /* JADX WARN: Type inference failed for: r0v8, types: [com.tencent.mm.plugin.finder.search.FinderFeedSearchUI$feedExposeInfoChangeListener$1] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.tencent.mm.plugin.finder.search.FinderFeedSearchUI$feedDislikeListener$1] */
    public FinderFeedSearchUI() {
        int i16 = 1;
        this.f118119z = new DataBuffer(null, i16, 0 == true ? 1 : 0);
        this.P = new j7(0, i16, 0 == true ? 1 : 0);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f118115x1 = new IListener<FinderFeedDislikeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.search.FinderFeedSearchUI$feedDislikeListener$1
            {
                this.__eventId = -633386071;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                int i17;
                Object next;
                FinderFeedDislikeEvent event = (FinderFeedDislikeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                FinderFeedSearchUI finderFeedSearchUI = this.f118121d;
                Iterator<T> it = finderFeedSearchUI.f118119z.iterator();
                while (true) {
                    i17 = 0;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    sf2.j5 j5Var = (sf2.j5) next;
                    if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getId() == event.f51622g.f212922a) {
                        break;
                    }
                }
                sf2.j5 j5Var2 = (sf2.j5) next;
                if (j5Var2 == null) {
                    return false;
                }
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var2;
                Iterator<T> it5 = finderFeedSearchUI.f118119z.iterator();
                kotlin.jvm.internal.o.f(it5, "iterator(...)");
                while (it5.hasNext()) {
                    Object next2 = it5.next();
                    kotlin.jvm.internal.o.f(next2, "next(...)");
                    sf2.j5 j5Var3 = (sf2.j5) next2;
                    if (j5Var3 instanceof BaseFinderFeed) {
                        b32.s1 contact = ((BaseFinderFeed) j5Var3).getContact();
                        String str = contact != null ? contact.field_username : null;
                        b32.s1 contact2 = baseFinderFeed.getContact();
                        if (kotlin.jvm.internal.o.b(str, contact2 != null ? contact2.field_username : null)) {
                            it5.remove();
                            RecyclerView recyclerView = finderFeedSearchUI.L;
                            if (recyclerView == null) {
                                kotlin.jvm.internal.o.o("recyclerView");
                                throw null;
                            }
                            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                            if (adapter != null) {
                                adapter.notifyItemRemoved(i17);
                            }
                        } else {
                            continue;
                        }
                    }
                    i17++;
                }
                return true;
            }
        };
        this.f118118y1 = new FinderExposeChangedEventListener() { // from class: com.tencent.mm.plugin.finder.search.FinderFeedSearchUI$feedExposeInfoChangeListener$1

            /* renamed from: d, reason: collision with root package name */
            public final String f118122d = "Finder.FinderFeedSearchUI";

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            public FinderItem d(long j16) {
                FinderFeedSearchUI finderFeedSearchUI = this.f118123e;
                RecyclerView recyclerView = finderFeedSearchUI.L;
                if (recyclerView == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                androidx.recyclerview.widget.h3 h3VarV = c75.n0.V((c75.n0) adapter, j16, false, 2, null);
                if (h3VarV != null) {
                    sf2.j5 j5Var = (sf2.j5) finderFeedSearchUI.f118119z.get(h3VarV.getAdapterPosition());
                    if (j5Var instanceof BaseFinderFeed) {
                        return ((BaseFinderFeed) j5Var).getFeedObject();
                    }
                }
                return null;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            /* renamed from: e, reason: from getter */
            public String getF118122d() {
                return this.f118122d;
            }

            @Override // com.tencent.mm.plugin.finder.view.FinderExposeChangedEventListener
            public void f(long j16, ud2 ud2Var) {
                RecyclerView recyclerView = this.f118123e.L;
                if (recyclerView == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.view.recyclerview.RecyclerViewAdapterEx<@[FlexibleNullability] androidx.recyclerview.widget.RecyclerView.ViewHolder?>");
                androidx.recyclerview.widget.h3 h3VarV = c75.n0.V((c75.n0) adapter, j16, false, 2, null);
                if (h3VarV != null) {
                    int adapterPosition = h3VarV.getAdapterPosition();
                    androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
                    if (adapter2 != null) {
                        adapter2.notifyItemChanged(adapterPosition, new oh5.l(1, ud2Var));
                    }
                }
            }
        };
        this.f118120z1 = new a2(this);
        this.A1 = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.D1 = 3000L;
        this.F1 = new HashMap();
        this.G1 = new HashMap();
        this.H1 = "";
        HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(R.id.mfh));
        this.I1 = hashSet;
    }

    public static final boolean T6(FinderFeedSearchUI finderFeedSearchUI, BaseFinderFeed baseFinderFeed) {
        finderFeedSearchUI.getClass();
        b32.s1 contact = baseFinderFeed.getContact();
        String str = contact != null ? contact.field_username : null;
        AppCompatActivity context = finderFeedSearchUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return wk5.i0.o(str, np2.c.e(context), false, 2, null);
    }

    public static /* synthetic */ void l7(FinderFeedSearchUI finderFeedSearchUI, String str, com.tencent.mm.protobuf.g gVar, boolean z16, boolean z17, int i16, Object obj) throws Throwable {
        if ((i16 & 2) != 0) {
            gVar = null;
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            z17 = false;
        }
        finderFeedSearchUI.k7(str, gVar, z16, z17);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: F1, reason: from getter */
    public j7 getP() {
        return this.P;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.s4 F2(com.tencent.mm.ui.widget.dialog.i1 bottomSheet, BaseFinderFeed feed, int i16, c75.s0 holder) {
        kotlin.jvm.internal.o.g(bottomSheet, "bottomSheet");
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new d1(this, feed, bottomSheet, holder);
    }

    @Override // q35.m
    public boolean G0() throws Throwable {
        String string;
        hideVKB();
        FTSSearchView fTSSearchView = this.f118099q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        String totalQuery = fTSSearchView.getFtsEditText().getTotalQuery();
        if (totalQuery == null || (string = wk5.n0.q0(totalQuery).toString()) == null) {
            string = "";
        }
        String str = string;
        if (x8.K0(str)) {
            return true;
        }
        this.E = 1;
        this.V = null;
        this.H = 0;
        i7();
        l7(this, str, null, false, false, 14, null);
        j4 j4Var = this.S;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.c(str);
        t4 t4Var = this.T;
        if (t4Var == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        t4Var.b();
        ql3.f.INSTANCE.idkeyStat(1265L, 6L, 1L, false);
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 N3(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new a1(this, feed, sheet);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        int intExtra = getIntent().getIntExtra("key_search_comment_scene", 0);
        if (intExtra == 0) {
            return 6;
        }
        return intExtra;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // q35.m
    public void R1(boolean z16) {
        if (z16) {
            String str = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).ya() + ",1";
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSearchReportLogic", "report19184 " + str, null);
            ql3.f.INSTANCE.kvStat(19184, str);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void S0(BaseFinderFeed feed, boolean z16, int i16, al2 al2Var) throws JSONException {
        int i17;
        kotlin.jvm.internal.o.g(feed, "feed");
        if (al2Var == null) {
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            al2Var = ((jz) d05.z.f207384a.a(context).a(jz.class)).J3();
        }
        al2 al2Var2 = al2Var;
        sf2.x1 x1Var = sf2.x1.f355650a;
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        x1Var.a(context2, al2Var2, feed, z16 ? 1 : 2, (16 & 16) != 0 ? false : false, (16 & 32) != 0 ? 0 : i16);
        b32.g gVar = b32.h.f11556a;
        b32.s1 contact = feed.getContact();
        String strO0 = contact != null ? contact.O0() : "";
        if (z16) {
            ht4.e0 e0Var = b32.s1.E2;
            i17 = b32.s1.G2;
        } else {
            ht4.e0 e0Var2 = b32.s1.E2;
            i17 = 0;
        }
        gVar.i(strO0, i17);
    }

    public final void U6(long j16, int i16, int i17) {
        int i18;
        String str;
        v0 v0Var;
        String str2;
        v0 v0Var2;
        String str3;
        if (j16 == 0 || j16 == -1) {
            return;
        }
        String strT = ah0.v.t(j16);
        HashMap map = this.C;
        if (map.containsKey(strT)) {
            return;
        }
        e0 e0Var = new e0();
        e0Var.f118228b = strT;
        e0Var.f118227a = i16;
        e0Var.f118229c = i17;
        e0Var.f118230d = System.currentTimeMillis();
        map.put(strT, e0Var);
        int size = map.size() % 30;
        ArrayMap arrayMap = this.Q;
        if (size == 0) {
            String str4 = (j16 == 0 || j16 == -1 || (v0Var2 = (v0) arrayMap.get(Long.valueOf(j16))) == null || (str3 = v0Var2.f118504c) == null) ? "" : str3;
            if (!x8.K0(str4) && (!map.isEmpty())) {
                fk2.k3.f230412a.a(str4, (j16 == 0 || j16 == -1 || (v0Var = (v0) arrayMap.get(Long.valueOf(j16))) == null || (str2 = v0Var.f118503b) == null) ? "" : str2, 0, map, 3);
            }
        }
        int i19 = this.H;
        if (i19 == 6 || i19 == 5) {
            this.E = 3;
            i18 = i19 != 6 ? 5 : 1;
        } else {
            i18 = 3;
        }
        v0 v0Var3 = (v0) arrayMap.get(Long.valueOf(j16));
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        String str5 = v0Var3 != null ? v0Var3.f118504c : null;
        String str6 = v0Var3 != null ? v0Var3.f118503b : null;
        String strT2 = ah0.v.t(j16);
        String str7 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
        int i26 = this.E;
        jz jzVar = (jz) d05.z.f207384a.a(this).a(jz.class);
        fk2.f3.mc(f3Var, str5, str6, 2, 2, strT2, i16, i18, 1, str7, 1, i26, jzVar != null ? jzVar.J3() : null, (v0Var3 == null || (str = v0Var3.f118505d) == null) ? "" : str, 0, 8192, null);
    }

    public final void V6(FinderObject finderObject) {
        FinderItem finderItemA = FinderItem.Companion.a(finderObject, 16);
        k4 k4Var = k4.f118307a;
        k4.f118310d.put(Long.valueOf(finderItemA.getId()), finderItemA);
        BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(finderItemA);
        t42.n2.f361110b.a().a(ph5.b0.c(finderItemA));
        this.f118119z.add(baseFinderFeedP);
    }

    public final void W6(sf2.o1 o1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "addScrollTips wording:" + o1Var.f355498d, null);
        DataBuffer dataBuffer = this.f118119z;
        if (ph5.n0.g0(dataBuffer) instanceof sf2.o1) {
            e7(o1Var.f355498d);
            return;
        }
        int size = dataBuffer.size();
        this.F1.put(Integer.valueOf(size), o1Var.f355498d);
        dataBuffer.add(o1Var);
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    public final boolean X6(vl2 vl2Var, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "getHotSearchList", null);
        if (this.H != 5) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "getHotSearchList return for hotSearchType:" + this.H + '!', null);
            return false;
        }
        if (this.G) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "getHotSearchList return for banGetHotSearchList!", null);
            return false;
        }
        if (this.I) {
            zo.v vVar = this.f118116y;
            if (vVar != null) {
                vVar.f446447o = z16;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "getHotSearchList return for isLoadingSearchList:" + this.I + '!', null);
            return true;
        }
        this.I = true;
        com.tencent.mm.protobuf.g gVar = this.f118113x;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        zo.v vVar2 = new zo.v(14, gVar, jzVar != null ? jzVar.J3() : null, this.W, this.V, 0, 32, null);
        this.f118116y = vVar2;
        vVar2.f446447o = z16;
        ah0.v.S(vVar2.j(), new c1(this));
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 Y(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new b1(this, feed);
    }

    public final boolean Y6() {
        int i16 = this.H;
        return (i16 == 5 || i16 == 6) ? false : true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: Z1, reason: from getter */
    public androidx.recyclerview.widget.v2 getD() {
        return this.D;
    }

    public final void Z6(int i16, int i17, zo.p0 p0Var, dm2 dm2Var) {
        vl2 vl2Var;
        String str;
        String str2;
        String str3;
        vl2 vl2Var2;
        vl2 vl2Var3;
        String str4;
        String str5;
        DataBuffer dataBuffer = this.f118119z;
        int size = dataBuffer.size();
        int size2 = dataBuffer.size();
        boolean z16 = p0Var != null && p0Var.f446442x;
        if (kotlin.jvm.internal.o.b(this.f118110v1, p0Var)) {
            this.f118112w1 = false;
        } else if (kotlin.jvm.internal.o.b(this.f118108u1, p0Var)) {
            if (p0Var != null && p0Var.f446442x) {
                this.f118112w1 = false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "onSceneEnd: MMFunc_FinderSearch scene:" + p0Var + "  preloadNetSceneFinderSearch:" + this.f118110v1 + " netSceneFinderSearch:" + this.f118108u1 + ' ', null);
        if (i16 == 0 && i17 == 0 && dm2Var != null) {
            ql3.f.INSTANCE.idkeyStat(1265L, 7L, 1L, false);
            LinkedList<FinderObject> list = dm2Var.getList(4);
            kotlin.jvm.internal.o.f(list, "getObjectList(...)");
            ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                kotlin.jvm.internal.o.d(finderObject);
                V6(finderObject);
                long id6 = finderObject.getId();
                String str6 = (p0Var == null || (str5 = p0Var.f446433o) == null) ? "" : str5;
                String str7 = (p0Var == null || (str4 = p0Var.f446435q) == null) ? "" : str4;
                vl2 vl2Var4 = (vl2) dm2Var.getCustom(13);
                this.Q.put(Long.valueOf(id6), new v0(id6, str6, str7, ah0.v.t(vl2Var4 != null ? vl2Var4.getLong(7) : 0L)));
                arrayList.add(oh5.f0.f319900a);
            }
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "onSceneEnd: MMFunc_FinderSearch scene:" + p0Var + " size:" + dm2Var.getList(4).size(), null);
            if (dm2Var.getList(4).size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "response objectList empty", null);
            } else {
                if (!Y6()) {
                    vl2 vl2Var5 = (vl2) dm2Var.getCustom(13);
                    if (x8.K0(vl2Var5 != null ? vl2Var5.getString(0) : null) && (vl2Var = (vl2) dm2Var.getCustom(13)) != null) {
                        if (p0Var == null || (str = p0Var.f446433o) == null) {
                            str = "";
                        }
                        vl2Var.set(0, str);
                    }
                }
                c7((vl2) dm2Var.getCustom(13));
                LinkedList<FinderObject> list2 = dm2Var.getList(4);
                kotlin.jvm.internal.o.f(list2, "getObjectList(...)");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
                for (FinderObject finderObject2 : list2) {
                    o30 o30Var = FinderItem.Companion;
                    kotlin.jvm.internal.o.d(finderObject2);
                    arrayList2.add(o30Var.a(finderObject2, 16));
                }
                androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(pp2.f5.class).a(y42.i0.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                y42.i0.Q3((y42.i0) c1VarA, arrayList2, 6, null, 0, null, 28, null);
            }
            if (dm2Var.getInteger(3) == 0 && p0Var != null && (vl2Var3 = p0Var.f446441w) != null) {
                kotlin.jvm.internal.o.f(dm2Var.getList(4), "getObjectList(...)");
                if (!r9.isEmpty()) {
                    FinderItem finderItem = new FinderItem();
                    String string = vl2Var3.getString(0);
                    if (string == null) {
                        string = getResources().getString(R.string.f2w);
                        kotlin.jvm.internal.o.f(string, "getString(...)");
                    }
                    W6(new sf2.o1(finderItem, string));
                } else {
                    String string2 = vl2Var3.getString(0);
                    if (string2 == null) {
                        string2 = "";
                    }
                    e7(string2);
                }
            }
            this.f118105t = dm2Var.getInteger(2);
            this.f118107u = dm2Var.getInteger(3);
            this.f118111w = dm2Var.getByteString(5);
            int size3 = dataBuffer.size();
            StringBuilder sb6 = new StringBuilder("onSceneEnd ");
            sb6.append(z16);
            sb6.append(' ');
            sb6.append(dm2Var.getInteger(2));
            sb6.append(' ');
            sb6.append(dm2Var.getInteger(3));
            sb6.append(' ');
            sb6.append(dataBuffer.size());
            sb6.append(' ');
            sb6.append((p0Var == null || (vl2Var2 = p0Var.f446441w) == null) ? null : vl2Var2.getString(0));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", sb6.toString(), null);
            if (p0Var == null || (str2 = p0Var.f446433o) == null) {
                str2 = this.f118103s;
            }
            String str8 = str2;
            if (p0Var == null || (str3 = p0Var.f446435q) == null) {
                str3 = this.B;
            }
            String str9 = str3;
            int i18 = p0Var != null ? p0Var.f446440v : 1;
            int i19 = dm2Var.getList(4).isEmpty() ? 1 : 2;
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            String str10 = ((fk2.f3) bv4.n0.c(fk2.f3.class)).f230313d;
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            f3Var.ic(1, str10, str9, str8, 3, i18, 2, 0, i19, jzVar != null ? jzVar.J3() : null);
            size2 = size3;
        } else {
            ql3.f.INSTANCE.idkeyStat(1265L, 8L, 1L, false);
        }
        if (kotlin.jvm.internal.o.b(this.f118110v1, p0Var)) {
            this.f118110v1 = null;
        }
        if (kotlin.jvm.internal.o.b(this.f118108u1, p0Var)) {
            this.f118108u1 = null;
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.K;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout.N(size2);
        if (size2 == 0) {
            View view = this.N;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "onCgiBack", "(IILcom/tencent/mm/data/cgi/FinderSearchCGI;Lcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "onCgiBack", "(IILcom/tencent/mm/data/cgi/FinderSearchCGI;Lcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.M;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(0);
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.K;
            if (refreshLoadMoreLayout2 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout2.setVisibility(8);
        } else {
            View view2 = this.N;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view2, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "onCgiBack", "(IILcom/tencent/mm/data/cgi/FinderSearchCGI;Lcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "onCgiBack", "(IILcom/tencent/mm/data/cgi/FinderSearchCGI;Lcom/tencent/mm/protocal/protobuf/FinderSearchResponse;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = this.M;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView2.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.K;
            if (refreshLoadMoreLayout3 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout3.setVisibility(0);
        }
        if (size == 0) {
            RecyclerView recyclerView = this.L;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        } else if (size < size2) {
            RecyclerView recyclerView2 = this.L;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemRangeInserted(size, size2 - size);
            }
        }
        fk2.g0.f230330a.e(hashCode());
        if (z16 || Y6()) {
            return;
        }
        RecyclerView recyclerView3 = this.L;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView3.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        int iY = ((FinderLinearLayoutManager) layoutManager).y() + 1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "[smoothScrollToNextPosition] nextPosition=" + iY, null);
        recyclerView3.post(new g2(recyclerView3, iY));
    }

    public final int a7() {
        if (Y6()) {
            return 2;
        }
        int i16 = this.X;
        return i16 != 0 ? i16 : this.U != null ? 10 : 14;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public boolean b0() {
        return false;
    }

    public final String b7(int i16) {
        String str = null;
        int i17 = Integer.MAX_VALUE;
        for (Map.Entry entry : this.F1.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            String str2 = (String) entry.getValue();
            int iAbs = Math.abs(i16 - iIntValue);
            if (i16 > iIntValue && iAbs < i17) {
                str = str2;
                i17 = iAbs;
            } else if (i16 <= 0 && iIntValue == 0) {
                return str2;
            }
        }
        return str;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public com.tencent.mm.plugin.finder.view.s4 c2() {
        return ((y7) d05.z.f207384a.a(this).a(y7.class)).C3();
    }

    public final void c7(vl2 vl2Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "recordEventInfo hotWord:" + vl2Var, null);
        if (vl2Var != null) {
            HashMap map = this.G1;
            String string = vl2Var.getString(0);
            if (string == null) {
                string = "";
            }
            map.put(string, (sw0) vl2Var.getCustom(6));
            String stringExtra = getIntent().getStringExtra("key_search_query");
            String str = stringExtra != null ? stringExtra : "";
            if (kotlin.jvm.internal.o.b(str, vl2Var.getString(0))) {
                d7(str);
            }
        }
    }

    public final void d7(String str) {
        View view;
        if (Y6()) {
            return;
        }
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "refreshHotSearchTitle hotWordText:" + str, null);
        sw0 sw0Var = (sw0) this.G1.get(str);
        this.f118096l1 = sw0Var;
        TextView textView = this.f118097p0;
        if (textView != null) {
            textView.setText(str);
        }
        if (sw0Var != null) {
            View view2 = this.f118114x0;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "refreshHotSearchTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "refreshHotSearchTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var != null || (view = this.f118114x0) == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "refreshHotSearchTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "refreshHotSearchTitle", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void e7(String hotWordText) {
        SearchHotWordListParcelable searchHotWordListParcelable = this.U;
        if (searchHotWordListParcelable != null) {
            kotlin.jvm.internal.o.g(hotWordText, "hotWordText");
            boolean zK0 = x8.K0(hotWordText);
            String str = searchHotWordListParcelable.f118221d;
            if (zK0) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "removePre return for empty", null);
            } else {
                Iterator it = searchHotWordListParcelable.f118224g.iterator();
                int i16 = -1;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    SearchHotWordParcelable searchHotWordParcelable = (SearchHotWordParcelable) it.next();
                    vl2 vl2Var = searchHotWordParcelable.f118225d;
                    if (x8.D0(vl2Var != null ? vl2Var.getString(0) : null, hotWordText)) {
                        com.tencent.mm.sdk.platformtools.m2.j(str, "remove :" + hotWordText + " index:" + searchHotWordListParcelable.f118224g.indexOf(searchHotWordParcelable) + ": position:" + searchHotWordListParcelable.f118223f, null);
                        break;
                    }
                    i16++;
                }
                if (i16 >= 0 && i16 < searchHotWordListParcelable.f118224g.size()) {
                    searchHotWordListParcelable.f118224g.remove(i16);
                    searchHotWordListParcelable.f118223f = i16 - 1;
                }
            }
        }
        DataBuffer dataBuffer = this.f118119z;
        if (dataBuffer.size() > 0) {
            Object objG0 = ph5.n0.g0(dataBuffer);
            sf2.o1 o1Var = objG0 instanceof sf2.o1 ? (sf2.o1) objG0 : null;
            if (o1Var != null) {
                kotlin.jvm.internal.o.g(hotWordText, "<set-?>");
                o1Var.f355498d = hotWordText;
            }
            RecyclerView recyclerView = this.L;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyItemChanged(dataBuffer.size() - 1);
            }
            this.F1.put(Integer.valueOf(dataBuffer.size() - 1), hotWordText);
        }
        com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "onSceneEnd remove for list empty!", null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void f5(BaseFinderFeed feed, boolean z16, boolean z17, int i16, boolean z18) {
        kotlin.jvm.internal.o.g(feed, "feed");
        sf2.c2.f355287a.b(((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), i16, feed.getFeedObject(), z16, z17, 2, feed.getShowLikeTips(), z18, j42.r.f(feed.getContact()));
    }

    public final void f7(zo.p0 p0Var, SearchHotWordListParcelable searchHotWordListParcelable) {
        LinkedList linkedList;
        if (p0Var == null || searchHotWordListParcelable == null || (linkedList = searchHotWordListParcelable.f118224g) == null) {
            return;
        }
        int i16 = searchHotWordListParcelable.f118223f + 1;
        if (i16 >= 0 && i16 < linkedList.size()) {
            p0Var.f446441w = ((SearchHotWordParcelable) searchHotWordListParcelable.f118224g.get(i16)).f118225d;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void g3(FinderItem feed, boolean z16, c75.s0 s0Var, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        sf2.v0.d(sf2.v0.f355628a, this, feed, z16, 2, i16, null, 32, null);
    }

    public final void g7() {
        TextView textView;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "showLoadMoreFooter", null);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.K;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x = refreshLoadMoreLayout.getF200111x();
        if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
            textView.setText(R.string.f47779el1);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.K;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x2 = refreshLoadMoreLayout2.getF200111x();
        TextView textView2 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.K;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x3 = refreshLoadMoreLayout3.getF200111x();
        View viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showLoadMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showLoadMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.K;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x4 = refreshLoadMoreLayout4.getF200111x();
        View viewFindViewById2 = f200111x4 != null ? f200111x4.findViewById(R.id.ile) : null;
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showLoadMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showLoadMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout5 = this.K;
        if (refreshLoadMoreLayout5 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x5 = refreshLoadMoreLayout5.getF200111x();
        View viewFindViewById3 = f200111x5 != null ? f200111x5.findViewById(R.id.m6l) : null;
        if (viewFindViewById3 == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showLoadMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showLoadMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    /* renamed from: getActivity */
    public MMActivity getF115726d() {
        return this;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ail;
    }

    public final void h7() {
        TextView textView;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "showNoMoreFooter", null);
        RefreshLoadMoreLayout refreshLoadMoreLayout = this.K;
        if (refreshLoadMoreLayout == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x = refreshLoadMoreLayout.getF200111x();
        if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
            textView.setText(R.string.f47781el3);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.K;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x2 = refreshLoadMoreLayout2.getF200111x();
        TextView textView2 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.K;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x3 = refreshLoadMoreLayout3.getF200111x();
        View viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showNoMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showNoMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.K;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x4 = refreshLoadMoreLayout4.getF200111x();
        View viewFindViewById2 = f200111x4 != null ? f200111x4.findViewById(R.id.ile) : null;
        if (viewFindViewById2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showNoMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showNoMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout5 = this.K;
        if (refreshLoadMoreLayout5 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View f200111x5 = refreshLoadMoreLayout5.getF200111x();
        View viewFindViewById3 = f200111x5 != null ? f200111x5.findViewById(R.id.m6l) : null;
        if (viewFindViewById3 != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showNoMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "showNoMoreFooter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        RecyclerView recyclerView = this.L;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager");
        int iY = ((FinderLinearLayoutManager) layoutManager).y();
        if (iY == -1) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "[smoothScrollToLastPosition] nextPosition=" + iY, null);
        recyclerView.post(new f2(recyclerView, iY));
    }

    public final void i7() {
        if (this.H == 0) {
            FTSSearchView fTSSearchView = this.f118099q;
            if (fTSSearchView == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            if (fTSSearchView.getParent() == null) {
                ((FrameLayout) findViewById(R.id.f39167ea)).removeAllViews();
                FTSSearchView fTSSearchView2 = this.f118099q;
                if (fTSSearchView2 == null) {
                    kotlin.jvm.internal.o.o("searchView");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams = fTSSearchView2.getSearchContainer().getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams).leftMargin = 0;
                FTSSearchView fTSSearchView3 = this.f118099q;
                if (fTSSearchView3 == null) {
                    kotlin.jvm.internal.o.o("searchView");
                    throw null;
                }
                fTSSearchView3.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                FrameLayout frameLayout = (FrameLayout) findViewById(R.id.f39167ea);
                FTSSearchView fTSSearchView4 = this.f118099q;
                if (fTSSearchView4 != null) {
                    frameLayout.addView(fTSSearchView4);
                } else {
                    kotlin.jvm.internal.o.o("searchView");
                    throw null;
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{j70.class, FinderSpeedControlUIC.class, com.tencent.mm.plugin.finder.viewmodel.component.n2.class, cz.class, f73.n.class, dj2.h.class, FinderBulletUIC.class, di.class, y7.class, z7.class, ni.class, com.tencent.mm.plugin.finder.viewmodel.component.f4.class, mw.class});
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    /* renamed from: isHideStatusBar */
    public boolean getL() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 j4(BaseFinderFeed feed, int i16, c75.s0 holder, di5.a aVar) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new l1(feed, aVar, this, holder, i16);
    }

    public final void j7(String str) {
        TextView textView = this.C1;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.C1;
        if (textView2 != null) {
            textView2.setText(str);
        }
        Runnable runnable = this.B1;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.A1;
        if (runnable != null) {
            q3Var.removeCallbacks(runnable);
            this.B1 = null;
        }
        e2 e2Var = new e2(this);
        this.B1 = e2Var;
        q3Var.postDelayed(e2Var, this.D1);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k7(java.lang.String r26, com.tencent.mm.protobuf.g r27, boolean r28, boolean r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 774
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.search.FinderFeedSearchUI.k7(java.lang.String, com.tencent.mm.protobuf.g, boolean, boolean):void");
    }

    public final boolean m7(boolean z16) {
        oh5.f0 f0Var;
        vl2 vl2Var;
        String string;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "startSearchNextHot: " + this.U + " isPreloadingNextHotWord:" + this.f118112w1, null);
        if (Y6()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "startSearchNextHot return for BlockHotSearch.", null);
            return true;
        }
        if (this.f118112w1) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "startSearchNextHot return for isPreloadingNextHotWord.", null);
            return true;
        }
        SearchHotWordListParcelable searchHotWordListParcelable = this.U;
        if (searchHotWordListParcelable == null) {
            f0Var = null;
        } else {
            if (searchHotWordListParcelable.f118224g.isEmpty()) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "startSearchNextHot return for searchHotWordParcelableList is null.", null);
                return false;
            }
            int i16 = searchHotWordListParcelable.f118223f;
            if (i16 < 0) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "startSearchNextHot return for invalid pos:" + searchHotWordListParcelable.f118223f + '.', null);
                return false;
            }
            int i17 = i16 + 1;
            searchHotWordListParcelable.f118223f = i17;
            if (i17 >= searchHotWordListParcelable.f118224g.size()) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "startSearchNextHot: return for pos:" + searchHotWordListParcelable.f118223f + " over size:" + searchHotWordListParcelable.f118224g.size() + '.', null);
                searchHotWordListParcelable.f118223f = searchHotWordListParcelable.f118223f + (-1);
                return false;
            }
            SearchHotWordParcelable searchHotWordParcelable = (SearchHotWordParcelable) searchHotWordListParcelable.f118224g.get(searchHotWordListParcelable.f118223f);
            searchHotWordListParcelable.f118222e = searchHotWordParcelable;
            if (searchHotWordParcelable != null && (vl2Var = searchHotWordParcelable.f118225d) != null && (string = vl2Var.getString(0)) != null) {
                this.f118103s = string;
                this.f118105t = 0;
                String string2 = UUID.randomUUID().toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                this.B = string2;
                this.f118111w = null;
                SearchHotWordParcelable searchHotWordParcelable2 = searchHotWordListParcelable.f118222e;
                kotlin.jvm.internal.o.d(searchHotWordParcelable2);
                vl2 vl2Var2 = searchHotWordParcelable2.f118225d;
                kotlin.jvm.internal.o.d(vl2Var2);
                zo.p0 p0Var = new zo.p0(this.f118103s, this.f118105t, this.B, this.f118111w, 10, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), vl2Var2.getByteString(4), null, null, this.V, false, 0, 3456, null);
                this.f118110v1 = p0Var;
                p0Var.f446440v = 3;
                p0Var.f446442x = z16;
                f7(p0Var, this.U);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "startSearchNextHot pos:" + searchHotWordListParcelable.f118223f + " query:" + this.f118103s + " isPreload:" + z16 + " preloadNetSceneFinderSearch:" + this.f118110v1, null);
                if (!z16) {
                    t4 t4Var = this.T;
                    if (t4Var == null) {
                        kotlin.jvm.internal.o.o("searchSuggestionManager");
                        throw null;
                    }
                    String text = this.f118103s;
                    kotlin.jvm.internal.o.g(text, "text");
                    t4Var.f118440l = text;
                    FTSSearchView fTSSearchView = this.f118099q;
                    if (fTSSearchView == null) {
                        kotlin.jvm.internal.o.o("searchView");
                        throw null;
                    }
                    fTSSearchView.getFtsEditText().p(this.f118103s, null, true);
                }
                zo.p0 p0Var2 = this.f118110v1;
                if (p0Var2 != null) {
                    ah0.v.S(p0Var2.j(), new j2(this, p0Var2)).m(this);
                }
                this.f118112w1 = true;
                return true;
            }
            StringBuilder sb6 = new StringBuilder("startSearchNextHot hotWord:");
            SearchHotWordParcelable searchHotWordParcelable3 = searchHotWordListParcelable.f118222e;
            sb6.append(searchHotWordParcelable3 != null ? searchHotWordParcelable3.f118225d : null);
            sb6.append('.');
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", sb6.toString(), null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "startSearchNextHot return for null.", null);
        }
        return false;
    }

    public final void n7(String str, boolean z16) {
        String str2;
        String str3;
        String str4;
        zo.p0 p0Var;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "startSearchNextPage: " + str + " isPreload:" + z16, null);
        if (Y6()) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderFeedSearchUI", "startSearchNextPage return for BlockHotSearch.", null);
            return;
        }
        if (this.f118112w1) {
            return;
        }
        int iA7 = a7();
        if (iA7 == 2 || iA7 == 10 || iA7 == 14) {
            str2 = "Finder.FinderFeedSearchUI";
            str3 = " isPreload:";
            str4 = "startSearchNextPage: ";
            p0Var = new zo.p0(str, this.f118105t, this.B, this.f118111w, iA7, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), this.W, null, null, this.V, false, 0, 3456, null);
        } else {
            str2 = "Finder.FinderFeedSearchUI";
            str3 = " isPreload:";
            str4 = "startSearchNextPage: ";
            p0Var = new zo.p0(str, this.f118105t, this.B, this.f118111w, iA7, ((jz) d05.z.f207384a.a(this).a(jz.class)).J3(), null, this.W, null, this.V, false, 0, 3392, null);
        }
        this.f118108u1 = p0Var;
        p0Var.f446442x = z16;
        if (this.F) {
            f7(p0Var, this.U);
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, str4 + str + str3 + z16 + " netSceneFinderSearch:" + this.f118108u1, null);
        zo.p0 p0Var2 = this.f118110v1;
        if (p0Var2 != null) {
            ah0.v.S(p0Var2.j(), new k2(this, p0Var2)).m(this);
        }
        g7();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        z7 z7Var = (z7) d05.z.f207384a.a(context).e(z7.class);
        if (z7Var != null && z7Var.B3()) {
            return;
        }
        com.tencent.mm.plugin.finder.view.s4 s4VarC2 = c2();
        if (s4VarC2 != null && s4VarC2.b()) {
            s4VarC2.a();
            return;
        }
        FinderLikeDrawer finderLikeDrawer = this.R;
        if (finderLikeDrawer == null) {
            kotlin.jvm.internal.o.o("friendLikeDrawer");
            throw null;
        }
        if (!finderLikeDrawer.q()) {
            finish();
            return;
        }
        FinderLikeDrawer finderLikeDrawer2 = this.R;
        if (finderLikeDrawer2 != null) {
            finderLikeDrawer2.u();
        } else {
            kotlin.jvm.internal.o.o("friendLikeDrawer");
            throw null;
        }
    }

    @Override // q35.v
    public void onClickBackBtn(View view) {
        hideVKB();
        finish();
    }

    public void onClickCancelBtn(View view) {
        hideVKB();
        finish();
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
        FTSSearchView fTSSearchView = this.f118099q;
        if (fTSSearchView == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView.getFtsEditText().m();
        showVKB();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderFeedDetailUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        boolean z16;
        h42.c cVarO0;
        super.onCreate(bundle);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderFeedSearchUI);
        FTSSearchView fTSSearchView = new FTSSearchView((Context) this, false);
        this.f118099q = fTSSearchView;
        fTSSearchView.setSearchViewListener(this);
        FTSSearchView fTSSearchView2 = this.f118099q;
        if (fTSSearchView2 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView2.getFtsEditText().setHint(getString(R.string.f46521y8));
        FTSSearchView fTSSearchView3 = this.f118099q;
        if (fTSSearchView3 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView3.getFtsEditText().setFtsEditTextListener(this);
        FTSSearchView fTSSearchView4 = this.f118099q;
        if (fTSSearchView4 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView4.getFtsEditText().setCanDeleteTag(false);
        FTSSearchView fTSSearchView5 = this.f118099q;
        if (fTSSearchView5 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView5.getFtsEditText().g();
        FTSSearchView fTSSearchView6 = this.f118099q;
        if (fTSSearchView6 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        View viewFindViewById = fTSSearchView6.findViewById(R.id.b5i);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "initSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "initSearchView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        FTSSearchView fTSSearchView7 = this.f118099q;
        if (fTSSearchView7 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView7.getSearchContainer().setBackground(null);
        FTSSearchView fTSSearchView8 = this.f118099q;
        if (fTSSearchView8 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = fTSSearchView8.getSearchContainer().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).leftMargin = 0;
        FTSSearchView fTSSearchView9 = this.f118099q;
        if (fTSSearchView9 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView9.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.f39167ea);
        FTSSearchView fTSSearchView10 = this.f118099q;
        if (fTSSearchView10 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        frameLayout.addView(fTSSearchView10);
        FTSSearchView fTSSearchView11 = this.f118099q;
        if (fTSSearchView11 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        int color = fTSSearchView11.getContext().getResources().getColor(R.color.f36082u5);
        FTSSearchView fTSSearchView12 = this.f118099q;
        if (fTSSearchView12 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView12.getFtsEditText().getEditText().setTextColor(color);
        FTSSearchView fTSSearchView13 = this.f118099q;
        if (fTSSearchView13 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView13.getSearchIcon().setIconColor(color);
        FTSSearchView fTSSearchView14 = this.f118099q;
        if (fTSSearchView14 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        fTSSearchView14.getFtsEditText().getClearBtn().getDrawable().setColorFilter(color, PorterDuff.Mode.SRC_ATOP);
        k4.f118310d.clear();
        ox0 ox0Var = k4.f118309c;
        if (ox0Var != null) {
            k4.f118309c = null;
            String string = ox0Var.getString(6);
            this.B = string == null ? "" : string;
            String string2 = ox0Var.getString(0);
            this.f118103s = string2 != null ? string2 : "";
            this.f118105t = ox0Var.getInteger(1);
            this.f118107u = ox0Var.getInteger(2);
            this.f118111w = ox0Var.getByteString(4);
            this.A = ox0Var.getInteger(5);
            LinkedList<FinderObject> list = ox0Var.getList(3);
            kotlin.jvm.internal.o.f(list, "getObjectList(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            for (FinderObject finderObject : list) {
                kotlin.jvm.internal.o.d(finderObject);
                V6(finderObject);
                arrayList2.add(oh5.f0.f319900a);
            }
        } else {
            String string3 = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            this.B = string3;
            this.f118103s = "";
            FTSSearchView fTSSearchView15 = this.f118099q;
            if (fTSSearchView15 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView15.getFtsEditText().m();
            FTSSearchView fTSSearchView16 = this.f118099q;
            if (fTSSearchView16 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView16.getFtsEditText().s();
        }
        androidx.recyclerview.widget.v2 v2Var = this.D;
        v2Var.e(1, 10);
        v2Var.e(2, 10);
        this.S = new j4(this, true, true, new v1(this), null);
        hs hsVar = bu.f125889z;
        bu.B.clear();
        bu.C.clear();
        bu.D.clear();
        FTSSearchView fTSSearchView17 = this.f118099q;
        if (fTSSearchView17 == null) {
            kotlin.jvm.internal.o.o("searchView");
            throw null;
        }
        FTSEditTextView ftsEditText = fTSSearchView17.getFtsEditText();
        kotlin.jvm.internal.o.f(ftsEditText, "getFtsEditText(...)");
        t4 t4Var = new t4(this, ftsEditText, 0, 3, false, false, new x1(this));
        this.T = t4Var;
        t4Var.f118442n = new y1(this);
        pb pbVar = FinderLikeDrawer.D;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Window window = getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        this.R = pbVar.a(context, window, 1, false);
        View viewFindViewById2 = getContext().findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById2;
        this.K = refreshLoadMoreLayout;
        this.L = refreshLoadMoreLayout.getRecyclerView();
        View viewFindViewById3 = getContext().findViewById(R.id.kcj);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.M = (TextView) viewFindViewById3;
        View viewFindViewById4 = getContext().findViewById(R.id.im7);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.N = viewFindViewById4;
        this.C1 = (TextView) getContext().findViewById(R.id.mea);
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(this);
        finderLinearLayoutManager.f124614x = 25.0f;
        ((ap.i) bv4.n0.c(ap.i.class)).getClass();
        finderLinearLayoutManager.f124615y = ((Number) a20.f118939a.w0().p()).intValue();
        finderLinearLayoutManager.f124616z = 100;
        ArrayList arrayList3 = new ArrayList();
        DataBuffer dataBuffer = this.f118119z;
        Iterator<T> it = dataBuffer.iterator();
        while (it.hasNext()) {
            sf2.j5 j5Var = (sf2.j5) it.next();
            FinderItem feedObject = j5Var instanceof BaseFinderFeed ? ((BaseFinderFeed) j5Var).getFeedObject() : null;
            if (feedObject != null) {
                arrayList3.add(feedObject);
            }
        }
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.e(pp2.f5.class).a(y42.i0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        y42.i0.Q3((y42.i0) c1VarA, arrayList3, 6, null, 0, null, 28, null);
        RecyclerView recyclerView = this.L;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(finderLinearLayoutManager);
        final WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.search.FinderFeedSearchUI$buildItemCoverts$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == -11) {
                    return new mt();
                }
                if (type != 2) {
                    if (type != 4) {
                        if (type == 9) {
                            FinderFeedSearchUI finderFeedSearchUI = this.this$0;
                            return new xe(finderFeedSearchUI.P, finderFeedSearchUI, false, 0, 0, 28, null);
                        }
                        if (type != 3001) {
                            if (type != 3002) {
                                return new com.tencent.mm.plugin.finder.convert.l2();
                            }
                        }
                    }
                    FinderFeedSearchUI finderFeedSearchUI2 = this.this$0;
                    return new ag(finderFeedSearchUI2.P, finderFeedSearchUI2, false, 0, false, 28, null);
                }
                return new ee(this.this$0, false, 0, false, 14, null);
            }
        }, dataBuffer, false);
        RecyclerView recyclerView2 = this.L;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView2.setAdapter(wxRecyclerAdapter);
        RecyclerView recyclerView3 = this.L;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView3.f(this.f118120z1);
        RecyclerView recyclerView4 = this.L;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        FinderRecyclerView finderRecyclerView = recyclerView4 instanceof FinderRecyclerView ? (FinderRecyclerView) recyclerView4 : null;
        if (finderRecyclerView != null) {
            FinderRecyclerView.h1(finderRecyclerView, finderLinearLayoutManager, null, 2, null);
        }
        RecyclerView recyclerView5 = this.L;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView5.setHasFixedSize(true);
        RecyclerView recyclerView6 = this.L;
        if (recyclerView6 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView6.setItemViewCacheSize(5);
        RecyclerView recyclerView7 = this.L;
        if (recyclerView7 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        Boolean bool = Boolean.TRUE;
        recyclerView7.setTag(R.id.swn, bool);
        TextView textView = this.M;
        if (textView == null) {
            kotlin.jvm.internal.o.o("noResultView");
            throw null;
        }
        textView.setTextColor(getResources().getColor(R.color.f36071tt));
        getContext().findViewById(R.id.orv).setBackgroundColor(getResources().getColor(R.color.f35990rk));
        View viewFindViewById5 = getContext().findViewById(R.id.ggn);
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(viewFindViewById5, arrayList4.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById5.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(viewFindViewById5, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getContext().findViewById(R.id.aa9).setOnClickListener(new p1(this));
        int iH = nk.h(getContext()) + nk.a(getContext()) + ((int) getContext().getResources().getDimension(R.dimen.f36506cn));
        ViewGroup.LayoutParams layoutParams2 = getContext().findViewById(R.id.h0r).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams2).topMargin = iH;
        ViewGroup.LayoutParams layoutParams3 = getContext().findViewById(R.id.f43376ns4).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams3).topMargin = iH;
        getContext().findViewById(R.id.h0r).setTag(bool);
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
        ((ViewGroup) findViewById(R.id.ggn)).setPadding(0, nk.h(this), 0, 0);
        oj.f0(getWindow(), false);
        oj.e0(getWindow(), false);
        setNavigationbarColor(getResources().getColor(R.color.f35550f3));
        i6 i6Var = new i6();
        RecyclerView recyclerView8 = this.L;
        if (recyclerView8 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        i6Var.b(recyclerView8);
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.K;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View viewInflate = ad.b(getContext()).inflate(R.layout.civ, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout2.setLoadMoreFooter(viewInflate);
        RecyclerView recyclerView9 = this.L;
        if (recyclerView9 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView9.setOnTouchListener(new q1(this));
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.K;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout3.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.K;
        if (refreshLoadMoreLayout4 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout4.setActionCallback(new r1(this));
        String str = this.f118103s;
        if (str != null) {
            t4 t4Var2 = this.T;
            if (t4Var2 == null) {
                kotlin.jvm.internal.o.o("searchSuggestionManager");
                throw null;
            }
            t4Var2.f118440l = str;
            FTSSearchView fTSSearchView18 = this.f118099q;
            if (fTSSearchView18 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView18.getFtsEditText().p(str, null, true);
        }
        RecyclerView recyclerView10 = this.L;
        if (recyclerView10 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        int i16 = this.A;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(Integer.valueOf(i16));
        Collections.reverse(arrayList5);
        ie0.a.d(recyclerView10, arrayList5.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView10.Z0(((Integer) arrayList5.get(0)).intValue());
        ie0.a.f(recyclerView10, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "initContentView", "()V", "Undefined", "scrollToPosition", "(I)V");
        androidx.lifecycle.c1 c1VarA2 = uVar.c(this).a(jz.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        h42.n nVarM3 = ((jz) c1VarA2).M3(-1);
        if (nVarM3 != null) {
            RecyclerView recyclerView11 = this.L;
            if (recyclerView11 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            nVarM3.d(recyclerView11);
        }
        Object objA = uVar.c(this).a(jz.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        h42.c cVarO02 = k9.O0((k9) objA, 0, 1, null);
        if (cVarO02 != null) {
            cVarO02.a(new u0(this));
        }
        alive();
        alive();
        oh5.g gVar = this.f118100q1;
        ((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) gVar).getValue()).v0(2, 6, new s1(this));
        Object objA2 = uVar.c(this).a(jz.class);
        kotlin.jvm.internal.o.f(objA2, "get(...)");
        h42.c cVarO03 = k9.O0((k9) objA2, 0, 1, null);
        if (cVarO03 != null) {
            cVarO03.a((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) gVar).getValue());
        }
        oh5.g gVar2 = this.f118102r1;
        i7 i7Var = (i7) ((oh5.n) gVar2).getValue();
        t1 t1Var = new t1(this);
        RecyclerView recyclerView12 = this.L;
        if (recyclerView12 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(t1Var, recyclerView12);
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        if (jzVar != null && (cVarO0 = k9.O0(jzVar, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) ((i7) ((oh5.n) gVar2).getValue());
            e4Var.getClass();
            cVarO0.a(e4Var);
        }
        FinderFeedMegaVideoBtnAnimUIC finderFeedMegaVideoBtnAnimUIC = (FinderFeedMegaVideoBtnAnimUIC) uVar.c(this).a(FinderFeedMegaVideoBtnAnimUIC.class);
        RecyclerView recyclerView13 = this.L;
        if (recyclerView13 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        finderFeedMegaVideoBtnAnimUIC.C3(recyclerView13);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<FeedUpdateEvent> iListener = new IListener<FeedUpdateEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.search.FinderFeedSearchUI$initContentView$7
            {
                this.__eventId = 439877283;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedUpdateEvent event = (FeedUpdateEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                ah0.v.T(0L, new u1(event, this.f118124d, wxRecyclerAdapter));
                return true;
            }
        };
        this.f118104s1 = iListener;
        iListener.alive();
        j7.t0(this.P, this, null, new z1(this), false, 8, null);
        String stringExtra = getIntent().getStringExtra("key_search_query");
        if (!x8.K0(stringExtra)) {
            t4 t4Var3 = this.T;
            if (t4Var3 == null) {
                kotlin.jvm.internal.o.o("searchSuggestionManager");
                throw null;
            }
            kotlin.jvm.internal.o.d(stringExtra);
            t4Var3.f118440l = stringExtra;
            FTSSearchView fTSSearchView19 = this.f118099q;
            if (fTSSearchView19 == null) {
                kotlin.jvm.internal.o.o("searchView");
                throw null;
            }
            fTSSearchView19.getFtsEditText().p(stringExtra, null, true);
            this.X = getIntent().getIntExtra("key_search_request_scene", 0);
            byte[] byteArrayExtra = getIntent().getByteArrayExtra("key_search_session_buffer");
            if (byteArrayExtra != null) {
                this.W = new com.tencent.mm.protobuf.g(byteArrayExtra, 0, byteArrayExtra.length);
            }
            this.U = (SearchHotWordListParcelable) getIntent().getParcelableExtra("key_search_hot_word_info");
            byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("key_search_hot_word_buffer");
            if (byteArrayExtra2 != null) {
                this.V = new com.tencent.mm.protobuf.g(byteArrayExtra2, 0, byteArrayExtra2.length);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFeedSearchUI", "searchHotWordList: " + this.U, null);
            this.F = true;
            this.H = 6;
            if (getIntent().getBooleanExtra("key_search_is_from_feed_list", false)) {
                this.H = 5;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedid", ah0.v.t(getIntent().getLongExtra("key_search_feed_id", 0L)));
                jSONObject.put("requestid", this.B);
                jSONObject.put("query_word", stringExtra);
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                fk2.f3 f3Var = (fk2.f3) mVarC;
                String string4 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string4, "toString(...)");
                String strR = wk5.i0.r(string4, ",", ";", false);
                AppCompatActivity context3 = getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                jz jzVar2 = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context3).a(jz.class) : null;
                fk2.f3.Ma(f3Var, 1, "hotsearch_timelinespot", strR, jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
            }
            if (getIntent().getBooleanExtra("key_search_is_from_wx_global_search", false)) {
                this.F = false;
                this.H = 0;
                i7();
            }
            if (getIntent().getBooleanExtra("key_search_ban_get_hot_search_list", false)) {
                z16 = true;
                this.G = true;
            } else {
                z16 = true;
            }
            fk2.g0.f230330a.f(hashCode());
            k7(stringExtra, this.W, this.F, z16);
            if (!this.F) {
                j4 j4Var = this.S;
                if (j4Var == null) {
                    kotlin.jvm.internal.o.o("historyLogic");
                    throw null;
                }
                j4Var.c(stringExtra);
            }
            if (this.U == null) {
                vl2 vl2Var = new vl2();
                vl2Var.set(0, stringExtra);
                vl2Var.set(4, this.W);
                vl2Var.set(1, 1);
                X6(vl2Var, false);
            }
            if (!Y6()) {
                if (this.Z == null) {
                    View viewInflate2 = ad.b(getContext()).inflate(R.layout.f45221bk0, (ViewGroup) null);
                    this.f118114x0 = viewInflate2.findViewById(R.id.h1o);
                    this.f118097p0 = (TextView) viewInflate2.findViewById(R.id.h1q);
                    this.f118117y0 = viewInflate2.findViewById(R.id.h1p);
                    Context context4 = viewInflate2.getContext();
                    kotlin.jvm.internal.o.f(context4, "getContext(...)");
                    this.f118098p1 = new p2(context4);
                    TextView textView2 = this.f118097p0;
                    if (textView2 != null) {
                        oj.o0(textView2.getPaint(), 0.8f);
                    }
                    View view = this.f118117y0;
                    if (view != null) {
                        view.setOnClickListener(new w1(this, viewInflate2));
                    }
                    this.Z = viewInflate2;
                }
                View view2 = this.Z;
                if (view2 != null) {
                    ((FrameLayout) findViewById(R.id.f39167ea)).removeAllViews();
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams4.setMarginEnd((int) getResources().getDimension(R.dimen.f36530db));
                    ((FrameLayout) findViewById(R.id.f39167ea)).addView(view2, layoutParams4);
                }
            }
            d7(stringExtra);
        }
        if (((Boolean) ((q32.a) ((oh5.n) a20.f119015f0).getValue()).p()).booleanValue() || ((Boolean) ((q32.a) ((oh5.n) a20.f119030g0).getValue()).p()).booleanValue()) {
            AppCompatActivity context5 = getContext();
            kotlin.jvm.internal.o.f(context5, "getContext(...)");
            f73.n nVar = (f73.n) uVar.c(context5).a(f73.n.class);
            DataBuffer dataBuffer2 = this.f118119z;
            j7 j7Var = this.P;
            jz jzVar3 = (jz) d05.z.f207384a.a(this).a(jz.class);
            nVar.C3(dataBuffer2, 0, j7Var, jzVar3 != null ? k9.O0(jzVar3, 0, 1, null) : null, -1);
        }
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        this.Y = new com.tencent.mm.pluginsdk.forward.m();
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderFeedSearchUI)).sd(this, qq1.a.Finder);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        h42.c cVarO0;
        k4.f118310d.clear();
        j4 j4Var = this.S;
        if (j4Var == null) {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
        j4Var.a();
        cl2.o.f24718a.c();
        dead();
        dead();
        hideVKB();
        oh5.g gVar = this.f118100q1;
        ((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) gVar).getValue()).onDetach();
        d05.z zVar = d05.z.f207384a;
        Object objA = zVar.a(this).a(jz.class);
        kotlin.jvm.internal.o.f(objA, "get(...)");
        h42.c cVarO02 = k9.O0((k9) objA, 0, 1, null);
        if (cVarO02 != null) {
            cVarO02.d((com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) gVar).getValue());
        }
        oh5.g gVar2 = this.f118102r1;
        ((com.tencent.mm.plugin.finder.feed.model.e4) ((i7) ((oh5.n) gVar2).getValue())).onDetach();
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) zVar.a(context).a(jz.class) : null;
        if (jzVar != null && (cVarO0 = k9.O0(jzVar, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) ((i7) ((oh5.n) gVar2).getValue());
            e4Var.getClass();
            cVarO0.d(e4Var);
        }
        IListener iListener = this.f118104s1;
        if (iListener != null) {
            iListener.dead();
        }
        RecyclerView recyclerView = this.L;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.U0(this.f118120z1);
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.K3((qa) mVarC, null, yc2.u1.f434586f, "6", yc2.w.f434644f, 0, 0L, 0, 112, null);
        if (this.T == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        if (this.Y != null) {
            return;
        }
        kotlin.jvm.internal.o.o("quickMenuHelper");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.K3((qa) mVarC, null, yc2.u1.f434586f, "6", yc2.w.f434643e, 0, 0L, 0, 112, null);
        if (this.f118101r) {
            this.f118101r = false;
        } else {
            RecyclerView recyclerView = this.L;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            recyclerView.post(new b2(this));
        }
        if (this.T == null) {
            kotlin.jvm.internal.o.o("searchSuggestionManager");
            throw null;
        }
        RecyclerView recyclerView2 = this.L;
        if (recyclerView2 != null) {
            recyclerView2.post(new c2(this));
        } else {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
        hideVKB();
    }

    @Override // q35.l
    public void p2(String str, String str2, List list, q35.n nVar) {
        String string;
        if (str == null || (string = wk5.n0.q0(str).toString()) == null) {
            string = "";
        }
        if (x8.K0(string)) {
            View view = this.N;
            if (view == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderFeedSearchUI", "onEditTextChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/tencent/mm/ui/search/FTSEditTextView$TextChangeStatus;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = this.M;
            if (textView == null) {
                kotlin.jvm.internal.o.o("noResultView");
                throw null;
            }
            textView.setVisibility(8);
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.K;
            if (refreshLoadMoreLayout == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            refreshLoadMoreLayout.setVisibility(8);
        }
        j4 j4Var = this.S;
        if (j4Var != null) {
            j4Var.b(string);
        } else {
            kotlin.jvm.internal.o.o("historyLogic");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.t4 q0(BaseFinderFeed feed, c75.s0 holder) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(holder, "holder");
        return new o1(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.r4 q6(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new m1(this, feed);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 t1(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new z0(feed, this, sheet);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public void w0(BaseFinderFeed feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        DataBuffer dataBuffer = this.f118119z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : dataBuffer) {
            if (obj instanceof BaseFinderFeed) {
                arrayList.add(obj);
            }
        }
        LinkedList<oh5.l> linkedList = new LinkedList();
        synchronized (arrayList) {
            int i16 = 0;
            for (Object obj2 : arrayList) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj2;
                if ((baseFinderFeed instanceof BaseFinderFeed) && baseFinderFeed.getFeedObject().getId() == feed.getFeedObject().getId()) {
                    linkedList.add(0, new oh5.l(Integer.valueOf(i16), baseFinderFeed));
                }
                i16 = i17;
            }
        }
        for (oh5.l lVar : linkedList) {
            this.f118119z.remove(lVar.f319908e);
            RecyclerView recyclerView = this.L;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyItemRangeRemoved(((Number) lVar.f319907d).intValue(), 1);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j8
    public tw4.o4 y4(BaseFinderFeed feed, com.tencent.mm.ui.widget.dialog.i1 sheet, int i16) {
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(sheet, "sheet");
        return new y0(this, feed);
    }
}
