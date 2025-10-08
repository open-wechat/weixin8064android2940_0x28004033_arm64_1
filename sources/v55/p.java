package v55;

import com.tencent.mm.storage.i8;

/* loaded from: classes7.dex */
public final class p {

    /* renamed from: i */
    public static final o f378948i = new o(null);

    /* renamed from: j */
    public static final p f378949j = new p(null, 0, 0, 0, "", m.f378943p, w.f378981f);

    /* renamed from: a */
    public final String f378950a;

    /* renamed from: b */
    public final long f378951b;

    /* renamed from: c */
    public final long f378952c;

    /* renamed from: d */
    public final long f378953d;

    /* renamed from: e */
    public final String f378954e;

    /* renamed from: f */
    public final m f378955f;

    /* renamed from: g */
    public final w f378956g;

    /* renamed from: h */
    public boolean f378957h;

    public p(String str, long j16, long j17, long j18, String str2, m businessType, w resType) {
        kotlin.jvm.internal.o.g(businessType, "businessType");
        kotlin.jvm.internal.o.g(resType, "resType");
        this.f378950a = str;
        this.f378951b = j16;
        this.f378952c = j17;
        this.f378953d = j18;
        this.f378954e = str2;
        this.f378955f = businessType;
        this.f378956g = resType;
        this.f378957h = c() != 0;
    }

    public static final p a(i8 i8Var, w wVar) {
        return f378948i.a(i8Var, wVar);
    }

    public static final p b(String str, long j16, long j17, long j18, String str2, m mVar, w wVar) {
        return f378948i.e(str, j16, j17, j18, str2, mVar, wVar);
    }

    public final int c() {
        if (this.f378955f == m.f378943p) {
            return -10003;
        }
        if (this.f378956g == w.f378981f) {
            return -10003;
        }
        String str = this.f378950a;
        if (str == null || str.length() == 0) {
            return -10003;
        }
        return (this.f378951b > 0 || this.f378952c > 0) ? 0 : -10003;
    }
}
