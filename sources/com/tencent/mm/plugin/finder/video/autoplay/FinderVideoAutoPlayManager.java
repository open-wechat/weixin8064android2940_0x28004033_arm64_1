package com.tencent.mm.plugin.finder.video.autoplay;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.c1;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import aq2.a;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.event.recyclerview.FinderRecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.music.FinderImgFeedMusicTag;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderHomeUI;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.image.FinderImageBanner;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import di5.l;
import h42.d;
import h42.s;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.kc;
import o32.g;
import oh5.f0;
import oh5.n;
import ph5.c0;
import ph5.n0;
import t52.c;
import tf2.v;
import wq4.q04;
import xm2.h9;
import xm2.o9;
import ym2.a0;
import ym2.b0;
import ym2.e;
import ym2.f;
import ym2.h;
import ym2.t;
import ym2.u;
import ym2.w;
import ym2.x;
import ym2.z;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B7\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/autoplay/FinderVideoAutoPlayManager;", "Lh42/d;", "Lym2/b0;", "Lt52/c;", "Lym2/z;", "Lcom/tencent/mm/ui/MMFragmentActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/tencent/mm/plugin/finder/viewmodel/component/ia0;", "recycler", "Lym2/a0;", "feedSelectorAdapter", "Ltf2/v;", "musicManager", "", "tabType", "<init>", "(Lcom/tencent/mm/ui/MMFragmentActivity;Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/plugin/finder/viewmodel/component/ia0;Lym2/a0;Ltf2/v;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderVideoAutoPlayManager extends d implements b0, c, z {

    /* renamed from: z, reason: collision with root package name */
    public static long f122999z = -1;

    /* renamed from: g, reason: collision with root package name */
    public final MMFragmentActivity f123000g;

    /* renamed from: h, reason: collision with root package name */
    public final RecyclerView f123001h;

    /* renamed from: i, reason: collision with root package name */
    public final ia0 f123002i;

    /* renamed from: m, reason: collision with root package name */
    public final a0 f123003m;

    /* renamed from: n, reason: collision with root package name */
    public final v f123004n;

    /* renamed from: o, reason: collision with root package name */
    public final int f123005o;

    /* renamed from: p, reason: collision with root package name */
    public final aq2.c f123006p;

    /* renamed from: q, reason: collision with root package name */
    public final q3 f123007q;

    /* renamed from: r, reason: collision with root package name */
    public long f123008r;

    /* renamed from: s, reason: collision with root package name */
    public final int f123009s;

    /* renamed from: t, reason: collision with root package name */
    public l f123010t;

    /* renamed from: u, reason: collision with root package name */
    public final HashSet f123011u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f123012v;

    /* renamed from: w, reason: collision with root package name */
    public final HashSet f123013w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f123014x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f123015y;

    public FinderVideoAutoPlayManager(MMFragmentActivity activity, RecyclerView recyclerView, ia0 recycler, a0 feedSelectorAdapter, v musicManager, int i16) {
        o.g(activity, "activity");
        o.g(recyclerView, "recyclerView");
        o.g(recycler, "recycler");
        o.g(feedSelectorAdapter, "feedSelectorAdapter");
        o.g(musicManager, "musicManager");
        this.f123000g = activity;
        this.f123001h = recyclerView;
        this.f123002i = recycler;
        this.f123003m = feedSelectorAdapter;
        this.f123004n = musicManager;
        this.f123005o = i16;
        this.f123006p = new aq2.c("ReadyPlayForward");
        this.f123007q = new q3(Looper.getMainLooper(), new t(this));
        this.f123008r = -1L;
        a20 a20Var = a20.f118939a;
        this.f123009s = ((Number) ((g) ((n) a20.Y1).getValue()).p()).intValue();
        ym2.n nVar = (ym2.n) feedSelectorAdapter;
        m2.j(nVar.f437811a, "bindRecyclerView recyclerView:" + recyclerView, null);
        nVar.f437813c = recyclerView;
        nVar.f437814d = i16;
        if ((recyclerView instanceof FinderRecyclerView) && ((Number) ((g) ((n) a20.f118974c4).getValue()).p()).intValue() == 1) {
            ((FinderRecyclerView) recyclerView).setPageChangeListener(new f(nVar));
        }
        recyclerView.O(new h(recyclerView, nVar));
        RecyclerView recyclerView2 = nVar.f437813c;
        if (recyclerView2 != null) {
            recyclerView2.f(new e(recyclerView2, nVar));
        }
        nVar.f437815e = this;
        this.f123011u = new HashSet();
        this.f123013w = new HashSet();
        this.f123015y = true;
    }

    public static final void x0(FinderVideoAutoPlayManager finderVideoAutoPlayManager, BaseFinderFeed baseFinderFeed, FeedData feedData, s0 s0Var, a aVar, boolean z16) {
        f0 f0Var;
        f0 f0Var2;
        q04 q04Var = (q04) n0.X(feedData.getMediaList());
        if (q04Var != null) {
            finderVideoAutoPlayManager.v0(s0Var);
            long id6 = feedData.getId();
            f0Var = f0.f319900a;
            if (s0Var != null) {
                FrameLayout frameLayout = (FrameLayout) s0Var.itemView.findViewById(R.id.g2r);
                if (frameLayout != null && frameLayout.getVisibility() == 0) {
                    m2.j("Finder.VideoAutoPlayManager", "playFocusHolder videoContainer shareShadowView is visible, return}", null);
                } else {
                    h9 h9VarT0 = finderVideoAutoPlayManager.t0(s0Var);
                    if (h9VarT0 != null) {
                        m2.j("Finder.VideoAutoPlayManager", "playFocusHolder videoContainer " + h9VarT0.a(), null);
                        if (aVar != null) {
                            aVar.c("playFocusHolder");
                        }
                        h9VarT0.setSelectedToPlay(true);
                        o9 videoView = h9VarT0.getVideoView();
                        boolean zIsPlaying = videoView != null ? videoView.isPlaying() : false;
                        boolean isPreRenderFirstFrame = h9VarT0.getIsPreRenderFirstFrame();
                        if (zIsPlaying) {
                            if (aVar != null) {
                                aVar.b("hitPause");
                            }
                        } else if (isPreRenderFirstFrame && aVar != null) {
                            aVar.b("hitPreRender");
                        }
                        m2.j("Finder.VideoAutoPlayManager", "lxltest111 isLiveFeed:" + z16 + " videoContainer.isMute:" + h9VarT0.getIsMute(), null);
                        if (z16 && h9VarT0.getIsMute()) {
                            h9VarT0.setMute(false);
                        }
                        h9VarT0.e(s0Var.getAdapterPosition(), aVar, baseFinderFeed);
                        if (!finderVideoAutoPlayManager.f123014x && finderVideoAutoPlayManager.f123015y) {
                            ((FinderVideoRecycler) finderVideoAutoPlayManager.f123002i).N3(x.f437848d);
                        }
                        f0Var2 = f0Var;
                    } else {
                        f0Var2 = null;
                    }
                    if (f0Var2 == null) {
                        m2.e("Finder.VideoAutoPlayManager", "playFocusHolder videoContainer is null! mediaId=" + q04Var.getString(9) + "] feedId=" + id6, null);
                    }
                }
            }
            m2.j("Finder.VideoAutoPlayManager", "playFocusHolder mediaList first feed.", null);
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.s("Finder.VideoAutoPlayManager", "playFocusHolder mediaList first feed null.", null);
        }
    }

    @Override // ym2.b0
    public void J(boolean z16) {
        this.f123015y = z16;
    }

    @Override // ym2.b0
    public void f0(String source) {
        o.g(source, "source");
        m2.j("Finder.VideoAutoPlayManager", "[postCheck] source=".concat(source), null);
        q3 q3Var = this.f123007q;
        q3Var.removeMessages(1);
        q3Var.sendEmptyMessage(1);
    }

    @Override // ym2.b0
    public void k() {
        MMFragmentActivity activity = this.f123000g;
        k0(activity, this);
        o.g(activity, "activity");
        h42.c cVarL3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).L3(this.f123005o);
        if (cVarL3 != null) {
            cVarL3.a(this);
        }
        q3 q3Var = this.f123007q;
        if (q3Var.hasMessages(1)) {
            return;
        }
        q3Var.sendEmptyMessageDelayed(1, 500L);
    }

    @Override // h42.d
    public boolean l0() {
        return false;
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        o.g(dispatcher, "dispatcher");
        o.g(event, "event");
        if (event instanceof s) {
            int i16 = ((s) event).f258965d;
            if (i16 == 3 || i16 == 0 || i16 == 5 || i16 == 11) {
                return true;
            }
        } else if ((event instanceof g42.f) && ((g42.f) event).f236016d == 25) {
            return true;
        }
        return false;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        o.g(ev5, "ev");
        boolean z16 = ev5 instanceof s;
        a0 a0Var = this.f123003m;
        if (z16) {
            s sVar = (s) ev5;
            if (((ym2.n) a0Var).l(sVar.f258972k)) {
                m2.j("Finder.VideoAutoPlayManager", "onEventHappen event state:" + sVar.f258971j + " event feed:" + sVar.f258972k, null);
                this.f123001h.post(new u(ev5, this));
                return;
            }
            return;
        }
        if (ev5 instanceof g42.f) {
            g42.f fVar = (g42.f) ev5;
            ym2.n nVar = (ym2.n) a0Var;
            if (nVar.l(fVar.f236022j)) {
                m2.j("Finder.VideoAutoPlayManager", "onEventHappen PlayEvent state:" + fVar.f236016d + " event feed:" + fVar.f236022j, null);
                int i16 = fVar.f236025m;
                nVar.getClass();
                if (((Number) ((g) ((n) a20.Xa).getValue()).p()).intValue() == 1) {
                    nVar.c("PlayEvent", i16, false);
                } else {
                    m2.j(nVar.f437811a, "checkNextFeedPreRender return for isEnablePreloadV2.", null);
                }
            }
        }
    }

    @Override // ym2.b0
    public void o(String scene, boolean z16, boolean z17) {
        o.g(scene, "scene");
        StringBuilder sb6 = new StringBuilder("[lock] scene=");
        sb6.append(scene);
        sb6.append(" isLock=");
        sb6.append(z16);
        sb6.append(" lockSize=");
        HashSet hashSet = this.f123011u;
        sb6.append(hashSet.size());
        sb6.append(" unLockAfterCheck=");
        sb6.append(z17);
        m2.j("Finder.VideoAutoPlayManager", sb6.toString(), null);
        if (z16) {
            hashSet.add(scene);
            this.f123012v = true;
        } else {
            hashSet.remove(scene);
            if (hashSet.size() <= 0) {
                this.f123012v = false;
            }
        }
        q3 q3Var = this.f123007q;
        q3Var.removeMessages(1);
        if (this.f123012v || !z17) {
            return;
        }
        q3Var.sendEmptyMessage(1);
    }

    @Override // h42.d
    public void o0() {
        this.f123007q.removeCallbacksAndMessages(null);
    }

    @Override // t52.c
    public void onCreate(y var1) {
        o.g(var1, "var1");
    }

    @Override // t52.c
    public void onDestroy(y var1) {
        o.g(var1, "var1");
    }

    @Override // t52.c
    public void onPause(y var1) {
        o.g(var1, "var1");
        q3 q3Var = this.f123007q;
        q3Var.removeMessages(1);
        q3Var.removeMessages(2);
        this.f123014x = false;
    }

    @Override // t52.c
    public void onResume(y var1) {
        o.g(var1, "var1");
        MMFragmentActivity activity = this.f123000g;
        if (activity instanceof FinderHomeUI) {
            o.g(activity, "activity");
            c1 c1VarA = d05.z.f207384a.a(activity).a(FinderHomeUIC.class);
            o.f(c1VarA, "get(...)");
            if (((FinderHomeUIC) c1VarA).C3() == this.f123005o) {
                q3 q3Var = this.f123007q;
                if (!q3Var.hasMessages(1)) {
                    q3Var.sendEmptyMessage(1);
                }
            }
        }
        this.f123014x = true;
    }

    @Override // t52.c
    public void onStart(y var1) {
        o.g(var1, "var1");
    }

    @Override // t52.c
    public void onStop(y var1) {
        o.g(var1, "var1");
    }

    public final void r0(RecyclerView recyclerView, boolean z16) {
        this.f123007q.removeMessages(1);
        kc.c();
        ((ym2.n) this.f123003m).d(z16);
        kc.c();
    }

    public final FinderImgFeedMusicTag s0(h3 h3Var) {
        View view;
        FinderImgFeedMusicTag finderImgFeedMusicTag = (h3Var == null || (view = h3Var.itemView) == null) ? null : (FinderImgFeedMusicTag) view.findViewById(R.id.agy);
        if ((finderImgFeedMusicTag != null ? finderImgFeedMusicTag.getTag(R.id.fun) : null) == null) {
            return null;
        }
        Object tag = finderImgFeedMusicTag.getTag(R.id.fun);
        o.e(tag, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) tag).booleanValue()) {
            return finderImgFeedMusicTag;
        }
        return null;
    }

    public final h9 t0(h3 h3Var) {
        View view;
        View view2;
        h9[] h9VarArr = new h9[2];
        Object obj = null;
        h9VarArr[0] = (h3Var == null || (view2 = h3Var.itemView) == null) ? null : (FinderVideoLayout) view2.findViewById(R.id.e_k);
        h9VarArr[1] = (h3Var == null || (view = h3Var.itemView) == null) ? null : (FinderLiveCardMediaLayout) view.findViewById(R.id.svt);
        Iterator it = c0.i(h9VarArr).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((h9) next) != null) {
                obj = next;
                break;
            }
        }
        return (h9) obj;
    }

    public final boolean u0() {
        MMFragmentActivity activity = this.f123000g;
        if (!(activity instanceof FinderHomeUI)) {
            return true;
        }
        o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(FinderHomeUIC.class);
        o.f(c1VarA, "get(...)");
        return ((FinderHomeUIC) c1VarA).C3() == this.f123005o;
    }

    public final void v0(h3 h3Var) {
        View view;
        m2.j("Finder.VideoAutoPlayManager", "pauseAllMedia without:" + h3Var, null);
        h9 h9VarT0 = t0(h3Var);
        o9 videoView = h9VarT0 != null ? h9VarT0.getVideoView() : null;
        Context context = (h3Var == null || (view = h3Var.itemView) == null) ? null : view.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        ((FinderVideoRecycler) this.f123002i).N3(new w(videoView, activity != null ? (FinderThumbPlayerProxy) activity.findViewById(R.id.svm) : null, this, h3Var));
        this.f123004n.E3(new ym2.v(s0(h3Var)));
        RecyclerView recyclerView = this.f123001h;
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            h3 h3VarL0 = recyclerView.l0(recyclerView.getChildAt(i16));
            if (h3VarL0 != null && (h3VarL0 instanceof s0) && !o.b(h3Var, h3VarL0)) {
                s0 s0Var = (s0) h3VarL0;
                Object obj = s0Var.f20435i;
                if ((obj instanceof BaseFinderFeed) && ((BaseFinderFeed) obj).getFeedObject().getMediaType() == 2) {
                    ((FinderImageBanner) s0Var.n(R.id.f41389fs3)).l();
                }
            }
        }
    }
}
