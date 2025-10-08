package qf1;

import oh5.f0;

/* loaded from: classes14.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f336478d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f336479e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f336480f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, float f16, String str) {
        super(1);
        this.f336478d = vVar;
        this.f336479e = f16;
        this.f336480f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        rf1.g it = (rf1.g) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.e(this.f336478d, this.f336479e, this.f336480f);
        return f0.f319900a;
    }
}
