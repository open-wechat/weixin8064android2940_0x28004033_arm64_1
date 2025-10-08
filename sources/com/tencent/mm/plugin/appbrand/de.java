package com.tencent.mm.plugin.appbrand;

/* loaded from: classes8.dex */
public final class de extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ ee f73156d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(ee eeVar) {
        super(1);
        this.f73156d = eeVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        je.k lifecycle = (je.k) obj;
        kotlin.jvm.internal.o.g(lifecycle, "$this$lifecycle");
        ee eeVar = this.f73156d;
        be beVar = new be(eeVar);
        lifecycle.f279559e.put(r11.b.FOREGROUND, beVar);
        lifecycle.b(new ce(eeVar));
        return oh5.f0.f319900a;
    }
}
