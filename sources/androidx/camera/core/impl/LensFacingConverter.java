package androidx.camera.core.impl;

/* loaded from: classes.dex */
public class LensFacingConverter {
    private LensFacingConverter() {
    }

    public static String nameOf(int i16) {
        if (i16 == 0) {
            return "FRONT";
        }
        if (i16 == 1) {
            return "BACK";
        }
        throw new IllegalArgumentException("Unknown lens facing " + i16);
    }

    public static int valueOf(String str) {
        if (str == null) {
            throw new NullPointerException("name cannot be null");
        }
        if (str.equals("BACK")) {
            return 1;
        }
        if (str.equals("FRONT")) {
            return 0;
        }
        throw new IllegalArgumentException("Unknown len facing name ".concat(str));
    }

    public static Integer[] values() {
        return new Integer[]{0, 1};
    }
}
