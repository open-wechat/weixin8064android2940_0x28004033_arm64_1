package m55;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public abstract class c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final android.text.SpannableStringBuilder a(android.text.SpannableStringBuilder r11, int r12, int r13, int r14, di5.p r15) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m55.c.a(android.text.SpannableStringBuilder, int, int, int, di5.p):android.text.SpannableStringBuilder");
    }

    public static final boolean b(String str, int i16) {
        o.g(str, "str");
        if (i16 >= 0 && i16 < str.length()) {
            char cCharAt = str.charAt(i16);
            if (!Character.isHighSurrogate(cCharAt) && !Character.isLowSurrogate(cCharAt)) {
                return true;
            }
        }
        return false;
    }
}
