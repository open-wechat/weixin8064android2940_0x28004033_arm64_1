package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import java.util.List;

/* loaded from: classes10.dex */
public class r3 extends k4 implements p2 {

    /* renamed from: d */
    public final List f199843d;

    /* renamed from: e */
    public final /* synthetic */ MaintenanceGroup f199844e;

    public r3(MaintenanceGroup maintenanceGroup, List list) {
        this.f199844e = maintenanceGroup;
        this.f199843d = list;
    }

    @Override // com.tencent.mm.vfs.p2
    public List A() {
        return this.f199843d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof r3) {
            if (this.f199843d.equals(((r3) obj).f199843d)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return r3.class.hashCode() ^ this.f199843d.hashCode();
    }

    @Override // com.tencent.mm.vfs.k4, com.tencent.mm.vfs.q2
    public void r(CancellationSignal cancellationSignal) {
        for (q2 q2Var : this.f199843d) {
            cancellationSignal.throwIfCanceled();
            q2Var.r(cancellationSignal);
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(512);
        sb6.append("maintenanceGroup:");
        for (q2 q2Var : this.f199843d) {
            sb6.append("\n  ");
            sb6.append(q2Var);
        }
        return sb6.toString();
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199844e;
    }
}
