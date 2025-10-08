package com.tencent.mm.feature.performance;

/* loaded from: classes11.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl0.p f63832d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(fl0.p pVar) {
        super(1);
        this.f63832d = pVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        fl0.d0 entry = (fl0.d0) obj;
        kotlin.jvm.internal.o.g(entry, "entry");
        StringBuilder sb6 = new StringBuilder();
        sb6.append(entry.f231035d);
        sb6.append(':');
        float fFloatValue = entry.f231036e.f436542a.floatValue() * 100.0f;
        kotlin.jvm.internal.o.f(this.f63832d.f231071j.f436542a, "get(...)");
        sb6.append(fi5.d.c(fFloatValue / r1.floatValue()));
        return sb6.toString();
    }
}
