package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class e90 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xm2.o9 f126213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e90(xm2.o9 o9Var) {
        super(1);
        this.f126213d = o9Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 it = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[recycledVideoView] " + it + '}', null);
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it, this.f126213d));
    }
}
