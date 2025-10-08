package f02;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.Transaction;
import java.security.NoSuchAlgorithmException;
import vz1.q3;
import zz1.p;

/* loaded from: classes10.dex */
public class g implements Transaction {

    /* renamed from: a */
    public final /* synthetic */ boolean[] f224802a;

    /* renamed from: b */
    public final /* synthetic */ q3 f224803b;

    public g(f fVar, boolean[] zArr, q3 q3Var) {
        this.f224802a = zArr;
        this.f224803b = q3Var;
    }

    @Override // com.tencent.wcdb.core.Transaction
    public boolean insideTransaction(Handle handle) throws NoSuchAlgorithmException {
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "begin runTransaction thread id:" + Thread.currentThread().getId(), null);
        boolean zA = ((p) this.f224803b).a();
        boolean[] zArr = this.f224802a;
        zArr[0] = zA;
        m2.j("MicroMsg.Fav.FavItemInfoStorage", "runTransaction end with ret:" + zArr[0] + " thread id:" + Thread.currentThread().getId(), null);
        return zArr[0];
    }
}
