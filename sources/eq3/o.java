package eq3;

import com.tencent.mm.sdk.platformtools.q3;
import nt0.n8;

/* loaded from: classes9.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f223160d;

    public o(q qVar) {
        this.f223160d = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArr;
        Runnable runnable;
        q qVar = this.f223160d;
        q3 q3Var = qVar.f223171q;
        if (q3Var != null && (runnable = qVar.f223172r) != null) {
            q3Var.removeCallbacks(runnable);
        }
        if (qVar.f223170p != null) {
            n8.e().d(qVar.f223170p);
        }
        n nVar = qVar.f223169o;
        if (nVar != null && (bArr = nVar.f223158f) != null) {
            qVar.f223170p = new m(bArr);
        }
        if (qVar.f223170p != null) {
            n8.e().g(qVar.f223170p);
        }
    }
}
