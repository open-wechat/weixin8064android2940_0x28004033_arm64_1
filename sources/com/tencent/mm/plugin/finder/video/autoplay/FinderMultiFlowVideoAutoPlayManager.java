package com.tencent.mm.plugin.finder.video.autoplay;

import android.graphics.Rect;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import d05.z;
import h42.a;
import h42.d;
import h42.x;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import t52.c;
import ym2.b0;
import ym2.q;
import ym2.s;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/finder/video/autoplay/FinderMultiFlowVideoAutoPlayManager;", "Lh42/d;", "Lym2/b0;", "Lt52/c;", "Lcom/tencent/mm/ui/MMFragmentActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/tencent/mm/plugin/finder/viewmodel/component/ia0;", "recycler", "", "tabType", "<init>", "(Lcom/tencent/mm/ui/MMFragmentActivity;Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/plugin/finder/viewmodel/component/ia0;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMultiFlowVideoAutoPlayManager extends d implements b0, c {

    /* renamed from: g, reason: collision with root package name */
    public final MMFragmentActivity f122986g;

    /* renamed from: h, reason: collision with root package name */
    public final RecyclerView f122987h;

    /* renamed from: i, reason: collision with root package name */
    public final ia0 f122988i;

    /* renamed from: m, reason: collision with root package name */
    public final int f122989m;

    /* renamed from: n, reason: collision with root package name */
    public final q3 f122990n;

    /* renamed from: o, reason: collision with root package name */
    public final HashMap f122991o;

    /* renamed from: p, reason: collision with root package name */
    public final HashSet f122992p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f122993q;

    /* renamed from: r, reason: collision with root package name */
    public FinderVideoLayout f122994r;

    /* renamed from: s, reason: collision with root package name */
    public long f122995s;

    /* renamed from: t, reason: collision with root package name */
    public final int[] f122996t;

    /* renamed from: u, reason: collision with root package name */
    public final Rect f122997u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f122998v;

    public FinderMultiFlowVideoAutoPlayManager(MMFragmentActivity activity, RecyclerView recyclerView, ia0 recycler, int i16) {
        o.g(activity, "activity");
        o.g(recyclerView, "recyclerView");
        o.g(recycler, "recycler");
        this.f122986g = activity;
        this.f122987h = recyclerView;
        this.f122988i = recycler;
        this.f122989m = i16;
        this.f122990n = new q3(Looper.getMainLooper(), new q(this));
        this.f122991o = new HashMap();
        this.f122992p = new HashSet();
        this.f122996t = new int[2];
        this.f122997u = new Rect();
    }

    @Override // ym2.b0
    public void J(boolean z16) {
    }

    @Override // ym2.b0
    public void f0(String source) {
        o.g(source, "source");
        q3 q3Var = this.f122990n;
        q3Var.removeMessages(1);
        q3Var.sendEmptyMessage(1);
    }

    @Override // ym2.b0
    public void k() {
        MMFragmentActivity activity = this.f122986g;
        k0(activity, this);
        o.g(activity, "activity");
        h42.c cVarL3 = ((jz) z.f207384a.a(activity).a(jz.class)).L3(this.f122989m);
        if (cVarL3 != null) {
            cVarL3.a(this);
        }
        q3 q3Var = this.f122990n;
        if (!q3Var.hasMessages(1)) {
            q3Var.sendEmptyMessageDelayed(1, 500L);
        }
        a20 a20Var = a20.f118939a;
        if (((Number) ((g) ((n) a20.f119127m8).getValue()).p()).intValue() == 1) {
            View decorView = activity.getWindow().getDecorView();
            o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
            View view = new View(activity);
            view.setBackgroundColor(-16711936);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 4);
            this.f122987h.post(new s(this, layoutParams));
            view.setLayoutParams(layoutParams);
            ((FrameLayout) decorView).addView(view);
        }
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, a event) {
        o.g(dispatcher, "dispatcher");
        o.g(event, "event");
        if (!(event instanceof x)) {
            return false;
        }
        int i16 = ((x) event).f258985d;
        return i16 == 0 || i16 == 5 || i16 == 11;
    }

    @Override // h42.d
    public void n0(a ev5) {
        o.g(ev5, "ev");
        if (ev5 instanceof x) {
            x xVar = (x) ev5;
            if (xVar.f258988g != xVar.f258986e) {
                this.f122990n.sendEmptyMessage(1);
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
        HashSet hashSet = this.f122992p;
        sb6.append(hashSet.size());
        sb6.append(" unLockAfterCheck=");
        sb6.append(z17);
        m2.j("Finder.MultiFlowVideoAutoPlayManager", sb6.toString(), null);
        if (z16) {
            hashSet.add(scene);
            this.f122993q = true;
        } else {
            hashSet.remove(scene);
            if (hashSet.size() <= 0) {
                this.f122993q = false;
            }
        }
        q3 q3Var = this.f122990n;
        q3Var.removeMessages(1);
        if (this.f122993q || !z17) {
            return;
        }
        q3Var.sendEmptyMessage(1);
    }

    @Override // h42.d
    public void o0() {
        this.f122990n.removeCallbacksAndMessages(null);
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
        this.f122998v = false;
        this.f122990n.removeMessages(1);
        r0(null);
    }

    @Override // t52.c
    public void onResume(y var1) {
        o.g(var1, "var1");
        this.f122998v = true;
        this.f122990n.sendEmptyMessage(1);
    }

    @Override // t52.c
    public void onStart(y var1) {
        o.g(var1, "var1");
    }

    @Override // t52.c
    public void onStop(y var1) {
        o.g(var1, "var1");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r0(androidx.recyclerview.widget.h3 r4) {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.view.ek r0 = com.tencent.mm.plugin.finder.view.fk.E
            com.tencent.mm.ui.MMFragmentActivity r1 = r3.f122986g
            boolean r0 = r0.a(r1)
            r2 = 0
            if (r0 != 0) goto L47
            com.tencent.mm.plugin.finder.view.x2 r0 = com.tencent.mm.plugin.finder.view.y2.f125356a
            boolean r0 = r0.a(r1)
            if (r0 != 0) goto L47
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "isHalfScreenLandingPageShowing:"
            r0.<init>(r1)
            boolean r1 = rs3.i.f349220b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "AdHalfScreenLandingPageState"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r2)
            boolean r0 = rs3.i.f349220b
            if (r0 != 0) goto L47
            boolean r0 = cp.a.f204708b
            if (r0 != 0) goto L47
            boolean r0 = cp.a.f204709c
            if (r0 != 0) goto L47
            java.lang.Class<pp2.f5> r0 = pp2.f5.class
            bv4.m r0 = bv4.n0.c(r0)
            pp2.f5 r0 = (pp2.f5) r0
            dz0.w6 r0 = (dz0.w6) r0
            boolean r0 = r0.Re()
            if (r0 == 0) goto L45
            goto L47
        L45:
            r0 = 0
            goto L48
        L47:
            r0 = 1
        L48:
            if (r0 == 0) goto L4b
            return
        L4b:
            if (r4 == 0) goto L5b
            android.view.View r4 = r4.itemView
            if (r4 == 0) goto L5b
            r0 = 2131304498(0x7f092032, float:1.822714E38)
            android.view.View r4 = r4.findViewById(r0)
            r2 = r4
            com.tencent.mm.plugin.finder.video.FinderVideoLayout r2 = (com.tencent.mm.plugin.finder.video.FinderVideoLayout) r2
        L5b:
            ym2.r r4 = new ym2.r
            r4.<init>(r2)
            com.tencent.mm.plugin.finder.viewmodel.component.ia0 r0 = r3.f122988i
            com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler r0 = (com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler) r0
            r0.N3(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.video.autoplay.FinderMultiFlowVideoAutoPlayManager.r0(androidx.recyclerview.widget.h3):void");
    }
}
