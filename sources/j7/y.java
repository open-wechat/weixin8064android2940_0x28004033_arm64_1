package j7;

/* loaded from: classes14.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public final int f278037a;

    /* renamed from: b, reason: collision with root package name */
    public final long f278038b;

    public y(long j16, int i16) {
        this.f278038b = j16;
        this.f278037a = i16;
    }

    public static y a(String str, int i16, int i17, boolean z16) {
        if (i16 >= i17) {
            return null;
        }
        boolean z17 = false;
        if (z16) {
            char cCharAt = str.charAt(i16);
            if (cCharAt == '+') {
                i16++;
            } else if (cCharAt == '-') {
                z17 = true;
                i16++;
            }
        }
        long j16 = 0;
        int i18 = i16;
        while (i18 < i17) {
            char cCharAt2 = str.charAt(i18);
            if (cCharAt2 < '0' || cCharAt2 > '9') {
                break;
            }
            if (z17) {
                j16 = (j16 * 10) - (cCharAt2 - '0');
                if (j16 < -2147483648L) {
                    return null;
                }
            } else {
                j16 = (j16 * 10) + (cCharAt2 - '0');
                if (j16 > 2147483647L) {
                    return null;
                }
            }
            i18++;
        }
        if (i18 == i16) {
            return null;
        }
        return new y(j16, i18);
    }
}
