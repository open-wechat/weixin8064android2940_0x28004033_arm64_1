package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f102529d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f102530e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(Object obj, y1 y1Var) {
        super(0);
        this.f102529d = obj;
        this.f102530e = y1Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = this.f102529d;
        ((g32.n0) obj).f347690m = this.f102530e.getLifeCycleKeeper();
        return (qp2.j) obj;
    }
}
