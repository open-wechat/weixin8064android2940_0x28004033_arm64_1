package oe2;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public final class w extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f319135e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f319136f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f319137g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f319138h;

    /* renamed from: i, reason: collision with root package name */
    public final String f319139i;

    /* renamed from: m, reason: collision with root package name */
    public final String f319140m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f319141n;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public w(java.lang.String r9, com.tencent.mm.plugin.finder.storage.f40 r10) {
        /*
            r8 = this;
            java.lang.String r0 = "urlFormat"
            kotlin.jvm.internal.o.g(r10, r0)
            r8.<init>()
            r8.f319135e = r9
            oe2.s r0 = oe2.s.f319098d
            oh5.g r0 = oh5.h.a(r0)
            r8.f319136f = r0
            oe2.v r1 = oe2.v.f319123d
            oh5.g r1 = oh5.h.a(r1)
            r8.f319137g = r1
            oe2.t r2 = oe2.t.f319103d
            oh5.g r2 = oh5.h.a(r2)
            r8.f319138h = r2
            if (r9 == 0) goto L8e
            java.lang.String r3 = "/0"
            r4 = 0
            boolean r5 = wk5.i0.l(r9, r3, r4)
            r6 = 1
            if (r5 != 0) goto L2f
            goto L48
        L2f:
            com.tencent.mm.plugin.finder.storage.f40 r5 = com.tencent.mm.plugin.finder.storage.f40.V
            if (r10 != r5) goto L47
            r5 = r2
            oh5.n r5 = (oh5.n) r5
            java.lang.Object r5 = r5.getValue()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.String r7 = "<get-originSizeUrl>(...)"
            kotlin.jvm.internal.o.f(r5, r7)
            boolean r3 = wk5.i0.l(r3, r5, r4)
            if (r3 != 0) goto L48
        L47:
            r4 = r6
        L48:
            if (r4 == 0) goto L8f
            int r10 = r10.ordinal()
            switch(r10) {
                case 42: goto L6b;
                case 43: goto L62;
                case 44: goto L59;
                default: goto L51;
            }
        L51:
            java.lang.RuntimeException r9 = new java.lang.RuntimeException
            java.lang.String r10 = "Wrong url format"
            r9.<init>(r10)
            throw r9
        L59:
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r10 = r1.getValue()
            java.lang.String r10 = (java.lang.String) r10
            goto L73
        L62:
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r10 = r0.getValue()
            java.lang.String r10 = (java.lang.String) r10
            goto L73
        L6b:
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r10 = r2.getValue()
            java.lang.String r10 = (java.lang.String) r10
        L73:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r10)
            if (r0 != 0) goto L8f
            int r0 = r9.length()
            int r0 = r0 - r6
            int r1 = r9.length()
            kotlin.jvm.internal.o.d(r10)
            java.lang.CharSequence r9 = wk5.n0.X(r9, r0, r1, r10)
            java.lang.String r9 = r9.toString()
            goto L8f
        L8e:
            r9 = 0
        L8f:
            r8.f319139i = r9
            if (r9 != 0) goto L95
            java.lang.String r9 = ""
        L95:
            char[] r10 = com.tencent.mm.sdk.platformtools.z2.f182641a
            byte[] r9 = r9.getBytes()
            java.lang.String r9 = com.tencent.mm.sdk.platformtools.z2.b(r9)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "finder_avatar_"
            r10.<init>(r0)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            r8.f319140m = r9
            oe2.u r9 = new oe2.u
            r9.<init>(r8)
            oh5.g r9 = oh5.h.a(r9)
            r8.f319141n = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oe2.w.<init>(java.lang.String, com.tencent.mm.plugin.finder.storage.f40):void");
    }

    @Override // oe2.q3
    public String M() {
        boolean z16 = x8.f182599a;
        String str = this.f319139i;
        return str == null ? "" : str;
    }

    @Override // oe2.q3
    public f40 getMediaType() {
        return f40.f119622f;
    }

    @Override // oe2.q3
    public String getPath() {
        j9 j9Var = j9.f96800a;
        return j9.f96807h + this.f319140m;
    }

    @Override // oe2.q3
    public String getUrl() {
        boolean z16 = x8.f182599a;
        String str = this.f319139i;
        return str == null ? "" : str;
    }

    @Override // oe2.q3
    public String h() {
        return "";
    }

    @Override // oe2.q3
    public String i() {
        return "";
    }

    @Override // oe2.q3
    public String l() {
        return "";
    }

    @Override // sj0.c
    public String m() {
        return this.f319140m;
    }

    public /* synthetic */ w(String str, f40 f40Var, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? f40.W : f40Var);
    }
}
