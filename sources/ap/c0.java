package ap;

/* loaded from: classes2.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f8332d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.q f8333e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f8334f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f8335g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f8336h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f8337i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f8338m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f8339n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(kotlin.jvm.internal.f0 f0Var, di5.q qVar, String str, int i16, di5.l lVar, String str2, int i17, androidx.lifecycle.y yVar) {
        super(1);
        this.f8332d = f0Var;
        this.f8333e = qVar;
        this.f8334f = str;
        this.f8335g = i16;
        this.f8336h = lVar;
        this.f8337i = str2;
        this.f8338m = i17;
        this.f8339n = yVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r11) {
        /*
            r10 = this;
            com.tencent.mm.modelbase.f r11 = (com.tencent.mm.modelbase.f) r11
            kotlin.jvm.internal.f0 r4 = r10.f8332d
            int r0 = r4.f292775d
            int r0 = r0 + (-1)
            r4.f292775d = r0
            r0 = 0
            if (r11 == 0) goto L12
            com.tencent.mm.protobuf.f r1 = r11.f66523d
            wq4.qs2 r1 = (wq4.qs2) r1
            goto L13
        L12:
            r1 = r0
        L13:
            if (r11 == 0) goto L1d
            boolean r2 = r11.b()
            r3 = 1
            if (r2 != r3) goto L1d
            goto L1e
        L1d:
            r3 = 0
        L1e:
            oh5.f0 r9 = oh5.f0.f319900a
            di5.l r2 = r10.f8336h
            if (r3 == 0) goto L7d
            if (r1 == 0) goto L7d
            r11 = 4
            boolean r11 = r1.getBoolean(r11)
            java.lang.String r3 = "requestFinderUploadHeadImg"
            if (r11 == 0) goto L56
            di5.q r11 = r10.f8333e
            if (r11 == 0) goto L3e
            int r2 = r10.f8335g
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.String r4 = r10.f8334f
            r11.invoke(r1, r4, r2)
        L3e:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r2 = "upload completed "
            r11.<init>(r2)
            r2 = 3
            java.lang.String r1 = r1.getString(r2)
            r11.append(r1)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r11, r0)
            goto L82
        L56:
            int r11 = r4.f292775d
            if (r11 >= 0) goto L65
            java.lang.String r11 = "maxRequestLimit < 0"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r11, r0)
            if (r2 == 0) goto L83
            r2.invoke(r0)
            goto L82
        L65:
            java.lang.String r0 = r10.f8337i
            int r11 = r10.f8338m
            di5.l r2 = r10.f8336h
            androidx.lifecycle.y r3 = r10.f8339n
            di5.q r5 = r10.f8333e
            java.lang.String r6 = r10.f8334f
            int r7 = r10.f8335g
            r8 = 2
            int r8 = r1.getInteger(r8)
            r1 = r11
            ap.m0.i(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            goto L82
        L7d:
            if (r2 == 0) goto L83
            r2.invoke(r11)
        L82:
            r0 = r9
        L83:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ap.c0.invoke(java.lang.Object):java.lang.Object");
    }
}
