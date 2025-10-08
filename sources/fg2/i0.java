package fg2;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.nearby.live.play.NearbyLiveAutoPlayManager$finderSquareLiveViewLayoutEvent$1;
import com.tencent.mm.plugin.finder.nearby.live.play.NearbyLiveAutoPlayManager$lifeObserver$1;
import com.tencent.mm.plugin.finder.nearby.live.view.NearbyLivePreviewView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.plugin.findersdk.receiver.HeadsetReceiver;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.k4;
import sf2.f1;
import sf2.j5;
import wq4.ay1;
import wq4.dy3;
import wq4.jp1;
import wq4.u52;
import yc2.u1;

/* loaded from: classes9.dex */
public class i0 implements y00.i0 {
    public static boolean L;
    public boolean A;
    public final q3 B;
    public Runnable C;
    public final a0 D;
    public y00.j0 E;
    public di5.l F;
    public di5.l G;
    public final NearbyLiveAutoPlayManager$lifeObserver$1 H;
    public final IListener I;

    /* renamed from: J */
    public final NearbyLiveAutoPlayManager$finderSquareLiveViewLayoutEvent$1 f229071J;
    public boolean K;

    /* renamed from: a */
    public final Context f229072a;

    /* renamed from: b */
    public final RecyclerView f229073b;

    /* renamed from: c */
    public final List f229074c;

    /* renamed from: d */
    public final boolean f229075d;

    /* renamed from: e */
    public final int f229076e;

    /* renamed from: f */
    public final boolean f229077f;

    /* renamed from: g */
    public final boolean f229078g;

    /* renamed from: h */
    public final boolean f229079h;

    /* renamed from: i */
    public final WxRecyclerAdapter f229080i;

    /* renamed from: j */
    public xh0.y f229081j;

    /* renamed from: k */
    public int f229082k;

    /* renamed from: l */
    public final String f229083l;

    /* renamed from: m */
    public final int f229084m;

    /* renamed from: n */
    public final boolean f229085n;

    /* renamed from: o */
    public final di5.p f229086o;

    /* renamed from: p */
    public String f229087p;

    /* renamed from: q */
    public final boolean f229088q;

    /* renamed from: r */
    public boolean f229089r;

    /* renamed from: s */
    public boolean f229090s;

    /* renamed from: t */
    public gg2.a f229091t;

    /* renamed from: u */
    public final HeadsetReceiver f229092u;

    /* renamed from: v */
    public final ag2.i f229093v;

    /* renamed from: w */
    public boolean f229094w;

    /* renamed from: x */
    public final n0 f229095x;

    /* renamed from: y */
    public final HashSet f229096y;

    /* renamed from: z */
    public final HashSet f229097z;

    /* JADX WARN: Removed duplicated region for block: B:135:0x0169  */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.tencent.mm.plugin.finder.nearby.live.play.NearbyLiveAutoPlayManager$finderSquareLiveViewLayoutEvent$1] */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.tencent.mm.plugin.finder.nearby.live.play.NearbyLiveAutoPlayManager$lifeObserver$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public i0(android.content.Context r17, androidx.recyclerview.widget.RecyclerView r18, java.util.List r19, boolean r20, int r21, boolean r22, boolean r23, boolean r24, com.tencent.mm.view.recyclerview.WxRecyclerAdapter r25, xh0.y r26, int r27, java.lang.String r28, int r29, boolean r30, di5.p r31, int r32, kotlin.jvm.internal.i r33) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fg2.i0.<init>(android.content.Context, androidx.recyclerview.widget.RecyclerView, java.util.List, boolean, int, boolean, boolean, boolean, com.tencent.mm.view.recyclerview.WxRecyclerAdapter, xh0.y, int, java.lang.String, int, boolean, di5.p, int, kotlin.jvm.internal.i):void");
    }

    public static final void d(i0 i0Var, j5 j5Var, int i16, View view, dc5.f fVar) {
        i0Var.getClass();
        view.setTag(R.id.k67, Boolean.valueOf(!fVar.getF114619q()));
        view.setTag(R.id.k62, Long.valueOf(SystemClock.elapsedRealtime()));
        BaseFinderFeed baseFinderFeed = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
        if (baseFinderFeed != null) {
            rg2.h hVar = rg2.h.f345705a;
            long j16 = i16;
            u1 u1Var = u1.f434599v;
            String str = i0Var.f229083l;
            JSONObject jSONObject = new JSONObject();
            y00.j0 j0Var = i0Var.E;
            if (j0Var != null) {
                j0Var.a(baseFinderFeed, jSONObject, i16);
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            hVar.a(baseFinderFeed, j16, u1Var, str, string);
        }
    }

    public static /* synthetic */ void w(i0 i0Var, String str, BaseFinderFeed baseFinderFeed, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleAutoPlayError");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        i0Var.v(str, baseFinderFeed, z16);
    }

    public final boolean A(int i16) {
        int i17 = i16;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            if (i18 >= i16) {
                break;
            }
            boolean z16 = (i18 - i19) % 2 == 0 && !(r(i18 + 1) instanceof f1);
            if (!(r(i18) instanceof f1) || (r(i18) instanceof ug2.d) || z16) {
                i17--;
                i19++;
            }
            i18++;
        }
        return i17 % 2 == 0;
    }

    public final boolean B() {
        Context context = this.f229072a;
        return context instanceof MMActivity ? ((MMActivity) context).isPaused() : ((context instanceof AppCompatActivity) && ((AppCompatActivity) context).getLifecycle().b().a(androidx.lifecycle.n.RESUMED)) ? false : true;
    }

    public boolean C(String tag, long j16) {
        Object next;
        kotlin.jvm.internal.o.g(tag, "tag");
        if (j16 == 0) {
            m2.j(this.f229087p, tag.concat(" isPlaying, liveId 0 invalid!"), null);
            return false;
        }
        Iterator it = this.f229096y.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            jp1 liveInfo = ((f) next).f229057d.getFeedObject().getLiveInfo();
            if (liveInfo != null && liveInfo.getLong(0) == j16) {
                break;
            }
        }
        f fVar = (f) next;
        if (fVar != null) {
            dc5.f fVar2 = fVar.f229055b;
            if (fVar2 != null) {
                return fVar2.isPlaying();
            }
            k4 k4Var = fVar.f229056c;
            if (k4Var != null) {
                return k4Var.isPlaying();
            }
            return false;
        }
        m2.j(this.f229087p, tag + " isPlaying,liveId:" + j16 + " not found!", null);
        return false;
    }

    public final boolean D(int i16) {
        if (r(i16) instanceof ug2.d) {
            return true;
        }
        return A(i16) && ((r(i16 + 1) instanceof f1) ^ true);
    }

    public void E() {
        m();
        String strT = t();
        StringBuilder sb6 = new StringBuilder("pausePlayer set:");
        HashSet hashSet = this.f229096y;
        sb6.append(hashSet.size());
        sb6.append(" set: ");
        sb6.append(hashSet);
        m2.j(strT, sb6.toString(), null);
        Runnable runnable = this.C;
        if (runnable != null) {
            this.B.removeCallbacks(runnable);
            this.C = null;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ah0.v.T(0L, new d0((f) it.next()));
        }
    }

    public void F(FinderObject live, View view, di5.a aVar, di5.a aVar2, di5.p pVar, boolean z16) {
        String string;
        ay1 ay1Var;
        ay1 ay1Var2;
        ay1 ay1Var3;
        kotlin.jvm.internal.o.g(live, "live");
        kotlin.jvm.internal.o.g(view, "view");
        boolean z17 = false;
        f1 f1Var = new f1(FinderItem.Companion.a(live, 0));
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).aa();
        if (B()) {
            m2.e(t(), "checkAutoPlayByOutside: isPagePause", null);
            return;
        }
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.icp);
        if (frameLayout == null) {
            m2.s(t(), "checkAutoPlayByOutside: return for view:" + view, null);
            return;
        }
        NearbyLivePreviewView nearbyLivePreviewViewU = u(frameLayout, f1Var.getItemId());
        jp1 liveInfo = f1Var.getFeedObject().getFeedObject().getLiveInfo();
        if (!(liveInfo != null && liveInfo.getInteger(2) == 1)) {
            StringBuilder sb6 = new StringBuilder("checkAutoPlayByOutside: return for liveStatus:");
            jp1 liveInfo2 = f1Var.getFeedObject().getFeedObject().getLiveInfo();
            sb6.append(liveInfo2 != null ? Integer.valueOf(liveInfo2.getInteger(2)) : null);
            w(this, sb6.toString(), f1Var, false, 4, null);
            return;
        }
        if (!z16) {
            int i16 = xb5.g.f422276a;
            jp1 liveInfo3 = f1Var.getFeedObject().getFeedObject().getLiveInfo();
            int integer = (liveInfo3 == null || (ay1Var3 = (ay1) liveInfo3.getCustom(28)) == null) ? 0 : ay1Var3.getInteger(0);
            if (integer == 2 || integer == 8 || integer == 16) {
                w(this, "checkAutoPlayByOutside: return for charge live!", f1Var, false, 4, null);
                return;
            }
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (z16) {
            int i17 = xb5.g.f422276a;
            jp1 liveInfo4 = f1Var.getFeedObject().getFeedObject().getLiveInfo();
            int integer2 = (liveInfo4 == null || (ay1Var2 = (ay1) liveInfo4.getCustom(28)) == null) ? 0 : ay1Var2.getInteger(0);
            if (integer2 == 2 || integer2 == 8 || integer2 == 16) {
                jp1 liveInfo5 = f1Var.getFeedObject().getFeedObject().getLiveInfo();
                if (!((liveInfo5 == null || (ay1Var = (ay1) liveInfo5.getCustom(28)) == null || !ay1Var.getBoolean(1)) ? false : true)) {
                    jp1 liveInfo6 = f1Var.getFeedObject().getFeedObject().getLiveInfo();
                    long j16 = liveInfo6 != null ? liveInfo6.getLong(0) : 0L;
                    l62.l lVar = l62.l.f296163a;
                    jp1 liveInfo7 = f1Var.getFeedObject().getFeedObject().getLiveInfo();
                    dy3 dy3VarA = lVar.a(j16, liveInfo7 != null ? (u52) liveInfo7.getCustom(27) : null);
                    m2.j(t(), "checkAutoPlayByOutside: liveId=" + j16 + " you are charge_live," + qd2.a.f335566a.r(dy3VarA), null);
                    if (dy3VarA.getInteger(1) <= 1) {
                        w(this, "checkAutoPlayByOutside: return for charge_live residueTime=" + dy3VarA.getInteger(1), f1Var, false, 4, null);
                        return;
                    } else {
                        jp1 liveInfo8 = f1Var.getFeedObject().getLiveInfo();
                        l62.k kVar = new l62.k(1, liveInfo8 != null ? liveInfo8.getLong(0) : 0L, 0, 1, 4, null);
                        kVar.f296155d = new l(this, j16);
                        h0Var.f292782d = kVar;
                    }
                }
            }
        }
        jp1 liveInfo9 = f1Var.getFeedObject().getFeedObject().getLiveInfo();
        if (liveInfo9 == null || (string = liveInfo9.getString(3)) == null) {
            return;
        }
        if (string.length() == 0) {
            w(this, "checkAutoPlay: return for empty liveUrl", f1Var, false, 4, null);
            return;
        }
        boolean zY = y(nearbyLivePreviewViewU);
        HashSet hashSet = this.f229096y;
        if (zY) {
            v("checkAutoPlayByOutside: return for same feed:" + f1Var + " same view:" + nearbyLivePreviewViewU + " set:" + hashSet.size(), f1Var, true);
            return;
        }
        jp1 liveInfo10 = f1Var.getFeedObject().getFeedObject().getLiveInfo();
        if (liveInfo10 != null && liveInfo10.getInteger(42) == 1) {
            z17 = true;
        }
        if (z17) {
            w(this, "checkAutoPlayByOutside: return for vr live", f1Var, false, 4, null);
            return;
        }
        l();
        hashSet.add(new f((int) f1Var.getItemId(), nearbyLivePreviewViewU, null, f1Var, (l62.k) h0Var.f292782d));
        m2.s(t(), "checkAutoPlayByOutside: feed:" + f1Var + " view:" + nearbyLivePreviewViewU, null);
        ah0.v.T(0L, new p(string, f1Var, nearbyLivePreviewViewU, this, h0Var, aVar, view, aVar2, pVar));
    }

    public void G() {
        String strT = t();
        StringBuilder sb6 = new StringBuilder("resumePlayer set:");
        HashSet hashSet = this.f229096y;
        sb6.append(hashSet.size());
        sb6.append(" set: ");
        sb6.append(hashSet);
        m2.j(strT, sb6.toString(), null);
        Runnable runnable = this.C;
        if (runnable != null) {
            this.B.removeCallbacks(runnable);
            this.C = null;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ah0.v.T(0L, new e0((f) it.next()));
        }
    }

    public final void H(boolean z16) throws JSONException {
        this.K = z16;
        if (z16) {
            g();
        } else {
            m();
            y00.i0.a(this, null, 1, null);
        }
    }

    public final void I(boolean z16) {
        this.f229090s = z16;
        m2.j(this.f229087p, "setIsOnUserVisibleFocused: " + z16, null);
    }

    public final void J(int i16) throws JSONException {
        Runnable runnable = this.C;
        if (runnable != null) {
            this.B.removeCallbacks(runnable);
            this.C = null;
        }
        HashSet hashSet = this.f229096y;
        ArrayList arrayList = new ArrayList();
        for (Object obj : hashSet) {
            if (((f) obj).f229054a == i16) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            L((f) it.next());
        }
        ph5.h0.z(hashSet, new h0(i16));
    }

    public void K(di5.q qVar) {
        View videoView;
        Object tag;
        String strT = t();
        StringBuilder sb6 = new StringBuilder("stopCurrentView set:");
        HashSet<f> hashSet = this.f229096y;
        sb6.append(hashSet.size());
        sb6.append(" set: ");
        sb6.append(hashSet);
        m2.j(strT, sb6.toString(), null);
        Runnable runnable = this.C;
        if (runnable != null) {
            this.B.removeCallbacks(runnable);
            this.C = null;
        }
        for (f fVar : hashSet) {
            if (qVar != null) {
                dc5.f fVar2 = fVar.f229055b;
                if (fVar2 == null || (videoView = fVar2.p()) == null) {
                    k4 k4Var = fVar.f229056c;
                    videoView = k4Var != null ? k4Var.getVideoView() : null;
                }
                if (videoView != null) {
                    FinderObject feedObject = fVar.f229057d.getFeedObject().getFeedObject();
                    View viewQ = q(videoView);
                    int iElapsedRealtime = 0;
                    if (viewQ != null && (tag = viewQ.getTag(R.id.k62)) != null) {
                        Long l16 = tag instanceof Long ? (Long) tag : null;
                        long jLongValue = l16 != null ? l16.longValue() : 0L;
                        if (jLongValue != 0) {
                            iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - jLongValue);
                        }
                    }
                    qVar.invoke(feedObject, Integer.valueOf(iElapsedRealtime), videoView);
                }
            }
            ah0.v.T(0L, new g0(this, fVar));
        }
        hashSet.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0193  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void L(fg2.f r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 713
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fg2.i0.L(fg2.f):void");
    }

    public final void e(gg2.a aVar) {
        androidx.lifecycle.o lifecycle;
        if (aVar != null) {
            this.f229091t = aVar;
        }
        this.I.alive();
        alive();
        h hVar = new h(this);
        HeadsetReceiver headsetReceiver = this.f229092u;
        Context context = this.f229072a;
        headsetReceiver.b(context, hVar);
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null || (lifecycle = mMActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this.H);
    }

    public void f(y00.a scene, int i16) {
        kotlin.jvm.internal.o.g(scene, "scene");
        int iOrdinal = scene.ordinal();
        this.f229081j = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? xh0.y.f423695e : xh0.y.f423710w : xh0.y.f423712y : xh0.y.f423709v : xh0.y.f423705r : xh0.y.f423703p;
        this.f229082k = i16;
    }

    public void g() throws JSONException {
        String strT = t();
        StringBuilder sb6 = new StringBuilder("checkAutoPlay isPagePause: ");
        sb6.append(B());
        sb6.append(" enableNearbyLiveAutoPlay:");
        boolean z16 = this.f229088q;
        sb6.append(z16);
        m2.j(strT, sb6.toString(), null);
        if (!z16) {
            m2.s(t(), "checkAutoPlay return for enableNearbyLiveAutoPlay:" + z16, null);
            return;
        }
        if (B()) {
            return;
        }
        this.f229089r = false;
        y72.m mVar = y72.m.f432745a;
        HashMap map = y72.m.f432753i;
        boolean z17 = map == null || map.size() <= 0;
        m2.j("FinderFluentSwitchManager", "ifDelayCheckAutoPlay:" + z17 + " size:" + map.size(), null);
        if (!z17) {
            i();
            return;
        }
        Runnable runnable = this.C;
        q3 q3Var = this.B;
        if (runnable != null) {
            q3Var.removeCallbacks(runnable);
            this.C = null;
        }
        q qVar = new q(this);
        this.C = qVar;
        q3Var.postDelayed(qVar, 100L);
    }

    /* JADX WARN: Removed duplicated region for block: B:346:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x007a A[EDGE_INSN: B:626:0x007a->B:350:0x007a BREAK  A[LOOP:0: B:331:0x002b->B:629:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:629:? A[LOOP:0: B:331:0x002b->B:629:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(int r60, android.view.View r61) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fg2.i0.h(int, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fg2.i0.i():void");
    }

    public final void j() throws JSONException {
        RecyclerView recyclerView = this.f229073b;
        if (recyclerView == null) {
            return;
        }
        boolean z16 = this.f229088q;
        if (!z16) {
            m2.s(t(), "checkAutoStopInternal return for enableNearbyLiveAutoPlay:" + z16, null);
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = (FinderStaggeredGridLayoutManager) layoutManager;
        int i16 = this.f229084m;
        int[] iArr = new int[i16];
        int[] iArr2 = new int[i16];
        finderStaggeredGridLayoutManager.u(iArr);
        finderStaggeredGridLayoutManager.v(iArr2);
        if (finderStaggeredGridLayoutManager.f7606h != 0) {
            for (int i17 = 0; i17 < i16; i17++) {
                k(iArr[i17]);
            }
            for (int i18 = 0; i18 < i16; i18++) {
                k(iArr2[i18]);
            }
            return;
        }
        int i19 = iArr[0];
        int i26 = iArr2[0];
        if (i19 > i26) {
            return;
        }
        while (true) {
            k(i19);
            if (i19 == i26) {
                return;
            } else {
                i19++;
            }
        }
    }

    public final void k(int i16) throws JSONException {
        RecyclerView recyclerView = this.f229073b;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = (FinderStaggeredGridLayoutManager) layoutManager;
        View viewFindViewByPosition = finderStaggeredGridLayoutManager.findViewByPosition(i16);
        if (viewFindViewByPosition != null) {
            p(i16);
            boolean zB = cg2.a.f23645a.b(finderStaggeredGridLayoutManager.f7606h, viewFindViewByPosition, 0.5f);
            boolean zY = y(viewFindViewByPosition);
            if (finderStaggeredGridLayoutManager.f7606h == 0) {
                m2.j("ZehongDetach", "scroll checkAutoStopInternal ori: " + finderStaggeredGridLayoutManager.f7606h + " ThanXPercent: " + zB + " isCurPlayerView: " + zY + " pos: " + i16 + " hashCode: " + hashCode(), null);
            }
            if (zB && zY) {
                J(i16);
                m2.j(t(), "checkAutoStopInternal stop pos:" + i16 + " view:" + viewFindViewByPosition, null);
            }
        }
    }

    public final void l() throws JSONException {
        RecyclerView recyclerView = this.f229073b;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
        Iterator it = this.f229091t.b((FinderStaggeredGridLayoutManager) layoutManager, new HashSet(this.f229096y)).iterator();
        while (it.hasNext()) {
            J(((f) it.next()).f229054a);
        }
    }

    public final void m() {
        this.f229097z.clear();
    }

    public gg2.b n() {
        return new gg2.b(this.f229074c, this.f229080i, this.f229084m);
    }

    public void o() {
        androidx.lifecycle.o lifecycle;
        this.I.dead();
        dead();
        y00.i0.a(this, null, 1, null);
        this.f229097z.clear();
        HeadsetReceiver headsetReceiver = this.f229092u;
        Context context = this.f229072a;
        headsetReceiver.c(context);
        RecyclerView recyclerView = this.f229073b;
        if (recyclerView != null) {
            recyclerView.U0(this.D);
        }
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity != null && (lifecycle = mMActivity.getLifecycle()) != null) {
            lifecycle.c(this.H);
        }
        this.B.postDelayed(new y(this), 1000L);
    }

    public final void p(int i16) {
        RecyclerView recyclerView = this.f229073b;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager");
        View viewFindViewByPosition = ((FinderStaggeredGridLayoutManager) layoutManager).findViewByPosition(i16);
        if (viewFindViewByPosition != null) {
            A(i16);
            View viewFindViewById = viewFindViewByPosition.findViewById(R.id.a7s);
            viewFindViewByPosition.findViewById(R.id.i02);
            viewFindViewByPosition.findViewById(R.id.i03);
            viewFindViewByPosition.findViewById(R.id.i04);
            viewFindViewByPosition.findViewById(R.id.m3f);
            viewFindViewByPosition.findViewById(R.id.m3g);
            viewFindViewByPosition.findViewById(R.id.m3h);
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "dismissAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/live/play/PlayAudioTipsViewAdapter", "dismissAudioTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public final View q(View view) {
        if (view == null) {
            return null;
        }
        if (view.getTag(R.id.k62) != null) {
            return view;
        }
        Object parent = view.getParent();
        return q(parent instanceof View ? (View) parent : null);
    }

    public final j5 r(int i16) {
        List list = this.f229074c;
        if (list == null) {
            m2.s(t(), "getFeedByPos return for feedList:" + list, null);
            return null;
        }
        int iS = i16 - s();
        if (iS >= 0 && iS < list.size()) {
            Object obj = list.get(iS);
            if (obj instanceof j5) {
                return (j5) obj;
            }
            return null;
        }
        m2.s(t(), "getFeedByPos return for invalid pos:" + i16 + ", headerCount=" + s(), null);
        return null;
    }

    public final int s() {
        WxRecyclerAdapter wxRecyclerAdapter = this.f229080i;
        if (wxRecyclerAdapter != null) {
            return wxRecyclerAdapter.X();
        }
        return 0;
    }

    public final String t() {
        return this.f229087p + '.' + hashCode();
    }

    public final NearbyLivePreviewView u(FrameLayout frameLayout, long j16) {
        NearbyLivePreviewView nearbyLivePreviewView = (NearbyLivePreviewView) frameLayout.findViewWithTag("nearby-live-preview-view-tag");
        y72.h hVarA = y72.m.f432745a.a(j16);
        if ((nearbyLivePreviewView != null ? nearbyLivePreviewView.getPlayer() : null) == null) {
            boolean z16 = false;
            if (nearbyLivePreviewView != null && nearbyLivePreviewView.isPauseToRemovePlayer) {
                z16 = true;
            }
            if (!z16 || !hVarA.f432732b) {
                View view = (NearbyLivePreviewView) frameLayout.findViewWithTag("nearby-live-preview-view-tag");
                if (view != null) {
                    frameLayout.removeView(view);
                }
                s0 s0Var = (s0) d05.u.f207372a.e(vf2.k.class).a(s0.class);
                HashSet hashSet = s0Var.f229158d;
                NearbyLivePreviewView nearbyLivePreviewViewB3 = (NearbyLivePreviewView) ah0.v.Z(hashSet, p0.f229150d);
                if (nearbyLivePreviewViewB3 != null) {
                    m2.j("NearbyLivePlayerViewRecycler", "getOrCreate: get view success, view.hashcode = " + nearbyLivePreviewViewB3.hashCode() + " recycledViews.size = " + hashSet.size(), null);
                } else {
                    nearbyLivePreviewViewB3 = s0Var.B3();
                }
                nearbyLivePreviewViewB3.setTag("nearby-live-preview-view-tag");
                frameLayout.addView(nearbyLivePreviewViewB3);
                m2.j(t(), "getOrCreateLiveView create view:" + nearbyLivePreviewViewB3, null);
                return nearbyLivePreviewViewB3;
            }
        }
        m2.j(t(), "getOrCreateLiveView get view:" + nearbyLivePreviewView, null);
        kotlin.jvm.internal.o.d(nearbyLivePreviewView);
        return nearbyLivePreviewView;
    }

    public final void v(String str, BaseFinderFeed baseFinderFeed, boolean z16) {
        xh0.w wVar;
        m2.j(t(), "handleAutoPlayError: " + str, null);
        y72.m mVar = y72.m.f432745a;
        y72.h hVarA = mVar.a(baseFinderFeed.getItemId());
        String strT = t();
        StringBuilder sb6 = new StringBuilder("handleAutoPlayError isSameFeed: ");
        sb6.append(z16);
        sb6.append(" canReusePlayer: ");
        boolean z17 = hVarA.f432732b;
        sb6.append(z17);
        sb6.append(" feedId: ");
        sb6.append(baseFinderFeed.getItemId());
        sb6.append(' ');
        m2.j(strT, sb6.toString(), null);
        if (!z17 || z16) {
            return;
        }
        y72.j jVar = hVarA.f432733c;
        if (jVar != null && (wVar = jVar.f432761h) != null) {
            xh0.w.s(wVar, true, false, false, 6, null);
        }
        mVar.d();
    }

    public final boolean x(int i16) {
        Object next;
        Iterator it = this.f229096y.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((f) next).f229054a == i16) {
                break;
            }
        }
        return next != null;
    }

    public final boolean y(View view) {
        View viewFindViewWithTag = view.findViewWithTag("nearby-live-preview-view-tag");
        if (viewFindViewWithTag == null) {
            viewFindViewWithTag = view.findViewWithTag("nearby-video-preview-view-tag");
        }
        if (viewFindViewWithTag != null) {
            return z(viewFindViewWithTag);
        }
        return false;
    }

    public final boolean z(View view) {
        Object next;
        Iterator it = this.f229096y.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            f fVar = (f) next;
            if (kotlin.jvm.internal.o.b(fVar.f229055b, view) || kotlin.jvm.internal.o.b(fVar.f229056c, view)) {
                break;
            }
        }
        return next != null;
    }
}
