package wk5;

/* loaded from: classes10.dex */
public abstract class j {
    public static final boolean a(String str) {
        for (int i16 = 0; i16 < str.length(); i16++) {
            char cCharAt = str.charAt(i16);
            if (kotlin.jvm.internal.o.i(cCharAt, 128) >= 0 || Character.isLetter(cCharAt)) {
                return true;
            }
        }
        return false;
    }
}
