package ao0;

/* loaded from: classes6.dex */
public abstract class j0 {
    public static final float a(float f16, float f17, float f18, float f19, r flag, di5.l lVar) {
        float fB;
        kotlin.jvm.internal.o.g(flag, "flag");
        if (!(f17 - f19 <= f16 && f16 <= f19 + f17)) {
            flag.f8227e = false;
            return f18;
        }
        flag.f8227e = true;
        boolean z16 = flag.f8228f;
        float f26 = flag.f8224b;
        if (z16) {
            flag.a(f18);
            flag.c();
            if (flag.c()) {
                return f26;
            }
            flag.f8228f = false;
            fB = flag.f8225c;
            flag.f8225c = f26;
        } else {
            flag.f8228f = true;
            if (lVar != null) {
                lVar.invoke(flag);
            }
            fB = flag.b(f16, f17, f18);
            flag.f8225c = f26;
        }
        return fB;
    }
}
