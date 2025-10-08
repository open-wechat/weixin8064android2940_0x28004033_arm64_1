package com.tencent.mm.vfs;

import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class h3 extends m0 {

    /* renamed from: e */
    public final q2 f199658e;

    /* renamed from: f */
    public final List f199659f;

    /* renamed from: g */
    public final /* synthetic */ ImageGCFileSystem f199660g;

    public h3(ImageGCFileSystem imageGCFileSystem, q2 q2Var) {
        this.f199660g = imageGCFileSystem;
        this.f199658e = q2Var;
        this.f199659f = Collections.singletonList(q2Var);
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199659f;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        return this.f199658e;
    }

    public final boolean L(x1 x1Var) {
        if (!ImageGCFileSystem.f199399f || System.currentTimeMillis() - x1Var.f199921e <= 86400000) {
            return false;
        }
        boolean zB = x1Var.b(true);
        com.tencent.mm.sdk.platformtools.m2.j("VFS.ImageGCFileSystem", "deleteFile, fe = " + x1Var.f199917a + ", ret = " + zB + ", modifiedTime = " + x1Var.f199921e, null);
        return zB;
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0235 A[PHI: r21 r22 r23 r31 r33
  0x0235: PHI (r21v5 int) = (r21v3 int), (r21v8 int) binds: [B:176:0x015f, B:200:0x01c5] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r22v5 int) = (r22v3 int), (r22v8 int) binds: [B:176:0x015f, B:200:0x01c5] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r23v5 int) = (r23v3 int), (r23v8 int) binds: [B:176:0x015f, B:200:0x01c5] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r31v5 long) = (r31v3 long), (r31v7 long) binds: [B:176:0x015f, B:200:0x01c5] A[DONT_GENERATE, DONT_INLINE]
  0x0235: PHI (r33v5 long) = (r33v3 long), (r33v8 long) binds: [B:176:0x015f, B:200:0x01c5] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(android.os.CancellationSignal r55) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 885
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.h3.r(android.os.CancellationSignal):void");
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "imageGC <- " + this.f199658e;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199660g;
    }
}
