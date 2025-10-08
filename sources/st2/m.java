package st2;

import kotlin.Result;
import kotlin.ResultKt;
import wk5.i0;

/* loaded from: classes6.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public static final m f358918a = new m();

    /* JADX WARN: Removed duplicated region for block: B:49:0x0084 A[EDGE_INSN: B:49:0x0084->B:32:0x0084 BREAK  A[LOOP:0: B:18:0x0058->B:30:0x0080], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0080 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final oh5.l a(java.lang.String r10) {
        /*
            r9 = this;
            com.tencent.mm.vfs.z7 r0 = com.tencent.mm.vfs.z7.a(r10)
            r1 = 0
            java.lang.String r2 = r0.f199965f
            if (r2 == 0) goto L22
            java.lang.String r6 = com.tencent.mm.vfs.e8.k(r2, r1, r1)
            boolean r2 = r2.equals(r6)
            if (r2 != 0) goto L22
            com.tencent.mm.vfs.z7 r2 = new com.tencent.mm.vfs.z7
            java.lang.String r4 = r0.f199963d
            java.lang.String r5 = r0.f199964e
            java.lang.String r7 = r0.f199966g
            java.lang.String r8 = r0.f199967h
            r3 = r2
            r3.<init>(r4, r5, r6, r7, r8)
            r0 = r2
        L22:
            com.tencent.mm.vfs.b3 r2 = com.tencent.mm.vfs.a3.f199467a
            r3 = 0
            com.tencent.mm.vfs.z2 r0 = r2.o(r0, r3)
            boolean r2 = r0.a()
            if (r2 != 0) goto L31
            r0 = r1
            goto L49
        L31:
            com.tencent.mm.vfs.q2 r2 = r0.f199952a
            java.lang.String r0 = r0.f199953b
            java.lang.String r4 = r2.z(r0, r1)
            if (r4 == 0) goto L45
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            boolean r0 = r0.canRead()
            goto L49
        L45:
            boolean r0 = r2.B(r0)
        L49:
            if (r0 == 0) goto Lb7
            fo.c r0 = new fo.c
            r0.<init>()
            r0.k(r10)     // Catch: java.lang.Exception -> Lab
            int r10 = r0.d()
            r2 = r1
        L58:
            java.lang.String r4 = "mime"
            if (r2 >= r10) goto L83
            android.media.MediaFormat r5 = r0.e(r2)
            java.lang.String r6 = "getTrackFormat(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            boolean r6 = r5.containsKey(r4)
            if (r6 == 0) goto L80
            java.lang.String r6 = r5.getString(r4)
            if (r6 == 0) goto L7c
            java.lang.String r7 = "video"
            r8 = 1
            boolean r6 = wk5.n0.y(r6, r7, r8)
            if (r6 != r8) goto L7c
            goto L7d
        L7c:
            r8 = r1
        L7d:
            if (r8 == 0) goto L80
            goto L84
        L80:
            int r2 = r2 + 1
            goto L58
        L83:
            r5 = r3
        L84:
            r10 = -1
            if (r5 == 0) goto L9e
            java.lang.String r1 = "profile"
            boolean r2 = r5.containsKey(r1)
            if (r2 == 0) goto L94
            int r10 = r5.getInteger(r1)
        L94:
            boolean r1 = r5.containsKey(r4)
            if (r1 == 0) goto L9e
            java.lang.String r3 = r5.getString(r4)
        L9e:
            r0.g()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            oh5.l r0 = new oh5.l
            r0.<init>(r3, r10)
            return r0
        Lab:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Unable to set source "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        Lb7:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "Unable to read "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: st2.m.a(java.lang.String):oh5.l");
    }

    public final boolean b(String path) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(path, "path");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(a(path));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        oh5.l lVar = new oh5.l(null, -1);
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = lVar;
        }
        oh5.l lVar2 = (oh5.l) objM311constructorimpl;
        boolean zN = i0.n("video/hevc", (String) lVar2.f319907d, true);
        Object obj = lVar2.f319908e;
        return zN ? ((Number) obj).intValue() == 1 : (i0.n("video/avc", (String) lVar2.f319907d, true) && ((Number) obj).intValue() == 16) ? false : true;
    }
}
