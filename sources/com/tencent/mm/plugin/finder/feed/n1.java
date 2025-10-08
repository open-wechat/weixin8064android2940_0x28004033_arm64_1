package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public abstract class n1 implements gj2.a, c65.b {

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f102683d;

    /* renamed from: e, reason: collision with root package name */
    public final hi2.a1 f102684e;

    /* renamed from: f, reason: collision with root package name */
    public b2 f102685f;

    /* renamed from: g, reason: collision with root package name */
    public hi2.z1 f102686g;

    /* renamed from: h, reason: collision with root package name */
    public final dj2.f f102687h;

    public n1(MMActivity context, int i16, int i17, hi2.a1 feedLoader) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feedLoader, "feedLoader");
        this.f102683d = context;
        this.f102684e = feedLoader;
        this.f102687h = new dj2.f(context, i17);
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
    }
}
