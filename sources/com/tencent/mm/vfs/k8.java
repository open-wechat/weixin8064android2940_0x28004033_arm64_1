package com.tencent.mm.vfs;

import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class k8 extends m0 {

    /* renamed from: e */
    public final q2 f199722e;

    /* renamed from: f */
    public final List f199723f;

    /* renamed from: g */
    public final /* synthetic */ VoiceGCFileSystem f199724g;

    public k8(VoiceGCFileSystem voiceGCFileSystem, q2 q2Var) {
        this.f199724g = voiceGCFileSystem;
        this.f199722e = q2Var;
        this.f199723f = Collections.singletonList(q2Var);
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199723f;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        return this.f199722e;
    }

    public final boolean L(x1 x1Var) {
        if (!VoiceGCFileSystem.f199446f || System.currentTimeMillis() - x1Var.f199921e <= 86400000) {
            return false;
        }
        boolean zB = x1Var.b(true);
        com.tencent.mm.sdk.platformtools.m2.j("VFS.VoiceGCFileSystem", "deleteFile, fe = " + x1Var.f199917a + ", ret = " + zB + ", modifiedTime = " + x1Var.f199921e, null);
        return zB;
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x025a A[SYNTHETIC] */
    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(android.os.CancellationSignal r46) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 940
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.k8.r(android.os.CancellationSignal):void");
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "voiceGC <- " + this.f199722e;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199724g;
    }
}
