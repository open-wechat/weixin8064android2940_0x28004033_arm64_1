package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderNextTabPreloadEvent;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.wcdb.FileUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.ms0;
import wq4.zc2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class u70 extends UIComponent implements b32.o1, com.tencent.mm.modelbase.u0 {

    /* renamed from: m */
    public static boolean f127985m;

    /* renamed from: d */
    public com.tencent.mm.plugin.finder.feed.nr f127986d;

    /* renamed from: e */
    public com.tencent.mm.plugin.finder.feed.or f127987e;

    /* renamed from: f */
    public final to2.l0 f127988f;

    /* renamed from: g */
    public final oh5.g f127989g;

    /* renamed from: h */
    public boolean f127990h;

    /* renamed from: i */
    public int f127991i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u70(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f127988f = (to2.l0) c1VarA;
        this.f127989g = oh5.h.a(new t70(this));
        this.f127991i = -1;
    }

    public final void B3(Intent intent) {
        FinderImgFeedMusicTag finderImgFeedMusicTag;
        uf2.h player;
        if (getIsUserVisibleFocused()) {
            com.tencent.mm.plugin.finder.feed.or orVar = this.f127987e;
            if (orVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView recyclerView = ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView();
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof LinearLayoutManager) {
                androidx.recyclerview.widget.h3 h3VarO0 = recyclerView.o0(((LinearLayoutManager) layoutManager).w());
                c75.s0 s0Var = h3VarO0 instanceof c75.s0 ? (c75.s0) h3VarO0 : null;
                long longExtra = intent != null ? intent.getLongExtra("KEY_VIDEO_START_PLAY_TIME_MS", -1L) : -1L;
                long longExtra2 = intent != null ? intent.getLongExtra("KEY_CACHE_OBJECT_ID", -1L) : -1L;
                if (!(s0Var != null && s0Var.getItemViewType() == 4)) {
                    if (s0Var != null && s0Var.getItemViewType() == 2) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineUIC", "[checkSeek] photo feedId=" + ah0.v.t(longExtra2) + " seekTime=" + longExtra, null);
                        if (longExtra <= 0 || (finderImgFeedMusicTag = (FinderImgFeedMusicTag) s0Var.n(R.id.agy)) == null || (player = finderImgFeedMusicTag.getPlayer()) == null) {
                            return;
                        }
                        player.seekTo(longExtra);
                        return;
                    }
                    return;
                }
                FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
                if (finderVideoLayout != null) {
                    float floatExtra = intent != null ? intent.getFloatExtra("KEY_VIDEO_PLAY_SPEED_RATIO", 1.0f) : 1.0f;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineUIC", "[checkSeek] video feedId=" + ah0.v.t(longExtra2) + " seekTime=" + longExtra + " speedRatio=" + floatExtra, null);
                    if (longExtra > 0) {
                        Object obj = s0Var.f20435i;
                        sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
                        if (r1Var != null) {
                            ((to2.i2) d05.u.f207372a.e(dz0.w6.class).a(to2.i2.class)).A3(r1Var.getItemId());
                            r1Var.f355561f = true;
                        }
                        FinderVideoLayout.Z(finderVideoLayout, longExtra, 3, floatExtra, false, null, 24, null);
                    }
                }
            }
        }
    }

    public final int C3() {
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.yx yxVar = nrVar instanceof com.tencent.mm.plugin.finder.feed.yx ? (com.tencent.mm.plugin.finder.feed.yx) nrVar : null;
        if (yxVar != null) {
            return yxVar.H0();
        }
        return 0;
    }

    public final FinderTimelineFeedLoader D3() {
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar == null) {
            return null;
        }
        if (nrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.yx yxVar = nrVar instanceof com.tencent.mm.plugin.finder.feed.yx ? (com.tencent.mm.plugin.finder.feed.yx) nrVar : null;
        if (yxVar != null) {
            return yxVar.C;
        }
        return null;
    }

    public final com.tencent.mm.plugin.finder.feed.nr E3() {
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar != null) {
            return nrVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    public final RecyclerView F3() {
        com.tencent.mm.plugin.finder.feed.or orVar = this.f127987e;
        if (orVar == null) {
            return null;
        }
        if (orVar != null) {
            return ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView();
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    public final int G3() {
        return ((Number) this.f127989g.getValue()).intValue();
    }

    public final xm2.j7 I3() {
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar != null) {
            return ((com.tencent.mm.plugin.finder.feed.yx) nrVar).F;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    public final boolean J3() {
        return this.f127986d != null;
    }

    public final void K3(String source) {
        FinderHomeTabFragment finderHomeTabFragment;
        com.tencent.mm.plugin.finder.feed.or orVar;
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.yx yxVar = (com.tencent.mm.plugin.finder.feed.yx) nrVar;
        com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, source + " init header view tabType " + yxVar.f105321p, null);
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() || (finderHomeTabFragment = yxVar.f105315h) == null || (orVar = yxVar.f105318m) == null || (recyclerView = ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView()) == null) {
            return;
        }
        ((l1) d05.z.f207384a.b(finderHomeTabFragment).a(l1.class)).E3(recyclerView, yxVar.f105323p1, yxVar);
    }

    public final void L3(boolean z16) {
        c75.s0 s0Var;
        FinderVideoLayout finderVideoLayout;
        com.tencent.mm.plugin.finder.feed.or orVar = this.f127987e;
        if (orVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager = ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView().getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        int iW = ((LinearLayoutManager) layoutManager).w();
        com.tencent.mm.plugin.finder.feed.or orVar2 = this.f127987e;
        if (orVar2 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        RecyclerView.LayoutManager layoutManager2 = ((com.tencent.mm.plugin.finder.feed.gz) orVar2).getRecyclerView().getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
        if (linearLayoutManager != null) {
            int i16 = !z16 ? 1 : 0;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC", "onActionbarClick", "(Z)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            linearLayoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC", "onActionbarClick", "(Z)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        if (iW <= -1) {
            com.tencent.mm.plugin.finder.feed.or orVar3 = this.f127987e;
            if (orVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            ((com.tencent.mm.plugin.finder.feed.gz) orVar3).getRecyclerView().post(new o70(linearLayoutManager, z16));
        }
        if (z16) {
            com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
            if (nrVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            sf2.j5 j5VarG0 = ((com.tencent.mm.plugin.finder.feed.yx) nrVar).G0();
            com.tencent.mm.plugin.finder.feed.or orVar4 = this.f127987e;
            if (orVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = ((com.tencent.mm.plugin.finder.feed.gz) orVar4).getRecyclerView().getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            if (wxRecyclerAdapter != null) {
                s0Var = (c75.s0) c75.n0.V(wxRecyclerAdapter, j5VarG0 != null ? j5VarG0.getItemId() : 0L, false, 2, null);
            } else {
                s0Var = null;
            }
            int maxPlayPercent = (s0Var == null || (finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k)) == null) ? 0 : finderVideoLayout.getMaxPlayPercent();
            fk2.v2 v2Var = fk2.v2.f230667a;
            int iG3 = G3();
            Activity context = getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            fk2.s2 s2VarC = v2Var.c(iG3);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RefreshReporter", "tab_" + iG3 + ",\u5f00\u59cb\u53cc\u51fb\u70b9\u51fb\u5237\u65b0\uff08\u5237\u65b0\u6b21\u6570\uff1a" + s2VarC.f230622c + "\uff09," + v2Var.b(j5VarG0) + '}', null);
            if (s2VarC.f230622c == 0) {
                s2VarC.a(iG3);
            }
            fk2.v2.f230669c = new fk2.r2(al2VarJ3, j5VarG0, maxPlayPercent, s2VarC.f230622c, fk2.t2.f230637f);
            s2VarC.f230621b = j5VarG0;
            s2VarC.f230620a = true;
            com.tencent.mm.plugin.finder.feed.or orVar5 = this.f127987e;
            if (orVar5 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            com.tencent.mm.plugin.finder.feed.or.i(orVar5, 150L, false, false, null, 12, null);
            if (((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.Z().p()).intValue() == 1) {
                AppCompatActivity context2 = getActivity();
                kotlin.jvm.internal.o.g(context2, "context");
                jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
                if (jzVar2 != null) {
                    ((fk2.f3) bv4.n0.c(fk2.f3.class)).Ba(jzVar2.J3(), 5, G3());
                }
            }
        } else if (((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.Z().p()).intValue() == 1) {
            AppCompatActivity context3 = getActivity();
            kotlin.jvm.internal.o.g(context3, "context");
            jz jzVar3 = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context3).a(jz.class) : null;
            if (jzVar3 != null) {
                bv4.m mVarC = bv4.n0.c(fk2.f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                ((fk2.f3) mVarC).Ba(jzVar3.J3(), 1, 0);
            }
        }
        com.tencent.mm.plugin.finder.feed.or orVar6 = this.f127987e;
        if (orVar6 == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        Fragment fragment = getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        int i17 = finderHomeTabFragment != null ? finderHomeTabFragment.f121580p : 0;
        boolean[] zArr = com.tencent.mm.plugin.finder.convert.ij.f98018e;
        if (zArr[i17 != 1 ? i17 != 3 ? (byte) 2 : (byte) 0 : (byte) 1]) {
            View viewFindViewById = ((com.tencent.mm.plugin.finder.feed.gz) orVar6).f100994f.findViewById(R.id.g3f);
            if (viewFindViewById != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedTipConvert$Companion", "changeToItemView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/FinderTimelineContract$ViewCallback;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderFeedTipConvert$Companion", "changeToItemView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/feed/FinderTimelineContract$ViewCallback;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            zArr[i17 != 1 ? i17 != 3 ? (char) 2 : (char) 0 : (char) 1] = false;
        }
    }

    @Override // b32.o1
    public void e1(ms0 cmdItem, int i16, int i17) {
        kotlin.jvm.internal.o.g(cmdItem, "cmdItem");
        if (cmdItem.getInteger(0) == 108) {
            com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
            if (nrVar != null) {
                ah0.v.J(null, new com.tencent.mm.plugin.finder.feed.nx((com.tencent.mm.plugin.finder.feed.yx) nrVar));
            } else {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b_a;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (getIsUserVisibleFocused() && -1 == i17 && i16 == 101) {
            B3(intent);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        if (isBelongFragment()) {
            com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
            if (nrVar != null) {
                return ((com.tencent.mm.plugin.finder.feed.yx) nrVar).O0();
            }
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.nr nrVar2 = this.f127986d;
        if (nrVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        if (((com.tencent.mm.plugin.finder.feed.yx) nrVar2).O0()) {
            return false;
        }
        getActivity().finish();
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 2) {
            com.tencent.mm.plugin.finder.feed.or orVar = this.f127987e;
            if (orVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView().getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            this.f127991i = linearLayoutManager != null ? linearLayoutManager.t() : -1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:550:0x08bf  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0902  */
    /* JADX WARN: Type inference failed for: r14v4, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34, types: [int] */
    /* JADX WARN: Type inference failed for: r9v43 */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r35) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 2696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.u70.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        sk2.u uVar;
        Bundle bundle2;
        if (!isBelongFragment()) {
            qo4.l1.c((MMActivity) getActivity());
        }
        Fragment fragment = getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        if (((finderHomeTabFragment == null || (bundle2 = finderHomeTabFragment.f121583s) == null || !bundle2.getBoolean("IsFirstEnterTab", false)) ? false : true) && getIntent().getBooleanExtra("KEY_ROUTE_TO_TOPIC", false)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineUIC", "[onCreateAfter] is go to topic, tabType=" + G3() + " isAutoRefresh=" + this.f127988f.F3(G3()), null);
            com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
            if (nrVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            ((com.tencent.mm.plugin.finder.feed.yx) nrVar).u0(true, true, 0L);
            to2.g0 g0VarA3 = ((to2.l0) d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class)).A3(G3());
            g0VarA3.f366225h = System.currentTimeMillis();
            g0VarA3.a(to2.i0.f366254g);
        }
        com.tencent.mm.plugin.finder.feed.nr nrVar2 = this.f127986d;
        if (nrVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        ym2.b0 b0Var = ((com.tencent.mm.plugin.finder.feed.yx) nrVar2).F.f424997n;
        if (b0Var != null) {
            StringBuilder sb6 = new StringBuilder();
            Fragment fragment2 = getFragment();
            sb6.append(fragment2 != null ? fragment2.getClass().getSimpleName() : null);
            sb6.append("#onViewFocused");
            ym2.b0.M(b0Var, sb6.toString(), true, false, 4, null);
        }
        Fragment fragment3 = getFragment();
        if (fragment3 != null && (uVar = (sk2.u) d05.z.f207384a.b(fragment3).e(sk2.u.class)) != null) {
            com.tencent.mm.plugin.finder.feed.or orVar = this.f127987e;
            if (orVar == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView recyclerView = ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView();
            com.tencent.mm.plugin.finder.feed.nr nrVar3 = this.f127986d;
            if (nrVar3 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            uVar.F3(recyclerView, ((com.tencent.mm.plugin.finder.feed.yx) nrVar3).C);
        }
        final AppCompatActivity activity = getActivity();
        new IListener<FinderNextTabPreloadEvent>(activity) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderTimelineUIC$onCreateAfter$3
            {
                this.__eventId = 1338237085;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderNextTabPreloadEvent event = (FinderNextTabPreloadEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                int i16 = event.f51659g.f214083a;
                u70 u70Var = this.f125661d;
                if (i16 != u70Var.G3()) {
                    return false;
                }
                ah0.v.V(new p70(u70Var));
                return false;
            }
        }.alive();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        if (isBelongFragment()) {
            return;
        }
        qo4.l1.e(getActivity());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineUIC", "onDestroy", null);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.i(104, this);
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.i(108, this);
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        ((com.tencent.mm.plugin.finder.feed.yx) nrVar).onDetach();
        rj.l lVar = sf2.f0.f355334a;
        sf2.f0.f355334a.clear();
        com.tencent.mm.plugin.finder.feed.or orVar = this.f127987e;
        if (orVar == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView().setAdapter(null);
        fk2.p1 p1Var = fk2.p1.f230543a;
        int iG3 = G3();
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        p1Var.x(iG3, jzVar != null ? jzVar.J3() : null);
        p1Var.v(-1);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        B3(intent);
        int intExtra = intent.getIntExtra("KEY_TARGET_TAB_TYPE", 0);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineUIC", "[onNewIntent] tabType:" + G3() + " targetTabType:" + intExtra, null);
        if (intExtra != G3()) {
            return;
        }
        String stringExtra = intent.getStringExtra("KEY_BY_PASS_INFO");
        intent.getIntExtra("KEY_BY_PASS_INFO_TYPE", 0);
        int intExtra2 = intent.getIntExtra("KEY_SOURCE_TYPE", 0);
        long longExtra = intent.getLongExtra("KEY_OBJECT_ID", 0L);
        String stringExtra2 = intent.getStringExtra("KEY_OBJECT_NONCE_ID");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        h32.c0 c0Var = ((com.tencent.mm.plugin.finder.feed.yx) nrVar).C.f101779f;
        if (stringExtra != null) {
            if (!(!(stringExtra.length() == 0))) {
                stringExtra = null;
            }
            if (stringExtra != null) {
                byte[] bytes = stringExtra.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                c0Var.f258710c = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
            }
        }
        c0Var.getClass();
        c0Var.f258713f = intExtra2;
        c0Var.f258711d = longExtra;
        c0Var.f258712e = stringExtra2;
        com.tencent.mm.plugin.finder.feed.nr nrVar2 = this.f127986d;
        if (nrVar2 != null) {
            com.tencent.mm.plugin.finder.feed.nr.p0(nrVar2, true, true, 0L, 4, null);
        } else {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() throws JSONException {
        String str;
        zc2 zc2Var;
        super.onPause();
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.yx yxVar = (com.tencent.mm.plugin.finder.feed.yx) nrVar;
        com.tencent.mm.plugin.finder.feed.qy qyVarJ0 = yxVar.J0();
        if (qyVarJ0.f()) {
            qyVarJ0.f103022i = qyVarJ0.d().A3();
            com.tencent.mm.sdk.platformtools.m2.j(qyVarJ0.f103019f, "onUIPause hasPermission=" + qyVarJ0.f103022i, null);
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        p1Var.c();
        yxVar.f105326r.getClass();
        yxVar.M.dead();
        if (yxVar.f105321p == 4 && ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ta()) {
            fk2.z1 z1Var = (fk2.z1) fk2.k2.f230404c.get(fk2.k2.f230402a.p(fk2.k2.f230403b));
            if (z1Var != null) {
                long j16 = z1Var.f230709a;
                if (j16 > 0) {
                    z1Var.f230710b = SystemClock.elapsedRealtime();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostReportLogic", "[setPostRecommendLeaveTime] startTime=" + j16 + " leaveTime=" + z1Var.f230710b, null);
                }
            }
        }
        p1Var.v(-1);
        fk2.t0 t0Var = fk2.t0.f230628a;
        Activity context = getContext();
        int iG3 = G3();
        int iC3 = C3();
        kotlin.jvm.internal.o.g(context, "context");
        if (!t0Var.a() && iG3 == fk2.t0.f230632e) {
            t0Var.f(context, iG3, iC3);
        }
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        int integer = jzVar != null ? jzVar.K3(G3()).getInteger(5) : 0;
        u1 u1VarA = u1.f127963d.a();
        u1VarA.a(integer, "FinderHomeTabPause");
        ArrayList arrayList = new ArrayList();
        Collection collectionValues = u1VarA.f127966a.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((r1) next).f127587b == integer) {
                arrayList2.add(next);
            }
        }
        arrayList.addAll(arrayList2);
        if (!arrayList.isEmpty()) {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                r1 r1Var = (r1) it5.next();
                if (r1Var.f127596k < r1Var.f127591f) {
                    JSONObject jSONObject = new JSONObject();
                    int i16 = r1Var.f127591f;
                    if (i16 == 0) {
                        str = "None";
                    } else if (i16 == 1) {
                        str = "Dispatched";
                    } else if (i16 == 2) {
                        str = "Consumed";
                    } else if (i16 == 3) {
                        str = "Focused";
                    } else if (i16 != 4) {
                        str = "Unknown#" + i16;
                    } else {
                        str = "UnFocused";
                    }
                    jSONObject.put("status", str);
                    jSONObject.put("dispatchFeed", r1Var.a());
                    r42.b bVar = r42.b.f341954a;
                    FinderObject finderObject = r1Var.f127586a;
                    long id6 = finderObject.getId();
                    int i17 = r1Var.f127587b;
                    zd2 object_extend = finderObject.getObject_extend();
                    long j17 = (object_extend == null || (zc2Var = (zc2) object_extend.getCustom(4)) == null) ? 0L : zc2Var.getLong(1);
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    r42.b.a(bVar, 6, id6, i17, j17, false, "feed-status", 0, 0, false, string, FileUtils.S_IRWXU, null);
                    r1Var.f127596k = r1Var.f127591f;
                }
            }
        }
        this.f127991i = -1;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.qy qyVarJ0 = ((com.tencent.mm.plugin.finder.feed.yx) nrVar).J0();
        qyVarJ0.getClass();
        if (qyVarJ0.f()) {
            String str = "onRequestPermissionsResult requestCode:" + i16 + " grantResults[0]:" + grantResults[0];
            String str2 = qyVarJ0.f103019f;
            com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
            if (i16 == 79) {
                int i17 = grantResults[0];
                if (i17 == 0) {
                    com.tencent.mm.plugin.finder.feed.or orVar = qyVarJ0.f103016c;
                    if (orVar != null) {
                        ((com.tencent.mm.plugin.finder.feed.gz) orVar).g().L(true);
                        return;
                    }
                    return;
                }
                if (i17 == -1) {
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LBS_SAMECITY_HAVE_DENIED_LOCATION_PERMISSION_BOOLEAN_SYNC, Boolean.TRUE);
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "onRequestPermissionsResult return for denied.", null);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "onRequestPermissionsResult return for " + grantResults[0] + '.', null);
                }
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        RecyclerView recyclerView;
        com.tencent.mm.plugin.finder.view.s4 s4VarB3;
        RecyclerView recyclerView2;
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.yx yxVar = (com.tencent.mm.plugin.finder.feed.yx) nrVar;
        com.tencent.mm.plugin.finder.feed.qy qyVarJ0 = yxVar.J0();
        if (qyVarJ0.f()) {
            com.tencent.mm.plugin.finder.feed.zx zxVarC = qyVarJ0.c();
            if (zxVarC.h()) {
                qyVarJ0.l(-4, zxVarC.i());
            } else if (!qyVarJ0.f103022i) {
                boolean zA3 = qyVarJ0.d().A3();
                String str = qyVarJ0.f103019f;
                if (zA3 && qyVarJ0.f103023j) {
                    qyVarJ0.f103023j = false;
                    com.tencent.mm.sdk.platformtools.m2.j(str, "onPermissionOk auto refresh", null);
                    com.tencent.mm.plugin.finder.feed.nr.p0(qyVarJ0.f103015b, true, true, 0L, 4, null);
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "onUIResume permissions=" + zA3, null);
            }
        }
        ah0.v.J(null, new com.tencent.mm.plugin.finder.feed.nx(yxVar));
        com.tencent.mm.plugin.finder.assist.m5.f96902a.a();
        StringBuilder sb6 = new StringBuilder("[onUIResume] tabType=");
        int i16 = yxVar.f105321p;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j(yxVar.T, sb6.toString(), null);
        int i17 = ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).Ta() ? 4 : 3;
        MMActivity mMActivity = yxVar.f105314g;
        if (i16 == i17) {
            long longExtra = mMActivity.getIntent().getLongExtra("key_finder_post_local_id", -1L);
            com.tencent.mm.plugin.finder.assist.i8 i8Var = com.tencent.mm.plugin.finder.assist.i8.f96776a;
            FinderTimelineFeedLoader finderTimelineFeedLoader = yxVar.C;
            i8Var.a(mMActivity, finderTimelineFeedLoader);
            if (longExtra != -1 && i16 == 4) {
                d05.z zVar = d05.z.f207384a;
                ((FinderPostRemindUIC) zVar.a(mMActivity).a(FinderPostRemindUIC.class)).onPostStart(longExtra);
                finderTimelineFeedLoader.f101790t = longExtra;
                com.tencent.mm.plugin.finder.feed.or orVar = yxVar.f105318m;
                if (orVar != null && (recyclerView2 = ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView()) != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(recyclerView2, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "onUIResume", "()V", "Undefined", "scrollToPosition", "(I)V");
                    recyclerView2.Z0(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(recyclerView2, "com/tencent/mm/plugin/finder/feed/FinderTimelinePresenter", "onUIResume", "()V", "Undefined", "scrollToPosition", "(I)V");
                }
                yxVar.f105335v1 = 0;
                finderTimelineFeedLoader.d();
                y7 y7Var = (y7) zVar.a(mMActivity).a(y7.class);
                com.tencent.mm.plugin.finder.view.s4 s4VarB32 = y7Var.B3();
                if ((s4VarB32 != null && s4VarB32.b()) && (s4VarB3 = y7Var.B3()) != null) {
                    s4VarB3.a();
                }
                ((z7) zVar.a(mMActivity).a(z7.class)).B3();
            }
        }
        if (i16 == 3) {
            Boolean boolValueOf = Boolean.valueOf(mMActivity.getIntent().getBooleanExtra("KEY_FINDER_JUMP_FOLLOW_TAB", false));
            if (!(boolValueOf.booleanValue() && yxVar.X)) {
                boolValueOf = null;
            }
            if (boolValueOf != null) {
                boolValueOf.booleanValue();
                yxVar.y0(null);
            }
        }
        com.tencent.mm.plugin.finder.feed.or orVar2 = yxVar.f105318m;
        if (orVar2 != null && (recyclerView = ((com.tencent.mm.plugin.finder.feed.gz) orVar2).getRecyclerView()) != null) {
            recyclerView.post(new com.tencent.mm.plugin.finder.feed.gx(yxVar));
        }
        yxVar.M.alive();
        if (f127985m && G3() == 3) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineUIC", "[onResume] shouldScrollToPostingItem", null);
            com.tencent.mm.plugin.finder.feed.or orVar3 = this.f127987e;
            if (orVar3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = ((com.tencent.mm.plugin.finder.feed.gz) orVar3).getRecyclerView().getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                ie0.a.d(linearLayoutManager2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC", "onResume", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                linearLayoutManager.P(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue());
                ie0.a.f(linearLayoutManager2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC", "onResume", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            }
            f127985m = false;
        }
        fk2.p1.f230543a.s(G3());
        fk2.t0 t0Var = fk2.t0.f230628a;
        Activity context = getContext();
        int iG3 = G3();
        int iC3 = C3();
        kotlin.jvm.internal.o.g(context, "context");
        if (!t0Var.a()) {
            if (iG3 == fk2.t0.f230632e && !fk2.t0.f230630c) {
                t0Var.e(context, iG3, iC3);
            }
            fk2.t0.f230630c = false;
        }
        if (this.f127991i >= 0) {
            com.tencent.mm.plugin.finder.feed.or orVar4 = this.f127987e;
            if (orVar4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager2 = ((com.tencent.mm.plugin.finder.feed.gz) orVar4).getRecyclerView().getLayoutManager();
            LinearLayoutManager linearLayoutManager3 = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
            if (linearLayoutManager3 != null) {
                int i18 = this.f127991i;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(0);
                arrayList3.add(Integer.valueOf(i18));
                Collections.reverse(arrayList3);
                LinearLayoutManager linearLayoutManager4 = linearLayoutManager3;
                ie0.a.d(linearLayoutManager4, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC", "onResume", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
                linearLayoutManager3.P(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue());
                ie0.a.f(linearLayoutManager4, "com/tencent/mm/plugin/finder/viewmodel/component/FinderTimelineUIC", "onResume", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            }
            this.f127991i = -1;
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineUIC", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (!getActivity().isFinishing()) {
            fk2.p1.f230543a.j(G3(), false);
            return;
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        int iG3 = G3();
        AppCompatActivity context = getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        p1Var.x(iG3, jzVar != null ? jzVar.J3() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:558:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:746:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x07c7  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onUserVisibleFocused() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.u70.onUserVisibleFocused():void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() {
        FinderHomeTabFragment finderHomeTabFragment;
        super.onUserVisibleUnFocused();
        boolean z16 = this.f127990h;
        d05.u uVar = d05.u.f207372a;
        if (z16 && G3() == 4) {
            to2.g0 g0VarA3 = ((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).A3(G3());
            g0VarA3.a(to2.i0.f366255h);
            g0VarA3.f366226i = System.currentTimeMillis();
        } else {
            ((to2.l0) uVar.e(dz0.w6.class).a(to2.l0.class)).G3(G3());
        }
        com.tencent.mm.plugin.finder.feed.nr nrVar = this.f127986d;
        if (nrVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.plugin.finder.feed.yx yxVar = (com.tencent.mm.plugin.finder.feed.yx) nrVar;
        com.tencent.mm.plugin.finder.feed.qy qyVarJ0 = yxVar.J0();
        if (qyVarJ0.f()) {
            qyVarJ0.f103024k = false;
            com.tencent.mm.sdk.platformtools.m2.j(qyVarJ0.f103019f, "onUserVisibleUnFocused poiTask=" + qyVarJ0.f103026m, null);
            com.tencent.mm.plugin.finder.feed.dy dyVar = qyVarJ0.f103026m;
            if (dyVar != null) {
                qyVarJ0.e().removeCallbacks(dyVar);
            }
        }
        int i16 = yxVar.f105321p;
        if (i16 == 1) {
            bv4.m mVarC = bv4.n0.c(pp2.qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            com.tencent.mm.plugin.finder.feed.or orVar = yxVar.f105318m;
            RecyclerView recyclerView = orVar != null ? ((com.tencent.mm.plugin.finder.feed.gz) orVar).getRecyclerView() : null;
            yc2.u1 u1Var = yc2.u1.f434587g;
            yc2.m1 m1Var = yc2.m1.f434097d;
            pp2.qa.K3(qaVar, recyclerView, u1Var, "temp_9", yc2.w.f434644f, 0, 0L, 0, 112, null);
        } else if (i16 == 4 && (finderHomeTabFragment = yxVar.f105315h) != null) {
            sf2.y1 y1Var = yxVar.f105323p1;
            y1Var.f355682g.f355373a = -1;
            sf2.o4 o4Var = sf2.o4.f355505e;
            sf2.p4 p4Var = y1Var.f355683h;
            p4Var.getClass();
            p4Var.f355515a = o4Var;
            ((l1) d05.z.f207384a.b(finderHomeTabFragment).a(l1.class)).D3();
        }
        fk2.p1 p1Var = fk2.p1.f230543a;
        p1Var.v(G3());
        p1Var.j(G3(), true);
        fk2.z0 z0Var = fk2.z0.f230706a;
        fk2.t0.f230628a.f(getContext(), G3(), C3());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u70(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.l0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f127988f = (to2.l0) c1VarA;
        this.f127989g = oh5.h.a(new t70(this));
        this.f127991i = -1;
    }
}
