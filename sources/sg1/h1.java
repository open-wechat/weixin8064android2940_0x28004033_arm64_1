package sg1;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public final class h1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f355833d;

    public h1(m1 m1Var) {
        this.f355833d = m1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        if (!this.f355833d.f355885b) {
            ((t) ((tt.u) bv4.n0.c(tt.u.class))).fa();
        }
        r7 r7Var = q7.f199827a;
        w6.g(new r6(vj0.b.i0("MicroMsg.BackupMoveServer")).o(), true);
    }
}
