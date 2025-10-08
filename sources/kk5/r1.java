package kk5;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class r1 extends qk5.g {

    /* renamed from: e */
    public static final q1 f291205e = new q1(null);

    /* renamed from: f */
    public static final r1 f291206f = new r1(ph5.p0.f327427d);

    public r1(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o1 o1Var = (o1) it.next();
            ((o) o1Var).getClass();
            ki5.d tClass = kotlin.jvm.internal.i0.a(o.class);
            kotlin.jvm.internal.o.g(tClass, "tClass");
            String strD = tClass.d();
            kotlin.jvm.internal.o.d(strD);
            int iA = f291205e.a(strD);
            int iD = this.f337795d.d();
            if (iD != 0) {
                if (iD == 1) {
                    qk5.d dVar = this.f337795d;
                    kotlin.jvm.internal.o.e(dVar, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
                    qk5.c0 c0Var = (qk5.c0) dVar;
                    int i16 = c0Var.f337787e;
                    if (i16 == iA) {
                        this.f337795d = new qk5.c0(o1Var, iA);
                    } else {
                        qk5.f fVar = new qk5.f();
                        this.f337795d = fVar;
                        fVar.e(i16, c0Var.f337786d);
                    }
                }
                this.f337795d.e(iA, o1Var);
            } else {
                this.f337795d = new qk5.c0(o1Var, iA);
            }
        }
    }
}
