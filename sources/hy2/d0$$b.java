package hy2;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;

/* loaded from: classes.dex */
public final /* synthetic */ class d0$$b implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        r7 r7Var = q7.f199827a;
        r6[] r6VarArrE = vj0.b.i0("TPCFileTemp").E();
        if (r6VarArrE != null) {
            for (r6 r6Var : r6VarArrE) {
                r6Var.l();
            }
        }
    }
}
