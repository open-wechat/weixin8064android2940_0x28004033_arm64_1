package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class l8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o8 f102278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f102279e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f102280f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102281g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderTimelineFeedLoader f102282h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(o8 o8Var, Object obj, boolean z16, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, FinderTimelineFeedLoader finderTimelineFeedLoader) {
        super(1);
        this.f102278d = o8Var;
        this.f102279e = obj;
        this.f102280f = z16;
        this.f102281g = n0Var;
        this.f102282h = finderTimelineFeedLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        o8 o8Var = this.f102278d;
        String tag = o8Var.getTAG();
        StringBuilder sb6 = new StringBuilder("[call] pullType=");
        p8 p8Var = (p8) this.f102279e;
        sb6.append(p8Var.f102397a);
        com.tencent.mm.sdk.platformtools.m2.j(tag, sb6.toString(), null);
        e8 e8Var = new e8(o8Var.f102377f, task);
        h32.j0 j0Var = o8Var.f102375d;
        Object obj2 = this.f102279e;
        k8 k8Var = new k8(o8Var, obj2, this.f102281g, task, this.f102282h);
        p8 p8Var2 = (p8) obj2;
        int i16 = p8Var2.f102397a;
        p8Var2.getClass();
        h32.j0.l0(j0Var, k8Var, i16, e8Var, null, false, this.f102280f, p8Var.f102398b, p8Var.f102401e, p8Var.f102402f, null, 520, null);
        return oh5.f0.f319900a;
    }
}
