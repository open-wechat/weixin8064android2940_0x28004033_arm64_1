package ix2;

import android.content.Context;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class c1 extends b1 {
    public c1(f1 f1Var, Context context, q3 q3Var, u0 u0Var) {
        super(context, q3Var, u0Var);
    }

    @Override // ix2.b1, java.lang.Runnable
    public void run() {
        try {
            Pair pairJ = ((cx2.e) bv4.n0.c(cx2.e.class)).aa().j(this.f274893g, 1, this.f274894h);
            if (((Integer) pairJ.first).intValue() > gx2.g.w()) {
                return;
            }
            if (((Integer) pairJ.first).intValue() >= 1) {
                u0 u0Var = this.f274891e;
                hx2.a aVar = (hx2.a) pairJ.second;
                f1 f1Var = (f1) u0Var;
                if (f1Var.f274920r == null) {
                    f1Var.f274920r = aVar;
                } else if (aVar == null) {
                    f1Var.f274920r = null;
                } else {
                    m2.j("MicroMsg.groupsolitaire.SuggestSolitatireTips", "setCopyGroupSolitaire repeat", null);
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.groupsolitaire.SuggestSolitatireTips", "CheckRunnable run() Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}
