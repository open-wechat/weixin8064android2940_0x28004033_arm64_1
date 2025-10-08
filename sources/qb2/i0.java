package qb2;

import wq4.tr1;

/* loaded from: classes3.dex */
public final class i0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tr1 f334464d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(tr1 tr1Var) {
        super(1);
        this.f334464d = tr1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        tr1 item = (tr1) obj;
        kotlin.jvm.internal.o.g(item, "item");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(item.getString(0), this.f334464d.getString(0)));
    }
}
