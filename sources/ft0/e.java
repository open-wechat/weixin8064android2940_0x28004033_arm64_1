package ft0;

import a1.q0;

/* loaded from: classes12.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final e f233319d = new e();

    public e() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r layout = (r) obj;
        s item = (s) obj2;
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(item, "item");
        return Integer.valueOf((((layout.e() + 0) - ((q0) ((d) item).f233318a).f298d) / 2) + 0);
    }
}
