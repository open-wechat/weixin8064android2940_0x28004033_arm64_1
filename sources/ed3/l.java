package ed3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import nl.w;
import nt0.f8;
import nt0.g9;
import rn0.q;
import wq4.b4;
import yy0.j1;

/* loaded from: classes7.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b4 f220525d;

    /* renamed from: e */
    public final /* synthetic */ f8 f220526e;

    /* renamed from: f */
    public final /* synthetic */ i8 f220527f;

    /* renamed from: g */
    public final /* synthetic */ m f220528g;

    public l(m mVar, b4 b4Var, f8 f8Var, i8 i8Var) {
        this.f220528g = mVar;
        this.f220525d = b4Var;
        this.f220526e = f8Var;
        this.f220527f = i8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iT;
        b4 b4Var = this.f220525d;
        int i16 = b4Var.f395286g;
        i8 i8Var = this.f220527f;
        f8 f8Var = this.f220526e;
        if (i16 != 49) {
            f8Var.a(i8Var);
            return;
        }
        this.f220528g.getClass();
        String strG = j1.g(b4Var.f395284e);
        String strG2 = j1.g(b4Var.f395285f);
        String strTrim = null;
        if (x8.K0(strG) || x8.K0(strG2)) {
            m2.e("MicroMsg.SyncMessageNotifier", "empty fromuser or touser", null);
        } else {
            String strG3 = j1.g(b4Var.f395287h);
            if (!x8.K0(strG3)) {
                if (!d3.E4(strG) || (iT = g9.t(strG3)) == -1) {
                    strTrim = strG3;
                } else {
                    strTrim = (strG3 + " ").substring(iT + 2).trim();
                }
            }
        }
        q qVarU = q.u(strTrim);
        if (qVarU.f347417d1 != 1 || x8.K0(qVarU.f347421e1) || x8.K0(qVarU.f347425f1)) {
            f8Var.a(i8Var);
        } else {
            w.e("showNotifyWeb");
            this.f220526e.b(39, qVarU.f347425f1, "", qVarU.f347421e1, null, null);
        }
    }
}
