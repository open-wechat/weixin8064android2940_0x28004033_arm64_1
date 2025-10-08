package db5;

/* loaded from: classes14.dex */
public abstract class o {
    public static final String a(n nVar) {
        kotlin.jvm.internal.o.g(nVar, "<this>");
        int i16 = n.f209879a;
        if (kotlin.jvm.internal.o.b(nVar, m.f209875d)) {
            return "FillWidth";
        }
        if (kotlin.jvm.internal.o.b(nVar, m.f209874c)) {
            return "FillHeight";
        }
        if (kotlin.jvm.internal.o.b(nVar, m.f209878g)) {
            return "FillBounds";
        }
        if (kotlin.jvm.internal.o.b(nVar, m.f209873b)) {
            return "Fit";
        }
        if (kotlin.jvm.internal.o.b(nVar, m.f209872a)) {
            return "Crop";
        }
        if (kotlin.jvm.internal.o.b(nVar, m.f209876e)) {
            return "Inside";
        }
        if (kotlin.jvm.internal.o.b(nVar, m.f209877f)) {
            return "None";
        }
        return "Unknown ContentScaleCompat: " + nVar;
    }
}
