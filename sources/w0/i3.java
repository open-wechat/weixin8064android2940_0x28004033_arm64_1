package w0;

/* loaded from: classes12.dex */
public abstract class i3 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f387933a = 30;

    /* renamed from: b, reason: collision with root package name */
    public static final v1.t f387934b;

    /* renamed from: c, reason: collision with root package name */
    public static final v1.t f387935c;

    static {
        int i16 = v1.t.f377779a1;
        v1.p pVar = v1.p.f377778d;
        f387934b = x1.d.a(pVar, new z2());
        f387935c = x1.d.a(pVar, new a3());
    }

    public static final void a(long j16, boolean z16) {
        if (z16) {
            if (!(i3.c.g(j16) != Integer.MAX_VALUE)) {
                throw new IllegalStateException("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        } else {
            if (!(i3.c.h(j16) != Integer.MAX_VALUE)) {
                throw new IllegalStateException("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There are could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.".toString());
            }
        }
    }

    public static final v1.t b(v1.t tVar, boolean z16) {
        kotlin.jvm.internal.o.g(tVar, "<this>");
        return tVar.p(z16 ? f387935c : f387934b);
    }
}
