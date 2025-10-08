package oe2;

/* loaded from: classes9.dex */
public final class a0 {
    public a0(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        String[] strArr = b0.f318893f;
        for (int i16 = 0; i16 < 4; i16++) {
            if (wk5.i0.l(str, strArr[i16], false)) {
                return true;
            }
        }
        return false;
    }
}
