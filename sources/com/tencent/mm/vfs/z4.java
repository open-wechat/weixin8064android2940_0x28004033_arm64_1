package com.tencent.mm.vfs;

import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class z4 extends m0 {

    /* renamed from: e */
    public final q2 f199955e;

    /* renamed from: f */
    public final List f199956f;

    /* renamed from: g */
    public final /* synthetic */ RecordAndExtraGCFileSystem f199957g;

    public z4(RecordAndExtraGCFileSystem recordAndExtraGCFileSystem, q2 q2Var) {
        this.f199957g = recordAndExtraGCFileSystem;
        this.f199955e = q2Var;
        this.f199956f = Collections.singletonList(q2Var);
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199956f;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        return this.f199955e;
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04a7  */
    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(android.os.CancellationSignal r63) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.z4.r(android.os.CancellationSignal):void");
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "recordGC <- " + this.f199955e;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199957g;
    }
}
