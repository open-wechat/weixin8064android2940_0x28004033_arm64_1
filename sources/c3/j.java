package c3;

/* loaded from: classes12.dex */
public abstract class j {
    public static final void a(String str, char[] cArr, int i16, int i17, int i18) {
        for (int i19 = i17; i19 < i18; i19++) {
            cArr[(i16 + i19) - i17] = str.charAt(i19);
        }
    }
}
