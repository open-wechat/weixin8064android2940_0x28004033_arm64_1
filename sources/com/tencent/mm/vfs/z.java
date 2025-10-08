package com.tencent.mm.vfs;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class z extends m0 {

    /* renamed from: e */
    public final q2[] f199948e;

    /* renamed from: f */
    public final int f199949f;

    /* renamed from: g */
    public final /* synthetic */ CombinedFileSystem f199950g;

    public z(CombinedFileSystem combinedFileSystem, q2[] q2VarArr, int i16) {
        this.f199950g = combinedFileSystem;
        this.f199948e = q2VarArr;
        this.f199949f = i16;
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return Arrays.asList(this.f199948e);
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        for (y yVar : this.f199950g.f199385f) {
            Pattern pattern = yVar.f199930a;
            if (pattern == null || pattern.matcher(str).matches()) {
                return this.f199948e[yVar.f199931b];
            }
        }
        return null;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public o2 g(String str) {
        return this.f199948e[r0.length - 1].g(str);
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public int p() {
        return this.f199949f;
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public boolean t(String str) {
        boolean zT = false;
        for (q2 q2Var : this.f199948e) {
            zT |= q2Var.t(str);
        }
        return zT;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199950g;
    }
}
