package db5;

/* loaded from: classes14.dex */
public abstract class c {
    public static final String a(b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        int i16 = b.f209847a;
        if (kotlin.jvm.internal.o.b(bVar, a.f209837a)) {
            return "TopStart";
        }
        if (kotlin.jvm.internal.o.b(bVar, a.f209838b)) {
            return "TopCenter";
        }
        if (kotlin.jvm.internal.o.b(bVar, a.f209839c)) {
            return "TopEnd";
        }
        if (kotlin.jvm.internal.o.b(bVar, a.f209840d)) {
            return "CenterStart";
        }
        if (kotlin.jvm.internal.o.b(bVar, a.f209841e)) {
            return "Center";
        }
        if (kotlin.jvm.internal.o.b(bVar, a.f209842f)) {
            return "CenterEnd";
        }
        if (kotlin.jvm.internal.o.b(bVar, a.f209843g)) {
            return "BottomStart";
        }
        if (kotlin.jvm.internal.o.b(bVar, a.f209844h)) {
            return "BottomCenter";
        }
        if (kotlin.jvm.internal.o.b(bVar, a.f209845i)) {
            return "BottomEnd";
        }
        return "Unknown AlignmentCompat: " + bVar;
    }

    public static final boolean b(b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        int i16 = b.f209847a;
        return kotlin.jvm.internal.o.b(bVar, a.f209843g) || kotlin.jvm.internal.o.b(bVar, a.f209844h) || kotlin.jvm.internal.o.b(bVar, a.f209845i);
    }

    public static final boolean c(b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        int i16 = b.f209847a;
        return kotlin.jvm.internal.o.b(bVar, a.f209839c) || kotlin.jvm.internal.o.b(bVar, a.f209842f) || kotlin.jvm.internal.o.b(bVar, a.f209845i);
    }

    public static final boolean d(b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        int i16 = b.f209847a;
        return kotlin.jvm.internal.o.b(bVar, a.f209837a) || kotlin.jvm.internal.o.b(bVar, a.f209840d) || kotlin.jvm.internal.o.b(bVar, a.f209843g);
    }

    public static final boolean e(b bVar) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        int i16 = b.f209847a;
        return kotlin.jvm.internal.o.b(bVar, a.f209837a) || kotlin.jvm.internal.o.b(bVar, a.f209838b) || kotlin.jvm.internal.o.b(bVar, a.f209839c);
    }

    public static final b f(b bVar, Boolean bool) {
        kotlin.jvm.internal.o.g(bVar, "<this>");
        if (bool != null && !bool.booleanValue()) {
            return bVar;
        }
        int i16 = b.f209847a;
        b bVar2 = a.f209837a;
        boolean zB = kotlin.jvm.internal.o.b(bVar, bVar2);
        b bVar3 = a.f209839c;
        if (!zB) {
            b bVar4 = a.f209838b;
            if (!kotlin.jvm.internal.o.b(bVar, bVar4)) {
                if (!kotlin.jvm.internal.o.b(bVar, bVar3)) {
                    bVar2 = a.f209840d;
                    boolean zB2 = kotlin.jvm.internal.o.b(bVar, bVar2);
                    bVar3 = a.f209842f;
                    if (!zB2) {
                        bVar4 = a.f209841e;
                        if (!kotlin.jvm.internal.o.b(bVar, bVar4)) {
                            if (!kotlin.jvm.internal.o.b(bVar, bVar3)) {
                                bVar2 = a.f209843g;
                                boolean zB3 = kotlin.jvm.internal.o.b(bVar, bVar2);
                                bVar3 = a.f209845i;
                                if (!zB3) {
                                    bVar4 = a.f209844h;
                                    if (!kotlin.jvm.internal.o.b(bVar, bVar4)) {
                                        if (!kotlin.jvm.internal.o.b(bVar, bVar3)) {
                                            return bVar;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return bVar2;
            }
            return bVar4;
        }
        return bVar3;
    }
}
