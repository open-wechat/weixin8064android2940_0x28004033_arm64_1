package com.tencent.mm.plugin.finder.feed;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes9.dex */
public final class kh implements gj2.a {

    /* renamed from: d */
    public final int f101327d;

    /* renamed from: e */
    public final int f101328e;

    /* renamed from: f */
    public final int[] f101329f;

    /* renamed from: g */
    public final AtomicLong f101330g;

    /* renamed from: h */
    public final AtomicReference f101331h;

    /* renamed from: i */
    public final HashMap f101332i;

    /* renamed from: m */
    public wh f101333m;

    /* renamed from: n */
    public final oh5.g f101334n;

    /* renamed from: o */
    public final ArrayList f101335o;

    /* renamed from: p */
    public boolean f101336p;

    public kh(int i16, int i17, int[] msgTypes) {
        kotlin.jvm.internal.o.g(msgTypes, "msgTypes");
        this.f101327d = i16;
        this.f101328e = i17;
        this.f101329f = msgTypes;
        this.f101330g = new AtomicLong(0L);
        this.f101331h = new AtomicReference();
        this.f101332i = new HashMap();
        this.f101334n = oh5.h.a(new fh(this));
        this.f101335o = new ArrayList();
        this.f101336p = true;
    }

    public final void c() {
        int i16 = this.f101327d;
        int i17 = this.f101328e;
        String str = (String) ((oh5.n) this.f101334n).getValue();
        byte[] bArr = (byte[]) this.f101332i.get(Integer.valueOf(this.f101328e));
        if (bArr == null) {
            bArr = new byte[0];
        }
        ah0.v.S(new zo.a(i16, i17, str, "", com.tencent.mm.protobuf.g.b(bArr)).j(), new eh(this));
        xh.f105218a = SystemClock.uptimeMillis();
    }

    public final void e(boolean z16) {
        wh whVar = this.f101333m;
        if (whVar != null) {
            ah0.v.V(new vh(null, whVar, false, 0));
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyPresenter", "requestRefresh , " + z16, null);
        if (z16) {
            return;
        }
        c();
    }

    @Override // gj2.a
    public void onDetach() {
    }
}
