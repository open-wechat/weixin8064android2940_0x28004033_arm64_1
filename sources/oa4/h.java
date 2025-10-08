package oa4;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final h f317562d = new h();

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
