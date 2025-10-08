package com.tencent.mm.plugin.finder.live.plugin;

import android.animation.ObjectAnimator;
import android.os.Bundle;
import android.os.Looper;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.hz3;
import wq4.wo1;

/* loaded from: classes.dex */
public final class lj0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final ViewGroup f107337p;

    /* renamed from: q, reason: collision with root package name */
    public final v72.t1 f107338q;

    /* renamed from: r, reason: collision with root package name */
    public volatile int f107339r;

    /* renamed from: s, reason: collision with root package name */
    public String f107340s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f107341t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f107342u;

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f107343v;

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f107344w;

    /* renamed from: x, reason: collision with root package name */
    public ObjectAnimator f107345x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f107346y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lj0(ViewGroup rootView, aj0.c statusMonitor) {
        super(rootView, statusMonitor, null);
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107337p = rootView;
        this.f107338q = v72.t1.a(rootView);
        this.f107342u = true;
        this.f107343v = new LinkedList();
        this.f107344w = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper(), new bj0(this));
        this.f107346y = oh5.h.a(yi0.f109149d);
        K0(8);
        rootView.setOnClickListener(new xi0(this));
    }

    public static final void s1(lj0 lj0Var) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishBannerPlugin", "startLoop: " + lj0Var.f107339r, null);
        int i16 = lj0Var.f107339r + 1;
        if (i16 >= lj0Var.f107343v.size()) {
            i16 = 0;
        }
        lj0Var.f107344w.removeMessages(1);
        if (lj0Var.f107343v.size() <= 1) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWishBannerPlugin", "currentList size <=1 not need loop", null);
            lj0Var.f107342u = true;
        } else {
            lj0Var.f107344w.sendMessageDelayed(lj0Var.f107344w.obtainMessage(1, i16, 0), 5000L);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        o82.d dVar;
        kotlin.jvm.internal.o.g(status, "status");
        if (zi0.f109301a[status.ordinal()] == 1) {
            ((zd2.v6) P0(zd2.v6.class)).f444273f.observe(this, new dj0(this));
            y62.t7 t7Var = (y62.t7) T0(y62.t7.class);
            if (t7Var != null && (dVar = t7Var.f431764m) != null) {
                dVar.observe(this, new fj0(this));
            }
            this.f107338q.f379957e.setOnTouchListener(new gj0(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        t1(true);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final void t1(boolean z16) {
        this.f107339r = 0;
        if (z16 || this.f107343v.isEmpty()) {
            this.f107343v.clear();
            K0(8);
            this.f107342u = true;
            this.f107344w.removeMessages(1);
        }
        ObjectAnimator objectAnimator = this.f107345x;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    public final HashMap u1() {
        HashMap map = new HashMap();
        map.put("user_type", md2.k4.f304092a.A1() ? "1" : "2");
        String str = this.f107340s;
        if (str == null) {
            str = "";
        }
        map.put("wish_list_id", str);
        map.put("screen_type", v0() ? "2" : "1");
        int i16 = this.f107339r;
        int size = this.f107343v.size() - 1;
        if (i16 > size) {
            i16 = size;
        }
        if (i16 < 0) {
            i16 = 0;
        }
        if (((aj0) this.f107343v.get(i16)).f105984a instanceof hz3) {
            map.put("type", "1");
        } else if (((aj0) this.f107343v.get(i16)).f105984a instanceof wo1) {
            map.put("type", "2");
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void v1(com.tencent.mm.plugin.finder.live.plugin.aj0 r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.lj0.v1(com.tencent.mm.plugin.finder.live.plugin.aj0, boolean):void");
    }
}
