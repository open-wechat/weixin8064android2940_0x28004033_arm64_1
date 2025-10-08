package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public class o0 extends k4 implements p2 {

    /* renamed from: d */
    public final q2 f199786d;

    /* renamed from: e */
    public final /* synthetic */ DeleteAllFileSystem f199787e;

    public o0(DeleteAllFileSystem deleteAllFileSystem, q2 q2Var) {
        this.f199787e = deleteAllFileSystem;
        this.f199786d = q2Var;
    }

    @Override // com.tencent.mm.vfs.p2
    public List A() {
        return Collections.singletonList(this.f199786d);
    }

    public boolean equals(Object obj) {
        if (obj instanceof o0) {
            if (this.f199786d.equals(((o0) obj).f199786d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return o0.class.hashCode() ^ this.f199786d.hashCode();
    }

    @Override // com.tencent.mm.vfs.k4, com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) {
        q2 q2Var = this.f199786d;
        q2Var.d("", true);
        cancellationSignal.throwIfCanceled();
        q2Var.r(cancellationSignal);
    }

    public String toString() {
        return "delete <- " + this.f199786d;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199787e;
    }
}
