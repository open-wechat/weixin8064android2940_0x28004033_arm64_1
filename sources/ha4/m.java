package ha4;

import wq4.va;

/* loaded from: classes8.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparable f260325d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Comparable comparable) {
        super(1);
        this.f260325d = comparable;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Integer.valueOf(rh5.a.b(Long.valueOf(((va) obj).f412364e), this.f260325d));
    }
}
