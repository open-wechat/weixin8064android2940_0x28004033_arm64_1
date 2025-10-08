package da4;

import android.content.Context;
import android.os.Looper;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.q3;
import ha4.d0;
import ha4.e0;
import ha4.g0;
import ha4.j0;
import java.util.ArrayList;
import java.util.LinkedList;
import nt0.n8;

@cv4.b
/* loaded from: classes4.dex */
public class g extends w {

    /* renamed from: d */
    public final g0 f209562d = e0.f260268a;

    /* renamed from: e */
    public final m6 f209563e = new m6(5, "ProcessTranslatedMessage", 1, Looper.getMainLooper());

    /* renamed from: f */
    public final d0 f209564f = new f(this);

    /* renamed from: g */
    public final q3 f209565g = new q3(Looper.getMainLooper());

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        d0 d0Var = this.f209564f;
        g0 g0Var = this.f209562d;
        if (d0Var == null) {
            g0Var.getClass();
            return;
        }
        ArrayList arrayList = g0Var.f260287c;
        if (arrayList.contains(d0Var)) {
            return;
        }
        arrayList.add(d0Var);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        d0 d0Var = this.f209564f;
        g0 g0Var = this.f209562d;
        if (d0Var != null) {
            ArrayList arrayList = g0Var.f260287c;
            if (arrayList.contains(d0Var)) {
                arrayList.remove(d0Var);
            }
        } else {
            g0Var.getClass();
        }
        j0[] j0VarArr = g0Var.f260286b;
        if (j0VarArr != null) {
            for (j0 j0Var : j0VarArr) {
                if (j0Var != null) {
                    n8.e().s(631, j0Var);
                    if (j0Var.f260312f != null) {
                        j0Var.f260315i.d();
                        n8.e().d(j0Var.f260312f);
                    }
                    j0Var.f260312f = null;
                    j0Var.f260311e = false;
                    j0Var.f260310d = null;
                }
            }
        }
        g0Var.f260289e.clear();
        ((LinkedList) g0Var.f260288d).clear();
        g0Var.f260287c.clear();
        g0Var.f260285a = 0;
    }
}
