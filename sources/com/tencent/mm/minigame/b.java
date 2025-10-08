package com.tencent.mm.minigame;

/* loaded from: classes6.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f64981d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str) {
        super(1);
        this.f64981d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.appbrand.task.j it = (com.tencent.mm.plugin.appbrand.task.j) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.i(), this.f64981d));
    }
}
