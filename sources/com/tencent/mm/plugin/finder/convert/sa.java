package com.tencent.mm.plugin.finder.convert;

import android.view.View;

/* loaded from: classes2.dex */
public final class sa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f98821d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98822e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f98823f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f98824g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ od f98825h;

    public sa(View view, c75.s0 s0Var, int i16, int i17, od odVar) {
        this.f98821d = view;
        this.f98822e = s0Var;
        this.f98823f = i16;
        this.f98824g = i17;
        this.f98825h = odVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height = this.f98821d.getHeight();
        c75.s0 s0Var = this.f98822e;
        int iA = (com.tencent.mm.sdk.platformtools.d2.a(s0Var.f20431e) - this.f98823f) + height;
        StringBuilder sb6 = new StringBuilder("[openCommentDrawer] offset=");
        sb6.append(iA);
        sb6.append(" itemBottom=");
        sb6.append(this.f98824g);
        sb6.append(" recyclerViewBottom=");
        od odVar = this.f98825h;
        sb6.append(odVar.G.bottom);
        sb6.append(" editLayoutHeight=");
        sb6.append(height);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", sb6.toString(), null);
        if (iA > 0) {
            ym2.b0 b0Var = odVar.f98484f.getP().f424997n;
            if (b0Var != null) {
                ym2.b0.M(b0Var, "openCommentDrawer", true, false, 4, null);
            }
            s0Var.l().smoothScrollBy(0, iA);
        }
    }
}
