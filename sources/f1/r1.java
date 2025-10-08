package f1;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class r1 implements o2.s0 {

    /* renamed from: a */
    public static final r1 f225278a = new r1();

    @Override // o2.s0
    public int a(o2.u uVar, List list, int i16) {
        return o2.r0.d(this, uVar, list, i16);
    }

    @Override // o2.s0
    public final o2.t0 b(o2.w0 Layout, List children, long j16) {
        kotlin.jvm.internal.o.g(Layout, "$this$Layout");
        kotlin.jvm.internal.o.g(children, "children");
        ArrayList arrayList = new ArrayList(children.size());
        int size = children.size();
        for (int i16 = 0; i16 < size; i16++) {
            arrayList.add(((o2.q0) children.get(i16)).p(j16));
        }
        return o2.u0.b(Layout, i3.c.h(j16), i3.c.g(j16), null, new q1(arrayList), 4, null);
    }

    @Override // o2.s0
    public int c(o2.u uVar, List list, int i16) {
        return o2.r0.a(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int d(o2.u uVar, List list, int i16) {
        return o2.r0.c(this, uVar, list, i16);
    }

    @Override // o2.s0
    public int e(o2.u uVar, List list, int i16) {
        return o2.r0.b(this, uVar, list, i16);
    }
}
