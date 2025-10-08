package v0;

/* loaded from: classes12.dex */
public abstract class p {
    public static o0 a(f0 animation, i1 i1Var, long j16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i1Var = i1.Restart;
        }
        i1 repeatMode = i1Var;
        if ((i16 & 4) != 0) {
            j16 = 0;
        }
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(repeatMode, "repeatMode");
        return new o0(animation, repeatMode, j16, null);
    }

    public static final c1 b(di5.l init) {
        kotlin.jvm.internal.o.g(init, "init");
        b1 b1Var = new b1();
        init.invoke(b1Var);
        return new c1(b1Var);
    }

    public static o1 c(float f16, float f17, Object obj, int i16, Object obj2) {
        if ((i16 & 1) != 0) {
            f16 = 1.0f;
        }
        if ((i16 & 2) != 0) {
            f17 = 1500.0f;
        }
        if ((i16 & 4) != 0) {
            obj = null;
        }
        return new o1(f16, f17, obj);
    }

    public static u2 d(int i16, int i17, g0 easing, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            i16 = 300;
        }
        if ((i18 & 2) != 0) {
            i17 = 0;
        }
        if ((i18 & 4) != 0) {
            easing = i0.f377475a;
        }
        kotlin.jvm.internal.o.g(easing, "easing");
        return new u2(i16, i17, easing);
    }
}
