package ho1;

import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import dz0.ua;
import java.util.List;
import vj.a8;

/* loaded from: classes7.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f263630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f263631e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x f263632f;

    public c0(List list, CancellationSignal cancellationSignal, x xVar) {
        this.f263630d = list;
        this.f263631e = cancellationSignal;
        this.f263632f = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("Delete image query, talker count: ");
        List<String> list = this.f263630d;
        sb6.append(list.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", sb6.toString(), null);
        try {
            a8 a8Var = (a8) bv4.n0.c(a8.class);
            CancellationSignal cancellationSignal = this.f263631e;
            x xVar = this.f263632f;
            for (String str : list) {
                if (cancellationSignal != null) {
                    cancellationSignal.throwIfCanceled();
                }
                ((ua) a8Var).da(str);
                int[] iArr = xVar.f263758h;
                iArr[2] = iArr[2] + 1;
                xVar.a();
            }
        } catch (OperationCanceledException unused) {
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Done delete image query", null);
    }
}
