package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.OnlineVideoEvent;
import com.tencent.mm.plugin.finder.video.FinderCropVideoView;
import com.tencent.mm.plugin.finder.video.FinderFluentVideoView;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVLogCompositionPlayView;
import com.tencent.mm.plugin.finder.video.LiveFeedPlayerView;
import com.tencent.mm.plugin.findersdk.receiver.HeadsetReceiver;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes2.dex */
public final class FinderVideoRecycler extends d05.o0 implements ia0 {

    /* renamed from: g */
    public int f125665g;

    /* renamed from: q */
    public int f125672q;

    /* renamed from: r */
    public HeadsetReceiver f125673r;

    /* renamed from: u */
    public xm2.o9 f125676u;

    /* renamed from: v */
    public HandlerThread f125677v;

    /* renamed from: y */
    public final FinderVideoRecycler$onlineVideoEventListener$1 f125680y;

    /* renamed from: e */
    public boolean f125663e = true;

    /* renamed from: f */
    public int f125664f = 1;

    /* renamed from: h */
    public final com.tencent.mm.sdk.platformtools.q3 f125666h = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());

    /* renamed from: i */
    public final HashSet f125667i = new HashSet();

    /* renamed from: m */
    public final ConcurrentLinkedQueue f125668m = new ConcurrentLinkedQueue();

    /* renamed from: n */
    public final HashMap f125669n = new HashMap();

    /* renamed from: o */
    public final HashMap f125670o = new HashMap();

    /* renamed from: p */
    public final HashSet f125671p = new HashSet();

    /* renamed from: s */
    public final LinkedList f125674s = new LinkedList();

    /* renamed from: t */
    public final vp2.b f125675t = new x80(this);

    /* renamed from: w */
    public final ConcurrentSkipListSet f125678w = new ConcurrentSkipListSet();

    /* renamed from: x */
    public final HashMap f125679x = new HashMap();

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler$onlineVideoEventListener$1] */
    public FinderVideoRecycler() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f125680y = new IListener<OnlineVideoEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler$onlineVideoEventListener$1
            {
                this.__eventId = -2133747774;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                OnlineVideoEvent event = (OnlineVideoEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.jn jnVar = event.f51936g;
                if (jnVar.f213291b != -21112) {
                    return false;
                }
                String str = jnVar.f213292c;
                com.tencent.mm.sdk.platformtools.m2.s("Finder.VideoRecycler", "[videoSourceChange] mediaId=" + str, null);
                FinderVideoRecycler finderVideoRecycler = this.f125684d;
                finderVideoRecycler.B3(new z80(str, finderVideoRecycler));
                return false;
            }
        };
    }

    public static final void A3(FinderVideoRecycler finderVideoRecycler, xm2.o9 o9Var) {
        finderVideoRecycler.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = false;
        o9Var.setTag(R.id.g4z, 0);
        finderVideoRecycler.B3(new e90(o9Var));
        HashSet hashSet = finderVideoRecycler.f125667i;
        hashSet.remove(o9Var);
        boolean z17 = finderVideoRecycler.J3(null) < finderVideoRecycler.f125664f && finderVideoRecycler.f125671p.contains(String.valueOf(o9Var.getVideoView().getContext().hashCode()));
        if (z17) {
            finderVideoRecycler.f125668m.add(new WeakReference(o9Var));
            hashSet.add(o9Var);
            l80 l80Var = (l80) finderVideoRecycler.f125670o.remove(Integer.valueOf(o9Var.hashCode()));
            if (l80Var != null) {
                s80 s80Var = (s80) l80Var;
                FinderVideoRecycler finderVideoRecycler2 = s80Var.f127743a;
                HashMap map = finderVideoRecycler2.f125669n;
                int i16 = s80Var.f127744b;
                Object obj = map.get(Integer.valueOf(i16));
                String str = s80Var.f127745c;
                if (kotlin.jvm.internal.o.b(obj, str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "getOrCreate hit cache for wait recycled for mediaId:" + str + ' ' + i16, null);
                    s80Var.f127746d.invoke(o9Var);
                    z16 = true;
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "getOrCreate wait for callback, but it(" + str + ") has been replace(" + ((String) finderVideoRecycler2.f125669n.get(Integer.valueOf(i16))) + "). key=" + i16, null);
                }
                if (z16) {
                    hashSet.remove(o9Var);
                }
            }
        } else {
            o9Var.b();
        }
        StringBuilder sb6 = new StringBuilder("[recycledVideoView] ret=");
        sb6.append(z17);
        sb6.append(" cost=");
        sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb6.append("ms view=");
        sb6.append(o9Var.hashCode());
        sb6.append(" videoCount=");
        sb6.append(finderVideoRecycler.J3(null));
        sb6.append(", recycledCount=");
        sb6.append(hashSet.size());
        sb6.append(", ");
        ArrayList arrayList = new ArrayList(ph5.d0.q(hashSet, 10));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((xm2.o9) it.next()).hashCode()));
        }
        sb6.append(arrayList);
        sb6.append(' ');
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", sb6.toString(), null);
    }

    public static /* synthetic */ xm2.o9 E3(FinderVideoRecycler finderVideoRecycler, Context context, int i16, boolean z16, boolean z17, boolean z18, int i17, Object obj) {
        return finderVideoRecycler.D3(context, (i17 & 2) != 0 ? 0 : i16, (i17 & 4) != 0 ? false : z16, (i17 & 8) != 0 ? false : z17, (i17 & 16) != 0 ? false : z18);
    }

    public final void B3(di5.l isRemoveFun) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(isRemoveFun, "isRemoveFun");
        Iterator it = this.f125668m.iterator();
        while (it.hasNext()) {
            xm2.o9 o9Var = (xm2.o9) ((WeakReference) it.next()).get();
            if (o9Var != null) {
                if (((Boolean) isRemoveFun.invoke(o9Var)).booleanValue()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "acrossCreatedVideoViews 1 remove it:" + o9Var + " mediaid:" + o9Var.getVideoMediaId(), null);
                    it.remove();
                }
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "acrossCreatedVideoViews 2 remove", null);
                it.remove();
            }
        }
    }

    public void C3(xm2.o9 videoView) {
        kotlin.jvm.internal.o.g(videoView, "videoView");
        this.f125668m.add(new WeakReference(videoView));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[addVideoView] videoCount=" + J3(null) + " videoView=" + videoView.getClass().getSimpleName(), null);
    }

    public final xm2.o9 D3(Context context, int i16, boolean z16, boolean z17, boolean z18) {
        xm2.o9 o9Var;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i16 == 1) {
            ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            xm2.o9 finderVLogCompositionPlayView = new FinderVLogCompositionPlayView(context);
            finderVLogCompositionPlayView.setContextTag(context.hashCode());
            o9Var = finderVLogCompositionPlayView;
        } else if (i16 == 2) {
            dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            ((f12.a1) qaVar).getClass();
            xm2.o9 liveFeedPlayerView = z18 ? new LiveFeedPlayerView(context2) : new FinderLivePlayView(context2);
            liveFeedPlayerView.setContextTag(context.hashCode());
            xm2.j9 videoAdapter = liveFeedPlayerView.getVideoAdapter();
            o9Var = liveFeedPlayerView;
            if (videoAdapter != null) {
                videoAdapter.setContextSimpleName(context.getClass().getSimpleName());
                o9Var = liveFeedPlayerView;
            }
        } else if (!((na0.z) ((oa0.s) bv4.n0.c(oa0.s.class))).ma() || z16) {
            FinderCropVideoView finderCropVideoView = new FinderCropVideoView(context);
            finderCropVideoView.setContextTag(context.hashCode());
            finderCropVideoView.setBanRequestAudioFocus(true);
            o9Var = finderCropVideoView;
        } else if (z17) {
            Context context3 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            xm2.o9 finderFluentVideoView = new FinderFluentVideoView(context3);
            finderFluentVideoView.setContextTag(context.hashCode());
            o9Var = finderFluentVideoView;
        } else {
            com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119082j8).getValue()).p()).intValue() > 0) {
                Context context4 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context4, "getContext(...)");
                xm2.o9 oVar = new xm2.o(context4);
                oVar.setContextTag(context.hashCode());
                o9Var = oVar;
            } else {
                Context context5 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context5, "getContext(...)");
                xm2.o9 finderThumbPlayerProxy = new FinderThumbPlayerProxy(context5);
                finderThumbPlayerProxy.setContextTag(context.hashCode());
                o9Var = finderThumbPlayerProxy;
            }
        }
        this.f125668m.add(new WeakReference(o9Var));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[createVideoView] activity=" + context.getClass().getSimpleName() + " videoCount=" + J3(null) + " videoView=" + o9Var.getClass().getSimpleName() + " cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
        return o9Var;
    }

    public xm2.o9 F3(Context context) {
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        B3(new p80(context, h0Var));
        return (xm2.o9) h0Var.f292782d;
    }

    public final String G3(String str, xm2.o9 o9Var) {
        if (!(o9Var instanceof FinderThumbPlayerProxy)) {
            return "mediaId:" + str;
        }
        return "ftpp:" + ((FinderThumbPlayerProxy) o9Var).getFTPPTag() + " mediaId:" + str;
    }

    /* JADX WARN: Removed duplicated region for block: B:203:0x004c  */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27, types: [android.widget.FrameLayout, com.tencent.mm.plugin.finder.storage.FeedData, com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy, oe2.p4] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I3(android.view.ViewGroup r19, int r20, oe2.s4 r21, boolean r22, di5.l r23) {
        /*
            Method dump skipped, instructions count: 1230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler.I3(android.view.ViewGroup, int, oe2.s4, boolean, di5.l):void");
    }

    public final int J3(Class cls) {
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        B3(new v80(cls, f0Var));
        return f0Var.f292775d;
    }

    public void K3(xm2.o9 o9Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "markRecentFocusView videoView:" + o9Var, null);
        this.f125676u = o9Var;
    }

    public final void L3() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "onFinish", null);
        this.f125676u = null;
        dead();
        this.f125666h.post(new w80(this));
        this.f125671p.clear();
        this.f125670o.clear();
        this.f125674s.clear();
        HeadsetReceiver headsetReceiver = this.f125673r;
        if (headsetReceiver != null) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            headsetReceiver.c(context);
        }
    }

    public final void M3(String mediaId) {
        String videoMediaId;
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.L3).getValue()).p()).intValue() != 1) {
            return;
        }
        Iterator it = this.f125668m.iterator();
        while (it.hasNext()) {
            xm2.o9 o9Var = (xm2.o9) ((WeakReference) it.next()).get();
            if (o9Var != null && (videoMediaId = o9Var.getVideoMediaId()) != null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "onPreloadComplete " + videoMediaId + ' ' + mediaId, null);
                if (kotlin.jvm.internal.o.b(videoMediaId, mediaId)) {
                    o9Var.D();
                }
            }
        }
    }

    public void N3(di5.l filter) {
        kotlin.jvm.internal.o.g(filter, "filter");
        ah0.v.V(new b90(this, filter));
    }

    public void O3(ViewGroup parent, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f125669n.put(Integer.valueOf(parent.hashCode()), null);
        KeyEvent.Callback callbackFindViewWithTag = parent.findViewWithTag(Integer.valueOf(parent.hashCode()));
        if (callbackFindViewWithTag instanceof xm2.o9) {
            xm2.o9 o9Var = (xm2.o9) callbackFindViewWithTag;
            o9Var.getVideoMediaId();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[pauseOrRecycle] pauseWithCancel mediaId:" + o9Var.getVideoMediaId() + " videoView(" + o9Var.hashCode() + ") isForceRemove=" + z16 + " isTryKeep=" + z17, null);
            o9Var.setVideoViewFocused(false);
            if (z17 || !z16) {
                o9Var.z();
            } else {
                Q3(o9Var, "pauseAndRecycle");
            }
        }
    }

    public void P3(Context context) {
        ah0.v.V(new d90(this, context));
    }

    public final void Q3(xm2.o9 o9Var, String str) {
        HashMap map = this.f125679x;
        if (map.containsKey(Integer.valueOf(o9Var.hashCode()))) {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.VideoRecycler", "[releaseVideoView] videoView=" + o9Var.hashCode() + " is releasing, source=" + str, null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        map.put(Integer.valueOf(o9Var.hashCode()), new Object());
        R3(o9Var.getVideoView());
        o9Var.pause();
        StringBuilder sb6 = new StringBuilder("[releaseVideoView] async release videoView(");
        sb6.append(o9Var.hashCode());
        sb6.append(") parent=");
        ViewParent parentView = o9Var.getParentView();
        sb6.append(parentView != null ? parentView.hashCode() : 0);
        sb6.append(" source=");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", sb6.toString(), null);
        ah0.v.J(null, new i90(o9Var, this, jCurrentTimeMillis, str));
    }

    public final boolean R3(View view) {
        ViewParent parent;
        if (view == null || (parent = view.getParent()) == null) {
            return false;
        }
        this.f125669n.put(Integer.valueOf(parent.hashCode()), null);
        ViewGroup viewGroup = (ViewGroup) parent;
        viewGroup.removeView(view);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[removeViewFromParent] parent=" + parent.hashCode() + ", videoView=" + view.hashCode() + ", parentTag=" + viewGroup.getTag(), null);
        return true;
    }

    public void S3(Context context) {
        ah0.v.V(new m90(this, context));
    }

    @Override // d05.e, androidx.lifecycle.c1
    public void onCleared() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[onCleared] videoCount=" + J3(null), null);
        L3();
    }
}
