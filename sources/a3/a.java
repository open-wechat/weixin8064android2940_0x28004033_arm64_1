package a3;

import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f853a = new int[0];

    /* renamed from: b, reason: collision with root package name */
    public static final Object[] f854b = new Object[0];

    public static final int a(int[] iArr, int i16, int i17) {
        o.g(iArr, "<this>");
        int i18 = i16 - 1;
        int i19 = 0;
        while (i19 <= i18) {
            int i26 = (i19 + i18) >>> 1;
            int i27 = iArr[i26];
            if (i27 < i17) {
                i19 = i26 + 1;
            } else {
                if (i27 <= i17) {
                    return i26;
                }
                i18 = i26 - 1;
            }
        }
        return ~i19;
    }
}
