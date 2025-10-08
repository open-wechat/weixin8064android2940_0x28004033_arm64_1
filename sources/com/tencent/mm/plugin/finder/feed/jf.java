package com.tencent.mm.plugin.finder.feed;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.floatball.FinderLiveFeedMiniView;
import com.tencent.mm.plugin.finder.live.mic.voiceroom.LiveVoiceRoomLayoutView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.view.ratio.RatioLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import wq4.v61;

/* loaded from: classes3.dex */
public final class jf {
    public l92.d A;
    public ib2.f B;
    public di5.a C;
    public RatioLayout D;
    public LiveVoiceRoomLayoutView E;
    public int F;
    public int G;
    public int H;
    public int I;

    /* renamed from: J */
    public View f101198J;
    public v61 K;
    public boolean L;
    public WeakReference M;
    public boolean N;

    /* renamed from: a */
    public final qf f101199a;

    /* renamed from: b */
    public final int f101200b;

    /* renamed from: c */
    public final di5.l f101201c;

    /* renamed from: d */
    public final di5.l f101202d;

    /* renamed from: e */
    public final String f101203e;

    /* renamed from: f */
    public final HashMap f101204f;

    /* renamed from: g */
    public final ConcurrentHashMap f101205g;

    /* renamed from: h */
    public FeedData f101206h;

    /* renamed from: i */
    public LinkedList f101207i;

    /* renamed from: j */
    public final rf f101208j;

    /* renamed from: k */
    public l52.v f101209k;

    /* renamed from: l */
    public boolean f101210l;

    /* renamed from: m */
    public final j10 f101211m;

    /* renamed from: n */
    public final wa2.k0 f101212n;

    /* renamed from: o */
    public final oh5.g f101213o;

    /* renamed from: p */
    public sd2.g f101214p;

    /* renamed from: q */
    public final wf f101215q;

    /* renamed from: r */
    public int f101216r;

    /* renamed from: s */
    public ArrayList f101217s;

    /* renamed from: t */
    public Point f101218t;

    /* renamed from: u */
    public Point f101219u;

    /* renamed from: v */
    public String f101220v;

    /* renamed from: w */
    public String f101221w;

    /* renamed from: x */
    public final List f101222x;

    /* renamed from: y */
    public final List f101223y;

    /* renamed from: z */
    public be2.a f101224z;

    public jf(qf decorator, int i16, di5.l lVar, di5.l lVar2) {
        kotlin.jvm.internal.o.g(decorator, "decorator");
        this.f101199a = decorator;
        this.f101200b = i16;
        this.f101201c = lVar;
        this.f101202d = lVar2;
        this.f101203e = "FinderLiveFeedCoverAdapter_" + hashCode();
        HashMap map = new HashMap();
        for (int i17 = 1; i17 < 10; i17++) {
            map.put(Integer.valueOf(i17), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lzi, Integer.valueOf(i17)));
        }
        this.f101204f = map;
        this.f101205g = new ConcurrentHashMap();
        this.f101207i = new LinkedList();
        this.f101208j = new rf(this.f101200b);
        cf cfVar = new cf(this);
        this.f101211m = cfVar;
        this.f101212n = new bf(this);
        this.f101213o = oh5.h.a(new Cif(this));
        this.f101215q = new wf(cfVar, this.f101200b);
        this.f101217s = new ArrayList();
        this.f101218t = new Point(0, 0);
        this.f101219u = new Point(0, 0);
        this.f101220v = "";
        this.f101221w = "";
        this.f101222x = Collections.synchronizedList(new ArrayList());
        this.f101223y = Collections.synchronizedList(new ArrayList());
        this.f101224z = be2.a.f14702f;
    }

    public final void a() {
        View view;
        boolean z16 = this.L;
        if (z16) {
            if (!this.N) {
                b();
                return;
            }
            if (z16) {
                WeakReference weakReference = this.M;
                FinderLiveFeedMiniView finderLiveFeedMiniView = weakReference != null ? (FinderLiveFeedMiniView) weakReference.get() : null;
                com.tencent.mm.sdk.platformtools.m2.j(this.f101203e, "attachKTVOutPreviewToMinimizeContainer:" + finderLiveFeedMiniView, null);
                if (finderLiveFeedMiniView == null) {
                    return;
                }
                sd2.g gVar = this.f101214p;
                if ((gVar != null ? gVar.f() : null) instanceof q92.l) {
                    sd2.g gVar2 = this.f101214p;
                    q92.l lVarF = gVar2 != null ? gVar2.f() : null;
                    kotlin.jvm.internal.o.e(lVarF, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.core.KTVFeedContentServiceCore");
                    b92.k1 k1Var = lVarF.f333928i;
                    if (k1Var != null) {
                        view = k1Var.f13216b;
                        kotlin.jvm.internal.o.d(view);
                    } else {
                        view = null;
                    }
                    if (kotlin.jvm.internal.o.b(view != null ? view.getParent() : null, finderLiveFeedMiniView.getF105483d())) {
                        return;
                    }
                    ViewParent parent = view != null ? view.getParent() : null;
                    ViewGroup viewGroup = parent instanceof ViewGroup ? parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(view);
                    }
                    finderLiveFeedMiniView.getF105483d().addView(view, new ViewGroup.LayoutParams(-1, -1));
                }
            }
        }
    }

    public final void b() {
        View view;
        WeakReference weakReference = this.M;
        FinderLiveFeedMiniView finderLiveFeedMiniView = weakReference != null ? (FinderLiveFeedMiniView) weakReference.get() : null;
        String str = this.f101203e;
        com.tencent.mm.sdk.platformtools.m2.j(str, "deAttachKTVOutPreviewFromMinimizeContainer:" + finderLiveFeedMiniView, null);
        if (finderLiveFeedMiniView == null) {
            return;
        }
        sd2.g gVar = this.f101214p;
        if ((gVar != null ? gVar.f() : null) instanceof q92.l) {
            sd2.g gVar2 = this.f101214p;
            q92.l lVarF = gVar2 != null ? gVar2.f() : null;
            kotlin.jvm.internal.o.e(lVarF, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.core.KTVFeedContentServiceCore");
            b92.k1 k1Var = lVarF.f333928i;
            if (k1Var != null) {
                view = k1Var.f13216b;
                kotlin.jvm.internal.o.d(view);
            } else {
                view = null;
            }
            if (kotlin.jvm.internal.o.b(view != null ? view.getParent() : null, finderLiveFeedMiniView.getF105483d())) {
                finderLiveFeedMiniView.getF105483d().removeView(view);
                return;
            }
            StringBuilder sb6 = new StringBuilder("ktvOutPreviewView.parent:");
            sb6.append(view != null ? view.getParent() : null);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        }
    }

    public final wa2.p0 c() {
        return (wa2.p0) ((oh5.n) this.f101213o).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:410:0x0271  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(wq4.mz3 r33) {
        /*
            Method dump skipped, instructions count: 887
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.jf.d(wq4.mz3):void");
    }

    public final void e(boolean z16, String userId) {
        kotlin.jvm.internal.o.g(userId, "userId");
        if (this.F == 0) {
            int i16 = 0;
            if (this.L) {
                l52.v vVar = this.f101209k;
                if (vVar != null) {
                    if (vVar.f13006a != null) {
                        int childCount = vVar.d().getChildCount();
                        while (i16 < childCount) {
                            if (vVar.d().getChildAt(i16) instanceof ib2.e) {
                                View childAt = vVar.d().getChildAt(i16);
                                kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.widget.preview.FinderLiveMicCommonPreviewWidget");
                                ib2.e eVar = (ib2.e) childAt;
                                if (kotlin.jvm.internal.o.b(eVar.getBindSdkUserId(), userId)) {
                                    eVar.f(z16);
                                }
                            }
                            i16++;
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedCoverRatioAdapter", "onAnchorAudioChange layout isInitialized = false", null);
                    }
                }
            } else {
                rf rfVar = this.f101208j;
                rfVar.getClass();
                if (rfVar.f13006a != null) {
                    int childCount2 = rfVar.d().getChildCount();
                    while (i16 < childCount2) {
                        if (rfVar.d().getChildAt(i16) instanceof ib2.e) {
                            View childAt2 = rfVar.d().getChildAt(i16);
                            kotlin.jvm.internal.o.e(childAt2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.mic.widget.preview.FinderLiveMicCommonPreviewWidget");
                            ib2.e eVar2 = (ib2.e) childAt2;
                            if (kotlin.jvm.internal.o.b(eVar2.getBindSdkUserId(), userId)) {
                                eVar2.f(z16);
                            }
                        }
                        i16++;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveFeedCoverRatioAdapter", "onAnchorAudioChange layout isInitialized = false", null);
                }
            }
            this.f101205g.put(userId, Boolean.valueOf(z16));
        }
    }

    public final void f(View view, HashMap map, int i16, int i17, int i18, int i19) {
        if (i19 == 4) {
            view.setBackground(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.drawable.cnf));
            return;
        }
        if (i19 == 5 || i19 == 6) {
            view.setBackground(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.drawable.cpw));
            return;
        }
        boolean z16 = false;
        if ((i16 == 0 && (i18 == 2 || i18 == 1 || i18 == 2)) || i16 == 2) {
            b32.g gVar = b32.h.f11556a;
            xd2.p pVar = (xd2.p) map.get(this.f101220v);
            b32.s1 s1VarB = gVar.b(pVar != null ? pVar.f422721c : null);
            if (s1VarB != null) {
                md2.k4.f304092a.l(view, s1VarB.I0());
                return;
            }
            return;
        }
        pp2.sa saVar = this.f101199a.f102982w;
        if (saVar != null && saVar.a()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        view.setBackground(null);
    }
}
