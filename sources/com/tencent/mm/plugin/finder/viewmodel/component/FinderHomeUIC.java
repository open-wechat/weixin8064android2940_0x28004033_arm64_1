package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.IntentFilter;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderTabSelectedEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.FinderHomeAffinityUI;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFollowTabFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderFriendTabFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderLbsSameCityTabFragment;
import com.tencent.mm.plugin.finder.ui.fragment.FinderMachineTabFragment;
import com.tencent.mm.plugin.finder.view.FinderViewPager;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONException;
import wq4.ak2;
import wq4.lk2;
import wq4.y04;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u0003\u001a\u00020\u0002R'\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0004j\b\u0012\u0004\u0012\u00020\u0002`\u00058\u0006\u00a2\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC;", "Lcom/tencent/mm/ui/component/UIComponent;", "Lcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;", "getActiveFragment", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "fragments", "Ljava/util/ArrayList;", "F3", "()Ljava/util/ArrayList;", "Landroidx/appcompat/app/AppCompatActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderHomeUIC extends UIComponent {

    /* renamed from: d */
    public boolean f125534d;

    /* renamed from: e */
    public boolean f125535e;

    /* renamed from: f */
    public boolean f125536f;
    private final ArrayList<FinderHomeTabFragment> fragments;

    /* renamed from: g */
    public boolean f125537g;

    /* renamed from: h */
    public final oh5.g f125538h;

    /* renamed from: i */
    public final List f125539i;

    /* renamed from: m */
    public final to2.l0 f125540m;

    /* renamed from: n */
    public final CopyOnWriteArraySet f125541n;

    /* renamed from: o */
    public final hl f125542o;

    /* renamed from: p */
    public final IListener f125543p;

    /* renamed from: q */
    public final wi2.m f125544q;

    /* renamed from: r */
    public com.tencent.mm.plugin.finder.extension.reddot.ra f125545r;

    /* renamed from: s */
    public boolean f125546s;

    /* renamed from: t */
    public boolean f125547t;

    /* renamed from: u */
    public final l44.g0 f125548u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderHomeUIC(AppCompatActivity activity) {
        Object objM311constructorimpl;
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125538h = oh5.h.a(new rl(this));
        k12.b bVar = k12.b.f285577e;
        ak2 ak2Var = (ak2) bVar.u1().d().getCustom(26);
        List list = ak2Var != null ? ak2Var.getList(1) : null;
        this.f125539i = list == null ? ph5.p0.f327427d : list;
        d05.u uVar = d05.u.f207372a;
        androidx.lifecycle.c1 c1VarA = uVar.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f125540m = (to2.l0) c1VarA;
        ArrayList<FinderHomeTabFragment> arrayListD = ph5.c0.d(new FinderFollowTabFragment(), new FinderFriendTabFragment(), new FinderMachineTabFragment());
        ak2 ak2Var2 = (ak2) bVar.u1().d().getCustom(26);
        androidx.lifecycle.c1 c1VarA2 = uVar.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        to2.l0 l0Var = (to2.l0) c1VarA2;
        int iD3 = -1;
        try {
            Result.Companion companion = Result.INSTANCE;
            iD3 = D3();
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf(iD3 == 35));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Boolean bool = (Boolean) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        boolean zBooleanValue2 = ((Boolean) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.L).getValue()).p()).booleanValue();
        boolean z16 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LBS_SAMECITY_SWITCH_CONFIG_INT_SYNC, 0) == 1;
        boolean z17 = zBooleanValue2 && z16;
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        if (zIsTeenMode) {
            if (zBooleanValue) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.TlTabStateVM", "[forceResetLastTabType] toTabType=4 isEnableStoreLastTabType=" + l0Var.f366283r, null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LAST_TAB_TYPE_INT_SYNC, 4);
            }
        } else if (zBooleanValue || z17) {
            arrayListD.add(1, new FinderLbsSameCityTabFragment());
        }
        StringBuilder sb6 = new StringBuilder("close_recommend=");
        sb6.append(ak2Var2 != null ? Integer.valueOf(ak2Var2.getInteger(0)) : null);
        sb6.append(" tab_type_to_close=");
        sb6.append(ak2Var2 != null ? ak2Var2.getList(1) : null);
        sb6.append(" follow_tab_style=");
        sb6.append(ak2Var2 != null ? Integer.valueOf(ak2Var2.getInteger(2)) : null);
        sb6.append(" enterType=");
        sb6.append(iD3);
        sb6.append(" forceJumpSameCityTab=");
        sb6.append(zBooleanValue);
        sb6.append(" switchOn=");
        sb6.append(zBooleanValue2);
        sb6.append(" configSwitchOn=");
        sb6.append(z16);
        sb6.append(" teenMode=");
        sb6.append(zIsTeenMode);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", sb6.toString(), null);
        ah0.v.a0(arrayListD, new il(this));
        this.fragments = arrayListD;
        this.f125541n = new CopyOnWriteArraySet();
        this.f125542o = new hl(activity, this, arrayListD);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125543p = new IListener<FinderTabSelectedEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC$eventListener$1
            {
                this.__eventId = -1371931232;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderTabSelectedEvent event = (FinderTabSelectedEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.id idVar = event.f51675g;
                if (idVar == null) {
                    return true;
                }
                int i16 = idVar.f213142a;
                Bundle bundle = new Bundle();
                if (idVar.f213143b) {
                    bundle.putInt("ForceScrollPosition", idVar.f213144c);
                }
                if (idVar.f213145d) {
                    bundle.putLong("KeepFeedAfterRefresh", idVar.f213146e);
                }
                this.f125549d.Q3(i16, bundle);
                return true;
            }
        };
        this.f125544q = new wi2.m(this);
        this.f125547t = true;
        this.f125548u = new pl(this);
    }

    public final void B3() {
        if (M3()) {
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        x90 x90Var = (x90) d05.z.f207384a.a(activity).a(x90.class);
        x90Var.f128274f = this.fragments;
        x90Var.B3();
    }

    public final int C3() {
        if (this.f125546s) {
            return getActiveFragment().f121580p;
        }
        if (!(getIntent().getBooleanExtra("KEY_FINDER_JUMP_FOLLOW_TAB", false) || getIntent().getBooleanExtra("KEY_FINDER_JUMP_FRIEND_TAB", false) || getIntent().getBooleanExtra("KEY_FINDER_JUMP_HOT_TAB", false))) {
            return ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).E3();
        }
        boolean booleanExtra = getIntent().getBooleanExtra("KEY_FINDER_JUMP_FOLLOW_TAB", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("KEY_FINDER_JUMP_FRIEND_TAB", false);
        boolean booleanExtra3 = getIntent().getBooleanExtra("KEY_FINDER_JUMP_HOT_TAB", false);
        if (booleanExtra) {
            return 3;
        }
        if (booleanExtra2) {
            return 1;
        }
        return booleanExtra3 ? 4 : -1;
    }

    public final int D3() {
        if (getActivity().getIntent().getBooleanExtra("KEY_FINDER_JUMP_FOLLOW_TAB", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", "getEnterTabType KEY_FINDER_JUMP_FOLLOW_TAB", null);
            return 3;
        }
        if (getActivity().getIntent().getBooleanExtra("KEY_FINDER_JUMP_FRIEND_TAB", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", "getEnterTabType KEY_FINDER_JUMP_FRIEND_TAB", null);
            return 1;
        }
        if (!getActivity().getIntent().getBooleanExtra("KEY_FINDER_JUMP_HOT_TAB", false)) {
            return this.f125540m.E3();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", "getEnterTabType KEY_FINDER_JUMP_HOT_TAB", null);
        return 4;
    }

    public final FinderHomeTabFragment E3(int i16) {
        Iterator<FinderHomeTabFragment> it = this.fragments.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            if (it.next().f121580p == i16) {
                break;
            }
            i17++;
        }
        if (i17 >= 0) {
            return this.fragments.get(i17);
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.HomeUIC", "[getFragmentByTabType] type=" + i16 + " is invalid.", null);
        return null;
    }

    /* renamed from: F3, reason: from getter */
    public final ArrayList getFragments() {
        return this.fragments;
    }

    public final int G3(int i16) {
        Iterator<FinderHomeTabFragment> it = this.fragments.iterator();
        int i17 = 0;
        while (true) {
            if (!it.hasNext()) {
                i17 = -1;
                break;
            }
            if (it.next().f121580p == i16) {
                break;
            }
            i17++;
        }
        if (i17 >= 0) {
            return i17;
        }
        com.tencent.mm.sdk.platformtools.m2.e("Finder.HomeUIC", "[getIndex] type=" + i16 + " is invalid.", null);
        ak2 ak2Var = (ak2) k12.b.f285577e.u1().d().getCustom(26);
        return (ak2Var == null || ak2Var.getInteger(0) != 1) ? 0 : 1;
    }

    public final y32.q I3() {
        return (y32.q) this.f125538h.getValue();
    }

    public final void J3() {
        if (getActivity() instanceof FinderHomeUI) {
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.E5).getValue()).p()).intValue() == 1 && !this.f125537g) {
                this.f125537g = true;
                ah0.v.T(0L, new jl(this));
            }
        }
    }

    public final boolean K3(int i16) {
        String string;
        ad0.h hVar;
        byte[] bArr;
        if (i16 != 4) {
            return false;
        }
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        y04 y04VarA = ap.n0.a((ap.i) mVarC, j42.y.b(i16));
        if (y04VarA == null || (string = y04VarA.getString(0)) == null) {
            return false;
        }
        eo5.p pVar = eo5.p.f222559a;
        List listB = com.tencent.mm.sdk.platformtools.f2.b(new String[]{string});
        FinderObject finderObject = null;
        ArrayList arrayListB = ((ArrayList) listB).isEmpty() ? null : pVar.b(listB, (rj.l) ((oh5.n) eo5.p.f222569k).getValue(), new eo5.l(listB));
        if (arrayListB == null || (hVar = (ad0.h) ph5.n0.X(arrayListB)) == null || (bArr = hVar.f2497b) == null) {
            return false;
        }
        FinderObject finderObject2 = new FinderObject();
        try {
            finderObject2.parseFrom(bArr);
            finderObject = finderObject2;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
        }
        if (finderObject == null) {
            return false;
        }
        FinderItem finderItemA = FinderItem.Companion.a(finderObject, j42.y.d(i16));
        if (!finderItemA.isUrlValid()) {
            return false;
        }
        List list = this.f125540m.A3(i16).f366220c;
        BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(finderItemA);
        baseFinderFeedP.h1(true);
        list.add(0, baseFinderFeedP);
        return true;
    }

    public final boolean L3() {
        BaseFinderFeed baseFinderFeedA3 = ((to2.r0) d05.u.f207372a.e(dz0.w6.class).a(to2.r0.class)).A3(0, j42.y.b(4));
        if (baseFinderFeedA3 == null || !baseFinderFeedA3.getFeedObject().isUrlValid()) {
            return false;
        }
        List list = this.f125540m.A3(4).f366220c;
        BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(baseFinderFeedA3.getFeedObject());
        baseFinderFeedP.I1(true);
        list.add(0, baseFinderFeedP);
        return true;
    }

    public final boolean M3() {
        FinderHomeTabFragment finderHomeTabFragmentE3 = E3(this.f125540m.f366278m);
        StringBuilder sb6 = new StringBuilder("fragment=");
        sb6.append(finderHomeTabFragmentE3 != null ? finderHomeTabFragmentE3.getClass().getName() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", sb6.toString(), null);
        return (finderHomeTabFragmentE3 instanceof FinderFollowTabFragment) && ((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.L().p()).intValue() == 1;
    }

    public final void N3() {
        RecyclerView recyclerView;
        int i16 = this.f125540m.f366278m;
        if (i16 == 1) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
            WeakReference weakReference = yc2.h0.f433913i.f433940a0;
            recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            yc2.u1 u1Var = yc2.u1.f434585e;
            yc2.m1 m1Var = yc2.m1.f434097d;
            pp2.qa.K3(qaVar, recyclerView, u1Var, "temp_9", yc2.w.f434643e, 0, 0L, 0, 112, null);
            return;
        }
        if (i16 != 3) {
            if (i16 != 4) {
                return;
            }
            bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa qaVar2 = (pp2.qa) mVarC2;
            ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
            WeakReference weakReference2 = yc2.h0.f433913i.f433940a0;
            pp2.qa.K3(qaVar2, weakReference2 != null ? (RecyclerView) weakReference2.get() : null, yc2.u1.f434587g, "20", yc2.w.f434643e, 0, 0L, 0, 112, null);
            return;
        }
        bv4.m mVarC3 = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        pp2.qa qaVar3 = (pp2.qa) mVarC3;
        ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
        WeakReference weakReference3 = yc2.h0.f433913i.f433940a0;
        recyclerView = weakReference3 != null ? (RecyclerView) weakReference3.get() : null;
        yc2.u1 u1Var2 = yc2.u1.f434585e;
        yc2.m1 m1Var2 = yc2.m1.f434097d;
        pp2.qa.K3(qaVar3, recyclerView, u1Var2, "temp_1", yc2.w.f434643e, 0, 0L, 0, 112, null);
    }

    public final void O3() {
        to2.g0 g0VarA3 = ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).A3(4);
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119214s5).getValue()).p()).intValue() == 1 && g0VarA3.f366228k) {
            g0VarA3.f366228k = false;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", "[resetAppPushFlag] stateCache=" + g0VarA3.hashCode() + " reset isAtAppPush", null);
        }
    }

    public final void P3(int i16) {
        int iG3 = G3(i16);
        boolean z16 = false;
        if (iG3 >= 0 && iG3 < this.fragments.size()) {
            z16 = true;
        }
        if (z16) {
            to2.l0 l0Var = this.f125540m;
            l0Var.f366281p = (1 << iG3) | l0Var.f366281p;
        }
    }

    public final void Q3(int i16, Bundle bundle) {
        int iG3 = G3(i16);
        boolean z16 = false;
        if (iG3 >= 0 && iG3 < this.fragments.size()) {
            z16 = true;
        }
        if (z16) {
            if (bundle != null) {
                this.fragments.get(iG3).f121583s = bundle;
            }
            to2.l0 l0Var = this.f125540m;
            l0Var.f366278m = i16;
            l0Var.f366279n = i16;
            I3().f429283b.setCurrentItem(iG3);
            l0Var.f366280o = (1 << iG3) | l0Var.f366280o;
        }
        StringBuilder sb6 = new StringBuilder("setCurrentTabType type=");
        sb6.append(i16);
        sb6.append(",source=");
        sb6.append(bundle != null ? Integer.valueOf(bundle.getInt("Source")) : null);
        sb6.append(",target index=");
        sb6.append(iG3);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", sb6.toString(), null);
    }

    public final void R3(int i16, boolean z16, Bundle bundle) {
        int iG3 = G3(i16);
        boolean z17 = false;
        if (iG3 >= 0 && iG3 < this.fragments.size()) {
            z17 = true;
        }
        if (z17) {
            if (bundle != null) {
                this.fragments.get(iG3).f121583s = bundle;
            }
            to2.l0 l0Var = this.f125540m;
            l0Var.f366278m = i16;
            l0Var.f366279n = i16;
            I3().f429283b.setCurrentItem(iG3, z16);
            l0Var.f366280o |= 1 << iG3;
        }
    }

    public final FinderHomeTabFragment getActiveFragment() {
        FinderViewPager viewPager = I3().f429283b;
        kotlin.jvm.internal.o.f(viewPager, "viewPager");
        FinderHomeTabFragment finderHomeTabFragment = this.fragments.get(viewPager.getCurrentItem());
        kotlin.jvm.internal.o.f(finderHomeTabFragment, "get(...)");
        return finderHomeTabFragment;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.ak_;
    }

    /* JADX WARN: Removed duplicated region for block: B:171:0x00ca  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r37) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 1222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) throws JSONException {
        lk2 lk2Var;
        super.onCreateAfter(bundle);
        if (getIntent().getBooleanExtra("KEY_POST_DIRECTLY_FROM_SNS", false) || getIntent().getBooleanExtra("KEY_FROM_SHARE_REL", false)) {
            String stringExtra = getIntent().getStringExtra("key_context_id");
            com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a.d(stringExtra == null ? "" : stringExtra, (12 & 2) != 0 ? 0 : 1, (12 & 4) == 0 ? getIntent().getIntExtra("key_auto_trigger_type", 0) : 0, (12 & 8) != 0 ? new pp2.h9(null, 0, false, null, 0, null, null, 127, null) : null);
        }
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = this.f125545r;
        if (raVarI0 == null) {
            raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("FinderEntrance");
        }
        this.f125545r = raVarI0;
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().n(getIntent().getIntExtra("FROM_SCENE_KEY", 2), (getIntent().getFlags() & 1048576) > 0);
        String stringExtra2 = getIntent().getStringExtra("KEY_TASK_ID");
        if (!(stringExtra2 == null || stringExtra2.length() == 0)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23669, stringExtra2, "finder_home_ui_create_after", Long.valueOf(System.currentTimeMillis()), "", 1, 1);
        }
        b32.m1 m1Var = new b32.m1(null, null, null, null, null, 31, null);
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = this.f125545r;
        String str = raVar != null ? raVar.field_tipsId : null;
        m1Var.f11576a = str != null ? str : "";
        if (raVar != null && (lk2Var = raVar.field_ctrInfo) != null) {
            m1Var.f11577b.add(lk2Var);
        }
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.H2).getValue()).p()).intValue() == 1) {
            k42.i0 i0Var = ((dz0.w6) bv4.n0.c(dz0.w6.class)).N;
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            i0Var.f(289389565, 7, jzVar != null ? jzVar.J3() : null, m1Var);
        } else {
            k42.i0 i0Var2 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).N;
            Activity context2 = getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            i0Var2.f(289389053, 7, jzVar2 != null ? jzVar2.J3() : null, m1Var);
        }
        if (kotlin.jvm.internal.o.b(getActivity().getIntent().getStringExtra("KEY_FROM_PATH"), "FinderEntrance")) {
            to2.o1 o1Var = (to2.o1) d05.u.f207372a.e(dz0.w6.class).a(to2.o1.class);
            if (o1Var.f366320h) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotSessionVM", "[clickFinderEntrance] isClickedFinderEntrance=" + o1Var.f366321i + ",inFinder=" + o1Var.f366322m + ",pendingRedDotSessionEx=" + o1Var.f366317e, null);
                if (o1Var.f366322m) {
                    o1Var.f366317e = null;
                }
                o1Var.f366321i = true;
                o1Var.f366322m = true;
                o1Var.J3(null);
                o1Var.G3(2);
                o1Var.F3(o1Var.C3(2));
                o1Var.A3().f366357k = System.currentTimeMillis();
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        O3();
        to2.l0 l0Var = this.f125540m;
        int i16 = l0Var.f366278m;
        if (i16 == 1) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.u1 u1Var = yc2.u1.f434585e;
            yc2.m1 m1Var = yc2.m1.f434097d;
            pp2.qa.K3(qaVar, null, u1Var, "temp_9", yc2.w.f434647i, 0, 0L, 0, 112, null);
        } else if (i16 == 3) {
            bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa qaVar2 = (pp2.qa) mVarC2;
            yc2.u1 u1Var2 = yc2.u1.f434585e;
            yc2.m1 m1Var2 = yc2.m1.f434097d;
            pp2.qa.K3(qaVar2, null, u1Var2, "temp_1", yc2.w.f434647i, 0, 0L, 0, 112, null);
        }
        if ((!this.f125535e || getActiveFragment().f121580p != 4) && !this.f125536f) {
            l0Var.K3(getActiveFragment().f121580p, to2.h0.f366240d);
        }
        if (this.f125535e) {
            l0Var.A3(4).a(to2.i0.f366251d);
        }
        this.f125543p.dead();
        sf2.c3.f355288d.l();
        ((to2.g1) d05.u.f207372a.e(dz0.w6.class).a(to2.g1.class)).f366231e.clear();
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().n0();
        if (!fk2.t0.f230628a.a()) {
            fk2.t0.f230629b = false;
            fk2.t0.f230630c = true;
            fk2.t0.f230631d = 0;
            fk2.t0.f230632e = 0;
            fk2.t0.f230633f.clear();
            fk2.t0.f230634g.clear();
        }
        ((l44.a0) bv4.n0.c(l44.a0.class)).Bc(this.f125548u);
        ah0.v.J(null, nl.f127206d);
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onFinished() {
        super.onFinished();
        boolean zB = kotlin.jvm.internal.o.b(getActivity().getIntent().getStringExtra("KEY_FROM_PATH"), "FinderEntrance");
        d05.u uVar = d05.u.f207372a;
        if (zB) {
            to2.o1 o1Var = (to2.o1) uVar.e(dz0.w6.class).a(to2.o1.class);
            if (o1Var.f366320h) {
                o1Var.f366322m = false;
                to2.r2 r2VarA3 = o1Var.A3();
                r2VarA3.f366347a.set(4, Integer.valueOf((int) ((System.currentTimeMillis() - r2VarA3.f366357k) / 1000)));
                o1Var.F3(o1Var.C3(3));
            }
        }
        to2.h hVar = (to2.h) uVar.e(dz0.w6.class).a(to2.h.class);
        if (hVar.f366237f != 0) {
            hVar.A3();
        }
        O3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        to2.l0 l0Var = this.f125540m;
        int i16 = l0Var.f366278m;
        if (i16 == 1) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
            WeakReference weakReference = yc2.h0.f433913i.f433940a0;
            RecyclerView recyclerView = weakReference != null ? (RecyclerView) weakReference.get() : null;
            yc2.u1 u1Var = yc2.u1.f434585e;
            yc2.m1 m1Var = yc2.m1.f434097d;
            pp2.qa.K3(qaVar, recyclerView, u1Var, "temp_9", yc2.w.f434644f, 0, 0L, 0, 112, null);
        } else if (i16 == 3) {
            bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa qaVar2 = (pp2.qa) mVarC2;
            ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
            WeakReference weakReference2 = yc2.h0.f433913i.f433940a0;
            RecyclerView recyclerView2 = weakReference2 != null ? (RecyclerView) weakReference2.get() : null;
            yc2.u1 u1Var2 = yc2.u1.f434585e;
            yc2.m1 m1Var2 = yc2.m1.f434097d;
            pp2.qa.K3(qaVar2, recyclerView2, u1Var2, "temp_1", yc2.w.f434644f, 0, 0L, 0, 112, null);
        } else if (i16 == 4) {
            bv4.m mVarC3 = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            pp2.qa qaVar3 = (pp2.qa) mVarC3;
            ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).getClass();
            WeakReference weakReference3 = yc2.h0.f433913i.f433940a0;
            pp2.qa.K3(qaVar3, weakReference3 != null ? (RecyclerView) weakReference3.get() : null, yc2.u1.f434587g, "20", yc2.w.f434644f, 0, 0L, 0, 112, null);
        }
        fk2.t0 t0Var = fk2.t0.f230628a;
        Activity context = getContext();
        int i17 = l0Var.f366278m;
        kotlin.jvm.internal.o.g(context, "context");
        if (t0Var.a()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onLeavePage] tabType:" + i17, null);
        fk2.t0.f230632e = i17;
        fk2.t0.f230629b = false;
        t0Var.h(i17, 2, false);
        t0Var.g(context, i17, new oh5.l(2, 1), true);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        boolean z16 = this.f125547t;
        to2.l0 l0Var = this.f125540m;
        if (z16) {
            fk2.p1 p1Var = fk2.p1.f230543a;
            int i16 = l0Var.f366278m;
            FinderViewPager viewPager = I3().f429283b;
            kotlin.jvm.internal.o.f(viewPager, "viewPager");
            viewPager.post(new fk2.o1(i16));
            this.f125547t = false;
        }
        com.tencent.mm.sdk.platformtools.w4.t(com.tencent.mm.sdk.platformtools.a3.f181960a);
        new IntentFilter().addAction("android.net.conn.CONNECTIVITY_CHANGE");
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).da()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeUIC", "onResume: isTeenModeAndViewNothing finish, isMultiTaskOpen = " + (getActivity() instanceof FinderHomeAffinityUI), null);
            if (getActivity() instanceof FinderHomeAffinityUI) {
                getActivity().finishAndRemoveTask();
            } else {
                getActivity().finish();
            }
        }
        if (((Number) x52.nl.f420402a.e().p()).intValue() == 1) {
            I3().f429283b.post(new ql(this));
        } else {
            N3();
        }
        fk2.t0 t0Var = fk2.t0.f230628a;
        Activity context = getContext();
        int i17 = l0Var.f366278m;
        kotlin.jvm.internal.o.g(context, "context");
        if (!t0Var.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionReporter", "[onEnterPage] tabType:" + i17, null);
            fk2.t0.f230631d = i17;
            fk2.t0.f230632e = i17;
            fk2.t0.f230629b = true;
            t0Var.h(i17, 1, false);
            t0Var.g(context, i17, new oh5.l(1, 0), false);
        }
        if (this.f125534d && ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).aa()) {
            FinderHomeTabFragment fragment = getActiveFragment();
            kotlin.jvm.internal.o.g(fragment, "fragment");
            d05.z zVar = d05.z.f207384a;
            u70 u70Var = (u70) zVar.b(fragment).e(u70.class);
            if (u70Var != null) {
                com.tencent.mm.plugin.finder.feed.or orVar = u70Var.f127987e;
                if (orVar == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                com.tencent.mm.plugin.finder.feed.or.i(orVar, 150L, false, false, null, 12, null);
            }
            k80 k80Var = (k80) zVar.b(fragment).e(k80.class);
            if (k80Var != null) {
                com.tencent.mm.plugin.finder.feed.ua uaVar = k80Var.f126885f;
                if (uaVar == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                uaVar.f101166n.postDelayed(new com.tencent.mm.plugin.finder.feed.na(uaVar, false), 150L);
            }
        }
        this.f125534d = false;
        d05.e.launch$default(this, null, null, new ol(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (getActivity().isFinishing()) {
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().K0(getActivity());
        }
        if (getActiveFragment().getLifecycle().b().a(androidx.lifecycle.n.CREATED)) {
            boolean z16 = this.f125535e;
            to2.l0 l0Var = this.f125540m;
            if (!z16 || getActiveFragment().f121580p != 4) {
                l0Var.G3(getActiveFragment().f121580p);
                return;
            }
            to2.g0 g0VarA3 = l0Var.A3(getActiveFragment().f121580p);
            g0VarA3.a(to2.i0.f366255h);
            g0VarA3.f366226i = System.currentTimeMillis();
        }
    }
}
