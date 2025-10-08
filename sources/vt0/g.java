package vt0;

/* loaded from: classes7.dex */
public abstract class g {
    public static boolean a(rn0.q qVar) {
        int i16;
        int i17 = qVar.f347435i;
        return (i17 == 33 && ((i16 = qVar.f347438i2) == 2 || i16 == 3)) || i17 == 36;
    }

    public static boolean b(int i16, int i17) {
        return (i16 & 1) == 1 && ((i16 >> (i17 - 1)) & 1) == 1;
    }
}
