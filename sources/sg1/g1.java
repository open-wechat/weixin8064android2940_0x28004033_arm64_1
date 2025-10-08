package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes7.dex */
public final class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gf5.z f355828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m1 f355829e;

    public g1(gf5.z zVar, m1 m1Var) {
        this.f355828d = zVar;
        this.f355829e = m1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException {
        gf5.z zVar = this.f355828d;
        String str = zVar.f246509h[2] ? zVar.f246506e : "";
        kotlin.jvm.internal.o.f(str, "getStatusExtra(...)");
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        m2.j(this.f355829e.f355884a, "[notifyTaskCode] convIdHash = " + strG, null);
        r7 r7Var = q7.f199827a;
        w6.g(new r6(vj0.b.i0("MicroMsg.BackupMoveServer"), strG).o(), true);
    }
}
