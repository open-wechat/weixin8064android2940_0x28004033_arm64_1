package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.FinderProfileFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.profile.FinderProfileAllFragment;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.gu;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.c61;
import wq4.d61;
import wq4.e54;
import wq4.f61;
import wq4.rg2;

/* loaded from: classes2.dex */
public final class FinderProfileAllLayoutUIC extends UIComponent {

    /* renamed from: v */
    public static final k0 f116492v = new k0(null);

    /* renamed from: d */
    public final oh5.g f116493d;

    /* renamed from: e */
    public final oh5.g f116494e;

    /* renamed from: f */
    public final com.tencent.wechat.aff.emoticon.s f116495f;

    /* renamed from: g */
    public int f116496g;

    /* renamed from: h */
    public int f116497h;

    /* renamed from: i */
    public final FinderProfileAllLayoutUIC$feedProgressListener$1 f116498i;

    /* renamed from: m */
    public kotlinx.coroutines.q2 f116499m;

    /* renamed from: n */
    public final oh5.g f116500n;

    /* renamed from: o */
    public final oh5.g f116501o;

    /* renamed from: p */
    public final oh5.g f116502p;

    /* renamed from: q */
    public final oh5.g f116503q;

    /* renamed from: r */
    public final BaseFinderFeedLoader f116504r;

    /* renamed from: s */
    public c61 f116505s;

    /* renamed from: t */
    public e54 f116506t;

    /* renamed from: u */
    public LinkedList f116507u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC$feedProgressListener$1] */
    public FinderProfileAllLayoutUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f116493d = oh5.h.a(new s0(activity));
        this.f116494e = oh5.h.a(new h1(activity));
        this.f116495f = new com.tencent.wechat.aff.emoticon.s();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f116498i = new IListener<FeedPostProgressEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC$feedProgressListener$1
            {
                this.__eventId = 1870727551;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedPostProgressEvent event = (FeedPostProgressEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("[updateProgress] localId:");
                dl.ha haVar = event.f51597g;
                sb6.append(haVar.f213014a);
                sb6.append(", progress:");
                sb6.append(haVar.f213015b);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ProfileAllLayoutUIC", sb6.toString(), null);
                this.f116510d.f116504r.updateProgressByLocalId(haVar.f213014a);
                return true;
            }
        };
        this.f116500n = oh5.h.a(new v0(this));
        this.f116501o = oh5.h.a(new j1(this));
        this.f116502p = oh5.h.a(new t0(this));
        this.f116503q = oh5.h.a(i1.f116903d);
        this.f116504r = new BaseFinderFeedLoader() { // from class: com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC$baseFeedLoader$1

            /* renamed from: d */
            public String f116508d;

            public FinderProfileAllLayoutUIC$baseFeedLoader$1() {
                super(null, 1, null);
                this.f116508d = "FinderProfileAllLayoutUIC.BaseFeedLoader";
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader
            public com.tencent.mm.plugin.finder.feed.model.internal.p0 createDataFetch() {
                return new n0();
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.internal.DataStore
            /* renamed from: getTAG, reason: from getter */
            public String getF116508d() {
                return this.f116508d;
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
            public boolean isObservePostEvent() {
                FinderProfileAllLayoutUIC finderProfileAllLayoutUIC = this.f116509e;
                Activity context = finderProfileAllLayoutUIC.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                if (((n2) zVar.a((AppCompatActivity) context).a(n2.class)).isSelf()) {
                    Activity context2 = finderProfileAllLayoutUIC.getContext();
                    kotlin.jvm.internal.o.g(context2, "context");
                    d05.z zVar2 = d05.z.f207384a;
                    if (!(context2 instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    if (((n2) zVar2.a((AppCompatActivity) context2).a(n2.class)).isSelfFlag()) {
                        return true;
                    }
                }
                return false;
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader, im2.u0
            public void onPostOk(long j16, long j17) {
                FinderProfileFeedLoader feedLoader;
                super.onPostOk(j16, j17);
                FinderItem finderItemH = cl2.k.f24702a.h(j17);
                if (finderItemH == null) {
                    return;
                }
                finderItemH.setLocalId(j16);
                finderItemH.setProfileTabScene(3);
                com.tencent.mm.sdk.platformtools.m2.j(this.f116508d, "[onPostOk] svrID:" + ah0.v.t(j17) + " localId:" + j16, null);
                if (finderItemH.isMemberFeed() && (supportMemberFeedType() & finderItemH.getLocalMemberFeedType()) == 0) {
                    return;
                }
                BaseFinderFeed baseFinderFeedTransformFinderObj = transformFinderObj(finderItemH);
                il ilVarJ3 = this.f116509e.J3();
                if (ilVarJ3 == null || (feedLoader = ilVarJ3.getFeedLoader()) == null) {
                    return;
                }
                feedLoader.updateByLocalId(baseFinderFeedTransformFinderObj, false);
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.BaseFinderFeedLoader
            public BaseFinderFeed onPostStart(long j16, boolean z16) {
                FinderItem finderItemF = dl2.t.f214868a.f(j16);
                if (finderItemF == null) {
                    return null;
                }
                if (finderItemF.isMemberFeed() && (supportMemberFeedType() & finderItemF.getLocalMemberFeedType()) == 0) {
                    return null;
                }
                if (finderItemF.isMvFeed() && interceptMvPostStart()) {
                    return null;
                }
                BaseFinderFeed baseFinderFeedTransformFinderObj = transformFinderObj(finderItemF);
                baseFinderFeedTransformFinderObj.D1(!j42.r.b());
                baseFinderFeedTransformFinderObj.F1(z16);
                baseFinderFeedTransformFinderObj.getFeedObject().setProfileTabScene(3);
                String str = this.f116508d;
                StringBuilder sb6 = new StringBuilder("onPostStart localId");
                sb6.append(j16);
                sb6.append(" videoSectionItemSize:");
                FinderProfileAllLayoutUIC finderProfileAllLayoutUIC = this.f116509e;
                sb6.append(finderProfileAllLayoutUIC.f116497h);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                int i16 = finderProfileAllLayoutUIC.f116497h;
                if (i16 > 0) {
                    if (i16 == finderProfileAllLayoutUIC.f116496g + 1) {
                        ah0.v.V(new o0(finderProfileAllLayoutUIC, this));
                    }
                    ah0.v.V(new p0(this, baseFinderFeedTransformFinderObj, finderProfileAllLayoutUIC));
                }
                return baseFinderFeedTransformFinderObj;
            }

            @Override // com.tencent.mm.plugin.finder.feed.model.internal.DataStore
            public void setTAG(String str) {
                kotlin.jvm.internal.o.g(str, "<set-?>");
                this.f116508d = str;
            }
        };
    }

    public static final void B3(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC, int i16) {
        Activity context = finderProfileAllLayoutUIC.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderProfileTabUIC finderProfileTabUIC = (FinderProfileTabUIC) zVar.a((AppCompatActivity) context).e(FinderProfileTabUIC.class);
        if (finderProfileTabUIC != null) {
            int i17 = 0;
            for (Object obj : finderProfileTabUIC.M3()) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                if (((FinderHomeTabFragment) obj).f121580p == i16) {
                    x1 x1VarC3 = finderProfileAllLayoutUIC.C3();
                    if (x1VarC3 != null) {
                        WxRecyclerView recyclerView = x1VarC3.getRecyclerView();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(0);
                        Collections.reverse(arrayList);
                        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileAllUIC", "scrollToTop", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                        recyclerView.b1(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileAllUIC", "scrollToTop", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
                    }
                    FinderTabUIC.h4(finderProfileTabUIC, i17, false, 2, null);
                }
                i17 = i18;
            }
        }
    }

    public final x1 C3() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(FinderProfileTabUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        FinderHomeTabFragment finderHomeTabFragmentR4 = ((FinderProfileTabUIC) c1VarA).r4(FinderProfileAllFragment.class);
        if (finderHomeTabFragmentR4 == null) {
            return null;
        }
        return (x1) d05.z.f207384a.b(finderHomeTabFragmentR4).e(x1.class);
    }

    public final void D3(kj2.b bVar, f61 f61Var, List list, List list2) {
        boolean z16;
        if (f61Var == null || !(z16 = f61Var.f398817d)) {
            list.addAll(list2);
            return;
        }
        bVar.f290576n = z16;
        bVar.f290578p = f61Var.f398818e;
        bVar.f290579q = f61Var.f398819f;
        bVar.f290577o = false;
        bVar.f290580r = new q0(this, list2);
    }

    public final boolean E3(d61 d61Var, int i16) {
        return d61Var.f397164w == 1 && i16 < d61Var.f397153i;
    }

    public final int F3(Class itemClazz) {
        kotlin.jvm.internal.o.g(itemClazz, "itemClazz");
        if (kotlin.jvm.internal.o.b(itemClazz, kj2.b.class) ? true : kotlin.jvm.internal.o.b(itemClazz, kj2.a.class) ? true : kotlin.jvm.internal.o.b(itemClazz, sf2.c4.class) ? true : kotlin.jvm.internal.o.b(itemClazz, sf2.e5.class) ? true : kotlin.jvm.internal.o.b(itemClazz, com.tencent.mm.plugin.finder.playlist.e.class) ? true : kotlin.jvm.internal.o.b(itemClazz, nj2.c.class) ? true : kotlin.jvm.internal.o.b(itemClazz, sf2.o0.class) ? true : kotlin.jvm.internal.o.b(itemClazz, sf2.m0.class)) {
            return 1;
        }
        if (!(kotlin.jvm.internal.o.b(itemClazz, c42.a.class) ? true : kotlin.jvm.internal.o.b(itemClazz, sf2.d4.class) ? true : kotlin.jvm.internal.o.b(itemClazz, sf2.d5.class))) {
            if (kotlin.jvm.internal.o.b(itemClazz, qi2.m.class)) {
                return 1;
            }
            if (!kotlin.jvm.internal.o.b(itemClazz, kj2.c.class)) {
                return 3;
            }
        }
        return 2;
    }

    public final ArrayList G3() {
        return this.f116504r.getDataList();
    }

    public final long I3() {
        rg2 rg2Var = (rg2) ((oh5.n) this.f116494e).getValue();
        return rg2Var != null ? rg2Var.getLong(1) : ((Number) ((oh5.n) this.f116500n).getValue()).longValue();
    }

    public final il J3() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(FinderProfileTabUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        FinderHomeTabFragment finderHomeTabFragmentR4 = ((FinderProfileTabUIC) c1VarA).r4(FinderProfileAllFragment.class);
        if (finderHomeTabFragmentR4 != null) {
            return (il) d05.z.f207384a.b(finderHomeTabFragmentR4).a(il.class);
        }
        return null;
    }

    public final void K3(int i16, List list) {
        G3().addAll(list);
    }

    public final void L3(boolean z16) throws Resources.NotFoundException {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String str = ((FinderProfileTabUIC) zVar.a((AppCompatActivity) context).a(FinderProfileTabUIC.class)).B;
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderProfileTabUIC finderProfileTabUIC = (FinderProfileTabUIC) zVar2.a((AppCompatActivity) context2).a(FinderProfileTabUIC.class);
        List listT3 = finderProfileTabUIC.T3();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listT3, 10));
        Iterator it = listT3.iterator();
        while (true) {
            CharSequence charSequenceI = null;
            if (!it.hasNext()) {
                break;
            }
            po2.i iVar = (po2.i) it.next();
            po2.k kVar = iVar instanceof po2.k ? (po2.k) iVar : null;
            if (kVar != null) {
                charSequenceI = kVar.i(finderProfileTabUIC.getContext());
            }
            arrayList.add(charSequenceI);
        }
        String strE0 = ph5.n0.e0(arrayList, "#", null, null, 0, null, b1.f116614d, 30, null);
        Activity context3 = getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        d05.z zVar3 = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((gu) zVar3.a((AppCompatActivity) context3).a(gu.class)).C3("tab_location", str);
        Activity context4 = getContext();
        kotlin.jvm.internal.o.g(context4, "context");
        d05.z zVar4 = d05.z.f207384a;
        if (!(context4 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((gu) zVar4.a((AppCompatActivity) context4).a(gu.class)).C3("tab_list", strE0);
        if (z16) {
            x1 x1VarC3 = C3();
            if (x1VarC3 != null) {
                d6.handleLoadState$default(x1VarC3, FinderProfileFeedLoader.State.LOADING, null, 2, null);
                return;
            }
            return;
        }
        x1 x1VarC32 = C3();
        if (x1VarC32 != null) {
            d6.handleLoadState$default(x1VarC32, FinderProfileFeedLoader.State.LOADED, null, 2, null);
        }
    }

    public final void M3(c61 c61Var) throws Resources.NotFoundException {
        WxRecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        if (c61Var == null) {
            return;
        }
        this.f116505s = c61Var;
        L3(false);
        G3().clear();
        N3(c61Var);
        x1 x1VarC3 = C3();
        if (x1VarC3 != null && (recyclerView = x1VarC3.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        ah0.v.V(new r0(this));
        a20 a20Var = a20.f118939a;
        oh5.g gVar = a20.U8;
        ((o32.g) ((oh5.n) gVar).getValue()).j();
        if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() == 0) {
            return;
        }
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((FinderProfileTabUIC) zVar.a((AppCompatActivity) context).a(FinderProfileTabUIC.class)).getClass();
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderProfileTabUIC finderProfileTabUIC = (FinderProfileTabUIC) zVar.a((AppCompatActivity) context2).a(FinderProfileTabUIC.class);
        String string = getContext().getResources().getString(R.string.ey7);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        finderProfileTabUIC.getClass();
        finderProfileTabUIC.B = string;
        x1 x1VarC32 = C3();
        if (x1VarC32 != null) {
            d6.handleLoadState$default(x1VarC32, FinderProfileFeedLoader.State.LOADED, null, 2, null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:831:0x075b A[PHI: r1
  0x075b: PHI (r1v32 int) = (r1v30 int), (r1v38 int) binds: [B:829:0x0758, B:826:0x0751] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:835:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:847:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:858:0x07ee A[LOOP:18: B:856:0x07e8->B:858:0x07ee, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:861:0x0803  */
    /* JADX WARN: Removed duplicated region for block: B:865:0x0810  */
    /* JADX WARN: Type inference failed for: r1v34, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v35, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r3v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r45v0, types: [com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC, com.tencent.mm.ui.component.UIComponent, d05.e] */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v42, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v56, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v63, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object[], java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v60, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v69, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v75 */
    /* JADX WARN: Type inference failed for: r8v76 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N3(wq4.c61 r46) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3164
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.uic.FinderProfileAllLayoutUIC.N3(wq4.c61):void");
    }

    public final String getUsername() {
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((n2) zVar.a((AppCompatActivity) context).a(n2.class)).getUsername();
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f116495f.b();
        dead();
    }
}
