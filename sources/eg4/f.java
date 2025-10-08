package eg4;

/* loaded from: classes10.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    public final int f221201a;

    /* renamed from: b, reason: collision with root package name */
    public final String f221202b;

    public f(int i16, String str) {
        this.f221201a = i16;
        this.f221202b = str;
    }

    public static f a(int i16) {
        return b(i16, "");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static eg4.f b(int r4, java.lang.String r5) {
        /*
            r0 = -15001(0xffffffffffffc567, float:NaN)
            r1 = 2131780913(0x7f106531, float:1.9193425E38)
            if (r4 > r0) goto L9
        L7:
            r0 = r4
            goto L53
        L9:
            if (r4 == 0) goto L4f
            r0 = 1
            if (r4 == r0) goto L4b
            r0 = 3
            if (r4 == r0) goto L48
            r2 = 6
            if (r4 == r2) goto L42
            r3 = 7
            if (r4 == r3) goto L4b
            r3 = 8
            if (r4 == r3) goto L3e
            switch(r4) {
                case 103: goto L37;
                case 104: goto L37;
                case 105: goto L48;
                case 106: goto L35;
                default: goto L1e;
            }
        L1e:
            switch(r4) {
                case 109: goto L31;
                case 110: goto L2d;
                case 111: goto L29;
                case 112: goto L25;
                case 113: goto L7;
                default: goto L21;
            }
        L21:
            switch(r4) {
                case 100000001: goto L35;
                case 100000002: goto L37;
                default: goto L24;
            }
        L24:
            goto L35
        L25:
            r1 = 2131780916(0x7f106534, float:1.919343E38)
            goto L7
        L29:
            r1 = 2131780918(0x7f106536, float:1.9193435E38)
            goto L7
        L2d:
            r1 = 2131780917(0x7f106535, float:1.9193433E38)
            goto L7
        L31:
            r1 = 2131780915(0x7f106533, float:1.9193429E38)
            goto L7
        L35:
            r0 = r2
            goto L53
        L37:
            r0 = 100000002(0x5f5e102, float:2.3122344E-35)
            r1 = 2131780910(0x7f10652e, float:1.9193419E38)
            goto L53
        L3e:
            r1 = 2131780911(0x7f10652f, float:1.919342E38)
            goto L7
        L42:
            eg4.f r4 = new eg4.f
            r4.<init>(r2, r5)
            return r4
        L48:
            java.lang.String r5 = "Google Play not install"
            goto L53
        L4b:
            r1 = 2131780914(0x7f106532, float:1.9193427E38)
            goto L7
        L4f:
            r1 = 2131780912(0x7f106530, float:1.9193423E38)
            goto L7
        L53:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "code : "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r4 = ", errMsg : "
            r2.append(r4)
            r2.append(r5)
            java.lang.String r4 = ", convert to errCode : "
            r2.append(r4)
            r2.append(r0)
            java.lang.String r4 = r2.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.IapResult"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r4 == 0) goto L89
            eg4.f r4 = new eg4.f
            android.content.Context r5 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r5 = r5.getString(r1)
            r4.<init>(r0, r5)
            return r4
        L89:
            eg4.f r4 = new eg4.f
            r4.<init>(r0, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: eg4.f.b(int, java.lang.String):eg4.f");
    }

    public boolean c() {
        int i16 = this.f221201a;
        if (!(i16 == 0)) {
            if (!(i16 == 104 || i16 == 100000002)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "IapResult: " + this.f221202b;
    }
}
