package pl5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class l {

    /* renamed from: n */
    public static final l f328514n;

    /* renamed from: o */
    public static final l f328515o;

    /* renamed from: a */
    public final boolean f328516a;

    /* renamed from: b */
    public final boolean f328517b;

    /* renamed from: c */
    public final int f328518c;

    /* renamed from: d */
    public final int f328519d;

    /* renamed from: e */
    public final boolean f328520e;

    /* renamed from: f */
    public final boolean f328521f;

    /* renamed from: g */
    public final boolean f328522g;

    /* renamed from: h */
    public final int f328523h;

    /* renamed from: i */
    public final int f328524i;

    /* renamed from: j */
    public final boolean f328525j;

    /* renamed from: k */
    public final boolean f328526k;

    /* renamed from: l */
    public final boolean f328527l;

    /* renamed from: m */
    public String f328528m;

    static {
        k kVar = new k();
        kVar.f328501a = true;
        f328514n = new l(kVar);
        k kVar2 = new k();
        kVar2.f328504d = true;
        long seconds = TimeUnit.SECONDS.toSeconds(Integer.MAX_VALUE);
        kVar2.f328503c = seconds <= 2147483647L ? (int) seconds : Integer.MAX_VALUE;
        f328515o = new l(kVar2);
    }

    public l(boolean z16, boolean z17, int i16, int i17, boolean z18, boolean z19, boolean z26, int i18, int i19, boolean z27, boolean z28, boolean z29, String str) {
        this.f328516a = z16;
        this.f328517b = z17;
        this.f328518c = i16;
        this.f328519d = i17;
        this.f328520e = z18;
        this.f328521f = z19;
        this.f328522g = z26;
        this.f328523h = i18;
        this.f328524i = i19;
        this.f328525j = z27;
        this.f328526k = z28;
        this.f328527l = z29;
        this.f328528m = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static pl5.l a(pl5.i0 r22) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pl5.l.a(pl5.i0):pl5.l");
    }

    public String toString() {
        String string = this.f328528m;
        if (string == null) {
            StringBuilder sb6 = new StringBuilder();
            if (this.f328516a) {
                sb6.append("no-cache, ");
            }
            if (this.f328517b) {
                sb6.append("no-store, ");
            }
            int i16 = this.f328518c;
            if (i16 != -1) {
                sb6.append("max-age=");
                sb6.append(i16);
                sb6.append(", ");
            }
            int i17 = this.f328519d;
            if (i17 != -1) {
                sb6.append("s-maxage=");
                sb6.append(i17);
                sb6.append(", ");
            }
            if (this.f328520e) {
                sb6.append("private, ");
            }
            if (this.f328521f) {
                sb6.append("public, ");
            }
            if (this.f328522g) {
                sb6.append("must-revalidate, ");
            }
            int i18 = this.f328523h;
            if (i18 != -1) {
                sb6.append("max-stale=");
                sb6.append(i18);
                sb6.append(", ");
            }
            int i19 = this.f328524i;
            if (i19 != -1) {
                sb6.append("min-fresh=");
                sb6.append(i19);
                sb6.append(", ");
            }
            if (this.f328525j) {
                sb6.append("only-if-cached, ");
            }
            if (this.f328526k) {
                sb6.append("no-transform, ");
            }
            if (this.f328527l) {
                sb6.append("immutable, ");
            }
            if (sb6.length() == 0) {
                string = "";
            } else {
                sb6.delete(sb6.length() - 2, sb6.length());
                string = sb6.toString();
            }
            this.f328528m = string;
        }
        return string;
    }

    public l(k kVar) {
        this.f328516a = kVar.f328501a;
        this.f328517b = kVar.f328502b;
        this.f328518c = -1;
        this.f328519d = -1;
        this.f328520e = false;
        this.f328521f = false;
        this.f328522g = false;
        this.f328523h = kVar.f328503c;
        this.f328524i = -1;
        this.f328525j = kVar.f328504d;
        this.f328526k = false;
        this.f328527l = false;
    }
}
