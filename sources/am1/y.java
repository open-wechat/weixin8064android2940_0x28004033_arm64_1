package am1;

/* loaded from: classes12.dex */
public final class y {
    public y(kotlin.jvm.internal.i iVar) {
    }

    public final k0 a(int i16) {
        if (!(i16 >= 0 && i16 < 8)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (i16 == 0) {
            return k0.f4372e;
        }
        if (i16 == 1) {
            return k0.f4373f;
        }
        if (2 <= i16 && i16 < 5) {
            return k0.f4374g;
        }
        if (i16 == 5) {
            return k0.f4375h;
        }
        if (6 <= i16 && i16 < 8) {
            return k0.f4376i;
        }
        throw new IllegalStateException("Invalid index".toString());
    }
}
