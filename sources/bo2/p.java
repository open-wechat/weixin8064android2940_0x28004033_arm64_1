package bo2;

import oh5.f0;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f17199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f17200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f17201f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, float f16, String str) {
        super(1);
        this.f17199d = qVar;
        this.f17200e = f16;
        this.f17201f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        co2.i it = (co2.i) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.g(this.f17199d, this.f17200e, this.f17201f);
        return f0.f319900a;
    }
}
