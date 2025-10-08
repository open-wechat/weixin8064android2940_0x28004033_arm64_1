package pp3;

import com.tencent.mm.app.z2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes10.dex */
public class p implements t1 {
    public p(q qVar) {
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        int i16;
        lp3.n nVarA = lp3.n.a();
        synchronized (nVarA) {
            if (nVarA.f299129a && (i16 = nVarA.f299133e) > 0 && z2.a(i16)) {
                nVarA.f299129a = false;
                nVarA.f299133e = -1;
            }
        }
    }
}
