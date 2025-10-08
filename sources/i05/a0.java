package i05;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.contact.privacy.FinderBlockListUI;
import rg0.j1;

/* loaded from: classes7.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderBlockListUI f266010d;

    public a0(FinderBlockListUI finderBlockListUI) {
        this.f266010d = finderBlockListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (n1 n1Var : this.f266010d.K) {
            j1.i();
            j1.n().f345592b.d(n1Var);
        }
    }
}
