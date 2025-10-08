package bb0;

/* loaded from: classes6.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f13977e;

    public m(String str, String str2) {
        this.f13976d = str;
        this.f13977e = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            r9 = this;
            na4.f r0 = na4.f.f309573a
            java.lang.String r1 = "path"
            java.lang.String r2 = r9.f13976d
            kotlin.jvm.internal.o.g(r2, r1)
            java.lang.String r1 = "patchVersion"
            java.lang.String r3 = r9.f13977e
            kotlin.jvm.internal.o.g(r3, r1)
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r4 = com.tencent.mm.vfs.z7.a(r2)
            r1.<init>(r4)
            boolean r0 = r0.a(r1)
            r1 = 0
            java.lang.String r4 = "MicroMsg.HpRevertHelper"
            if (r0 != 0) goto L2c
            java.lang.String r0 = "recordHotpatchFile isLegalFile=false"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r1)
            goto Lf1
        L2c:
            int r0 = r3.length()
            r5 = 1
            r6 = 0
            if (r0 <= 0) goto L36
            r0 = r5
            goto L37
        L36:
            r0 = r6
        L37:
            java.lang.String r7 = "substring(...)"
            if (r0 == 0) goto L7c
            java.lang.String r0 = "^0x2800[0-9A-Fa-f]{2}[0-5A-Za-z][0-9A-Za-z]$"
            java.util.regex.Pattern r0 = java.util.regex.Pattern.compile(r0)
            java.lang.String r8 = "compile(...)"
            kotlin.jvm.internal.o.f(r0, r8)
            java.util.regex.Matcher r0 = r0.matcher(r3)
            boolean r0 = r0.matches()
            if (r0 == 0) goto L6e
            int r0 = r3.length()
            int r0 = r0 + (-2)
            java.lang.String r0 = r3.substring(r0)
            kotlin.jvm.internal.o.f(r0, r7)
            r8 = 16
            wk5.a.a(r8)
            int r0 = java.lang.Integer.parseInt(r0, r8)
            if (r0 < 0) goto L6e
            r8 = 96
            if (r0 >= r8) goto L6e
            goto L6f
        L6e:
            r5 = r6
        L6f:
            if (r5 != 0) goto L7c
            java.lang.String r0 = "recordHotpatchFile not releaseVersion: "
            java.lang.String r0 = r0.concat(r3)
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r1)
            goto Lf1
        L7c:
            java.lang.String r0 = com.tencent.mm.vfs.w6.q(r2)
            kotlin.jvm.internal.o.d(r0)
            java.lang.String r3 = vj0.a.f383342b
            if (r3 == 0) goto L91
            r5 = 8
            java.lang.String r3 = r3.substring(r6, r5)
            kotlin.jvm.internal.o.f(r3, r7)
            goto L93
        L91:
            java.lang.String r3 = ""
        L93:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r3)
            java.lang.String r3 = "__"
            r5.append(r3)
            r5.append(r0)
            java.lang.String r3 = r5.toString()
            com.tencent.mm.vfs.r6 r5 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.r6 r6 = na4.f.f309574b
            r5.<init>(r6, r3)
            java.lang.String r3 = r5.o()
            java.lang.String r5 = "getAbsolutePath(...)"
            kotlin.jvm.internal.o.f(r3, r5)
            com.tencent.mm.vfs.w6.c(r2, r3)
            java.lang.String r2 = com.tencent.mm.vfs.w6.q(r3)
            boolean r5 = kotlin.jvm.internal.o.b(r2, r0)
            if (r5 != 0) goto Le7
            com.tencent.mm.vfs.w6.h(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "recordHotpatchFile but md5 not same! md5=("
            r3.<init>(r5)
            r3.append(r0)
            java.lang.String r0 = " , "
            r3.append(r0)
            r3.append(r2)
            r0 = 41
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r4, r0, r1)
            goto Lf1
        Le7:
            java.lang.String r2 = "recordHotpatchFile success! md5="
            java.lang.String r0 = r2.concat(r0)
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r1)
        Lf1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bb0.m.run():void");
    }
}
