package d43;

import android.app.Dialog;
import com.tencent.mm.plugin.mall.ui.MallWalletUI;
import com.tencent.mm.plugin.mall.ui.r2;
import com.tencent.mm.plugin.mall.ui.s2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.jh5;
import wq4.r66;
import wq4.v55;

/* loaded from: classes4.dex */
public class n implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f208125a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f208126b;

    public n(int i16, long j16) {
        this.f208125a = i16;
        this.f208126b = j16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        v55 v55Var = (v55) obj;
        m2.j("MicroMsg.QueryWeChatWalletManager", "callback ui", null);
        int i16 = this.f208125a - 1;
        if (v55Var != null || i16 < 0) {
            q.f208127a = false;
            ArrayList arrayList = (ArrayList) q.f208128b;
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                p pVar = (p) arrayList.get(size);
                s2 s2Var = (s2) pVar;
                s2Var.getClass();
                m2.j("MicroMsg.MallWalletUI", "net callback: %s", v55Var);
                MallWalletUI mallWalletUI = s2Var.f139709a;
                Dialog dialog = mallWalletUI.f139546n;
                if (dialog != null) {
                    dialog.dismiss();
                    mallWalletUI.f139546n = null;
                }
                if (v55Var != null) {
                    r66 r66Var = v55Var.f412279d;
                    if (r66Var != null) {
                        mallWalletUI.f139544i = r66Var;
                        mallWalletUI.M6(false);
                    }
                    jh5 jh5Var = v55Var.f412280e;
                    if (jh5Var != null && jh5Var.f402373d == 13) {
                        mallWalletUI.runOnUiThread(new r2(s2Var, v55Var));
                    }
                }
                arrayList.remove(pVar);
            }
        } else if (i16 >= 0) {
            long j16 = this.f208126b;
            new c(j16, null).j().i(new o()).s(new n(i16, j16));
        }
        return null;
    }
}
