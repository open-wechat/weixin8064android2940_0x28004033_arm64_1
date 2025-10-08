package b1;

/* loaded from: classes5.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10722d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(int i16) {
        super(1);
        this.f10722d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g1 it = (g1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Integer.valueOf(it.f10681a - this.f10722d);
    }
}
