package le3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.io.IOException;

/* loaded from: classes11.dex */
public class w extends f0 {
    @Override // le3.f0
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return true;
    }

    @Override // le3.f0
    public void b(Object obj) {
        c0 c0Var = (c0) obj;
        try {
            String str = c0Var.f297983b;
            String strG = d0.g(str);
            r6 r6Var = new r6(strG);
            if (!r6Var.m() || !r6Var.h()) {
                throw new IOException("Target is not exist or cannot be read.");
            }
            if (!((strG.endsWith("/EnMicroMsg.db") || strG.endsWith("/EnMicroMsg2.db") || strG.endsWith("/EnMicroMsg_temp.db")) ? false : true)) {
                throw new UnsupportedOperationException(ke3.b.a("\u0086\u00a6\u00be\u00eb\u00a5\u00a9\u00aa\u00a8\u00b7\u00a4\u00a6\u00ed"));
            }
            r6 r6VarE = d0.e();
            b.b(r6Var, r6VarE, null, "" + ke3.b.a("\u00ec\u00e8\u00a6\u00b8\u00a2\u00a3\u00e8\u00b6\u00a6\u00b4\u00a9\u00f8\u00e3") + str + "\n" + ke3.b.a("\u00ec\u00e8\u00bb\u00af\u00aa\u00a8\u00e8\u00b6\u00a6\u00b4\u00a9\u00f8\u00e3") + strG + "\n");
            boolean zStartsWith = str.startsWith("${flutter_profiler}");
            String str2 = c0Var.f297982a;
            if (zStartsWith) {
                d0.i(str2, r6VarE.o(), false, 20200);
            } else {
                d0.a(str2, r6VarE.o(), true);
            }
        } catch (Throwable th6) {
            m2.n(d0.f297984d, th6, "Failure.", new Object[0]);
        }
    }
}
