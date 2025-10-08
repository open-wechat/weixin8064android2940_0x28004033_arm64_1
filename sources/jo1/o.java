package jo1;

import com.tencent.mm.vfs.b2;
import com.tencent.wcdb.support.CancellationSignal;
import h43.f0;
import io1.b0;
import java.util.Collections;
import java.util.concurrent.ExecutionException;

/* loaded from: classes10.dex */
public class o extends n {

    /* renamed from: f */
    public final /* synthetic */ u f281596f;

    public o(u uVar) {
        this.f281596f = uVar;
    }

    @Override // jo1.n
    public Object b(CancellationSignal cancellationSignal, boolean z16) throws ExecutionException, InterruptedException {
        f0.c(true);
        System.currentTimeMillis();
        this.f281596f.getClass();
        b0.f271490i.b();
        b2.g(System.currentTimeMillis());
        return b2.c(Collections.emptyList(), cancellationSignal, z16);
    }
}
