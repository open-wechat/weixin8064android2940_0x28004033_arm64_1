package dt;

/* loaded from: classes7.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n1 f215892d = new n1();

    public n1() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xn4.h item = (xn4.h) obj;
        kotlin.jvm.internal.o.g(item, "item");
        xn4.x xVarG = item.G();
        return Integer.valueOf((xVarG != null ? xVarG.k() : null) == null ? 0 : 1);
    }
}
