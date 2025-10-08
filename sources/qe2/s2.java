package qe2;

import wq4.tr1;

/* loaded from: classes3.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f336256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(String str) {
        super(1);
        this.f336256d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xd2.x item = (xd2.x) obj;
        kotlin.jvm.internal.o.g(item, "item");
        tr1 tr1Var = item.f422778d;
        return Boolean.valueOf(kotlin.jvm.internal.o.b(tr1Var != null ? tr1Var.getString(0) : null, this.f336256d));
    }
}
