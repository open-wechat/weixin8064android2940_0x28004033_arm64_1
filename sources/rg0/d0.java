package rg0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;

/* loaded from: classes8.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r6 f345481d;

    public d0(b0 b0Var, r6 r6Var) {
        this.f345481d = r6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        r6 r6Var = this.f345481d;
        r6[] r6VarArrG = r6Var.r().G(new c0(this, r6Var.getName()));
        if (r6VarArrG != null) {
            for (r6 r6Var2 : r6VarArrG) {
                m2.j("MMKernel.CoreStorage", "Delete temporary recovery database file: " + r6Var2.getName(), null);
                r6Var2.l();
            }
        }
    }
}
