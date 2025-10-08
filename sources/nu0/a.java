package nu0;

/* loaded from: classes14.dex */
public class a implements Comparable {

    /* renamed from: d */
    public long f314673d = 0;

    /* renamed from: e */
    public long f314674e = 0;

    /* renamed from: f */
    public long f314675f = 0;

    /* renamed from: g */
    public int f314676g = 0;

    /* renamed from: h */
    public int f314677h = 0;

    /* renamed from: i */
    public int f314678i = 0;

    /* renamed from: m */
    public boolean f314679m = true;

    /* renamed from: n */
    public int f314680n = 0;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0013  */
    @Override // java.lang.Comparable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int compareTo(java.lang.Object r7) {
        /*
            r6 = this;
            nu0.a r7 = (nu0.a) r7
            long r0 = r6.f314673d
            r2 = 0
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 == 0) goto L13
            long r4 = r7.f314673d
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L11
            goto L13
        L11:
            long r0 = r0 - r4
            goto L18
        L13:
            long r0 = r6.f314674e
            long r2 = r7.f314674e
            long r0 = r0 - r2
        L18:
            int r7 = (int) r0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: nu0.a.compareTo(java.lang.Object):int");
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        int i16 = this.f314676g;
        if (i16 == 0) {
            sb6.append(String.format("server time:%s,local start time:%s,local end time:%s,[mm] pid:%s,normal execute:%s", b.c(this.f314673d), b.c(this.f314674e), b.c(this.f314675f), Integer.valueOf(this.f314677h), Boolean.valueOf(this.f314679m)));
        } else if (i16 == 1) {
            sb6.append(String.format("server time:%s,local start time:%s,local end time:%s,[push] pid:%s,network:%s,normal execute:%s", b.c(this.f314673d), b.c(this.f314674e), b.c(this.f314675f), Integer.valueOf(this.f314677h), Integer.valueOf(this.f314678i), Boolean.valueOf(this.f314679m)));
        } else if (i16 == 2) {
            sb6.append(String.format("server time:%s,local start time:%s,local end time:%s,send broadcast type(push):%s", b.c(this.f314673d), b.c(this.f314674e), b.c(this.f314675f), Integer.valueOf(this.f314680n)));
        } else if (i16 == 3) {
            sb6.append(String.format("server time:%s,local start time:%s,local end time:%s,receive broadcast type(mm):%s", b.c(this.f314673d), b.c(this.f314674e), b.c(this.f314675f), Integer.valueOf(this.f314680n)));
        } else if (i16 == 4) {
            sb6.append(String.format("server time:%s,local start time:%s,local end time:%s,delayed msg pid:%s, msg server time:%s,interval time:%s, msg server id:%s, %s", b.c(this.f314673d), b.c(this.f314674e), b.c(this.f314675f), Integer.valueOf(this.f314677h), b.c(0L), 0L, 0L, "background"));
        }
        sb6.append("\n");
        return sb6.toString();
    }
}
