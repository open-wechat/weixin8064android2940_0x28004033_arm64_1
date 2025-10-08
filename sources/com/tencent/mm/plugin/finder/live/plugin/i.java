package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import wq4.al2;

/* loaded from: classes3.dex */
public abstract class i extends aj0.a implements fl0, androidx.lifecycle.y {

    /* renamed from: f */
    public final ViewGroup f106919f;

    /* renamed from: g */
    public final aj0.c f106920g;

    /* renamed from: h */
    public final al2 f106921h;

    /* renamed from: i */
    public int f106922i;

    /* renamed from: m */
    public int f106923m;

    /* renamed from: n */
    public final int f106924n;

    /* renamed from: o */
    public androidx.lifecycle.b0 f106925o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ViewGroup vg6, aj0.c liveStatus, al2 al2Var) {
        super(vg6, liveStatus);
        kotlin.jvm.internal.o.g(vg6, "vg");
        kotlin.jvm.internal.o.g(liveStatus, "liveStatus");
        this.f106919f = vg6;
        this.f106920g = liveStatus;
        this.f106921h = al2Var;
        this.f106922i = this.f3734d.getVisibility();
        this.f106923m = 65535;
        x52.nl nlVar = x52.nl.f420402a;
        this.f106924n = ((Number) ((o32.g) ((oh5.n) x52.nl.I2).getValue()).p()).intValue();
        this.f106925o = new androidx.lifecycle.b0(this);
    }

    public static void a1(i iVar, View view, String tag, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notify2ChangeCommentHeight");
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        iVar.getClass();
        kotlin.jvm.internal.o.g(tag, "tag");
        if (iVar.v0()) {
            return;
        }
        if (view != null) {
            view.post(new g(view, tag, iVar));
        } else {
            iVar.f3734d.post(new h(tag, z16, iVar));
        }
    }

    public static /* synthetic */ void o1(i iVar, String str, Object obj, int i16, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postPortraitAction");
        }
        if ((i16 & 2) != 0) {
            obj = null;
        }
        iVar.n1(str, obj);
    }

    public static /* synthetic */ void q1(i iVar, String str, Object obj, int i16, int i17, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postPortraitActionDelay");
        }
        if ((i17 & 2) != 0) {
            obj = null;
        }
        if ((i17 & 4) != 0) {
            i16 = ViewConfiguration.getJumpTapTimeout();
        }
        iVar.p1(str, obj, i16);
    }

    public void B(Bundle bundle, Object obj, long j16) {
    }

    @Override // aj0.a
    public void E0(int i16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x000a  */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void K0(int r5) {
        /*
            r4 = this;
            r4.f106922i = r5
            boolean r0 = r4.k()
            r1 = 8
            if (r0 != 0) goto Lc
        La:
            r5 = r1
            goto L43
        Lc:
            com.tencent.mm.plugin.finder.live.view.k0 r0 = r4.R0()
            android.content.Context r0 = r0.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            d05.z r2 = d05.z.f207384a
            boolean r3 = r0 instanceof androidx.appcompat.app.AppCompatActivity
            if (r3 == 0) goto L50
            androidx.appcompat.app.AppCompatActivity r0 = (androidx.appcompat.app.AppCompatActivity) r0
            d05.v r0 = r2.a(r0)
            java.lang.Class<bd2.v> r2 = bd2.v.class
            androidx.lifecycle.c1 r0 = r0.a(r2)
            bd2.v r0 = (bd2.v) r0
            boolean r0 = r0.f14521e
            if (r0 == 0) goto L38
            boolean r0 = r4.G()
            if (r0 == 0) goto L38
            goto La
        L38:
            boolean r0 = r4.o()
            if (r0 == 0) goto L43
            int r0 = r4.f106923m
            if (r0 != r1) goto L43
            goto La
        L43:
            android.view.ViewGroup r0 = r4.f3734d
            r0.setVisibility(r5)
            if (r5 != 0) goto L4f
            r5 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r5)
        L4f:
            return
        L50:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "Check failed."
            java.lang.String r0 = r0.toString()
            r5.<init>(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.i.K0(int):void");
    }

    @Override // aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        if (f.f106579a[status.ordinal()] == 1) {
            m1();
        }
    }

    @Override // aj0.a
    public void O0() {
        this.f106925o.i(androidx.lifecycle.n.DESTROYED);
    }

    public androidx.lifecycle.c1 P0(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        return S0().a(bu5);
    }

    public final void Q0() {
        Context context = R0().getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e && G()) {
            return;
        }
        if (o() && this.f106923m == 8) {
            return;
        }
        K0(this.f106922i);
    }

    public com.tencent.mm.plugin.finder.live.view.k0 R0() {
        aj0.c cVar = this.f106920g;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        return (com.tencent.mm.plugin.finder.live.view.k0) cVar;
    }

    public final tb2.e S0() {
        aj0.c cVar = this.f106920g;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        return ((com.tencent.mm.plugin.finder.live.view.k0) cVar).getBuContext();
    }

    public LiveRoomController T0(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        aj0.c cVar = this.f106920g;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        if (k0Var != null) {
            return k0Var.getController(modelClass);
        }
        return null;
    }

    public final xd2.m U0() {
        aj0.c cVar = this.f106920g;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        return ((com.tencent.mm.plugin.finder.live.view.k0) cVar).getData();
    }

    public tb2.e U2() {
        return S0();
    }

    public final qb2.dd V0() {
        return qb2.nc.f334681a.j(R0());
    }

    public i W0(Class modelClass) {
        kotlin.jvm.internal.o.g(modelClass, "modelClass");
        aj0.c cVar = this.f106920g;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        if (k0Var != null) {
            return k0Var.getPlugin(modelClass);
        }
        return null;
    }

    public com.tencent.mm.plugin.finder.live.view.k0 X0() {
        aj0.c cVar = this.f106920g;
        if (cVar instanceof com.tencent.mm.plugin.finder.live.view.k0) {
            return (com.tencent.mm.plugin.finder.live.view.k0) cVar;
        }
        return null;
    }

    public final ei0.v0 Y0() {
        aj0.c cVar = this.f106920g;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        if (k0Var != null) {
            return k0Var.getTRTCLiveCore();
        }
        return null;
    }

    public boolean Z0() {
        Context context = this.f106919f.getContext();
        if (context == null || !(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        return activity.isDestroyed() | activity.isFinishing();
    }

    public void b1(boolean z16) {
    }

    public void c1(boolean z16) {
        if (this.f106924n == 1) {
            ViewGroup viewGroup = this.f3734d;
            viewGroup.forceHasOverlappingRendering(viewGroup.hasOverlappingRendering());
        }
        if (z16) {
            K0(this.f106922i);
        }
    }

    public void d1(boolean z16) {
        if (this.f106924n == 1) {
            this.f3734d.forceHasOverlappingRendering(false);
        }
        if (z16) {
            return;
        }
        K0(this.f106922i);
    }

    public void e1(float f16) {
        if (this.f106924n == 1) {
            this.f3734d.setAlpha(f16);
        }
    }

    public void f1(Configuration configuration) {
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f106925o;
    }

    public ei0.v0 h() {
        return Y0();
    }

    public void h1(com.tencent.mm.modelbase.n1 n1Var, boolean z16) {
    }

    public void i1(Bundle bundle) {
    }

    public void j1(Bundle bundle, long j16) {
    }

    public void k1(Intent intent) {
    }

    public void l1(Bundle bundle, Object obj) {
    }

    public void m1() {
    }

    public final void n1(String action, Object obj) {
        kotlin.jvm.internal.o.g(action, "action");
        p1(action, obj, 0);
    }

    @Override // aj0.a, dj0.a
    public String name() {
        return getClass().getSimpleName() + '@' + hashCode();
    }

    public final void p1(String action, Object obj, int i16) {
        kotlin.jvm.internal.o.g(action, "action");
        ((zd2.v0) P0(zd2.v0.class)).F5 = true;
        Bundle bundle = new Bundle();
        bundle.putString("ACTION_POST_PORTRAIT", action);
        if (i16 > 0) {
            bundle.putInt("ACTION_POST_PORTRAIT_DELAY", i16);
        }
        ((zd2.v0) P0(zd2.v0.class)).f444138e2 = new xd2.i("EVENT_POST_PORTRAIT_ACTION", bundle, obj);
        R0().onPortraitAction(((zd2.v0) P0(zd2.v0.class)).X1, ((zd2.v0) P0(zd2.v0.class)).W1, bundle, obj);
    }

    @Override // aj0.a
    public void y0() {
        if (this.f106925o.f7280c == androidx.lifecycle.n.DESTROYED) {
            this.f106925o = new androidx.lifecycle.b0(this);
        }
        this.f106925o.i(androidx.lifecycle.n.RESUMED);
    }
}
