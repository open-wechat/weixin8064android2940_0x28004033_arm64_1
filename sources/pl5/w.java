package pl5;

import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public final class w {

    /* renamed from: j */
    public static final Pattern f328643j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k */
    public static final Pattern f328644k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l */
    public static final Pattern f328645l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m */
    public static final Pattern f328646m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a */
    public final String f328647a;

    /* renamed from: b */
    public final String f328648b;

    /* renamed from: c */
    public final long f328649c;

    /* renamed from: d */
    public final String f328650d;

    /* renamed from: e */
    public final String f328651e;

    /* renamed from: f */
    public final boolean f328652f;

    /* renamed from: g */
    public final boolean f328653g;

    /* renamed from: h */
    public final boolean f328654h;

    /* renamed from: i */
    public final boolean f328655i;

    public w(String str, String str2, long j16, String str3, String str4, boolean z16, boolean z17, boolean z18, boolean z19) {
        this.f328647a = str;
        this.f328648b = str2;
        this.f328649c = j16;
        this.f328650d = str3;
        this.f328651e = str4;
        this.f328652f = z16;
        this.f328653g = z17;
        this.f328655i = z18;
        this.f328654h = z19;
    }

    public static int a(String str, int i16, int i17, boolean z16) {
        while (i16 < i17) {
            char cCharAt = str.charAt(i16);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= '\u007f' || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z16)) {
                return i16;
            }
            i16++;
        }
        return i17;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long b(java.lang.String r13, int r14, int r15) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 285
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pl5.w.b(java.lang.String, int, int):long");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return wVar.f328647a.equals(this.f328647a) && wVar.f328648b.equals(this.f328648b) && wVar.f328650d.equals(this.f328650d) && wVar.f328651e.equals(this.f328651e) && wVar.f328649c == this.f328649c && wVar.f328652f == this.f328652f && wVar.f328653g == this.f328653g && wVar.f328654h == this.f328654h && wVar.f328655i == this.f328655i;
    }

    public int hashCode() {
        int iHashCode = (((((((u5.CTRL_INDEX + this.f328647a.hashCode()) * 31) + this.f328648b.hashCode()) * 31) + this.f328650d.hashCode()) * 31) + this.f328651e.hashCode()) * 31;
        long j16 = this.f328649c;
        return ((((((((iHashCode + ((int) (j16 ^ (j16 >>> 32)))) * 31) + (!this.f328652f ? 1 : 0)) * 31) + (!this.f328653g ? 1 : 0)) * 31) + (!this.f328654h ? 1 : 0)) * 31) + (!this.f328655i ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f328647a);
        sb6.append('=');
        sb6.append(this.f328648b);
        if (this.f328654h) {
            long j16 = this.f328649c;
            if (j16 == Long.MIN_VALUE) {
                sb6.append("; max-age=0");
            } else {
                sb6.append("; expires=");
                sb6.append(((DateFormat) tl5.f.f365727a.get()).format(new Date(j16)));
            }
        }
        if (!this.f328655i) {
            sb6.append("; domain=");
            sb6.append(this.f328650d);
        }
        sb6.append("; path=");
        sb6.append(this.f328651e);
        if (this.f328652f) {
            sb6.append("; secure");
        }
        if (this.f328653g) {
            sb6.append("; httponly");
        }
        return sb6.toString();
    }
}
