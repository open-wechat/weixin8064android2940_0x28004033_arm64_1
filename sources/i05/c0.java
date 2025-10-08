package i05;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.ui.contact.privacy.FinderBlockListUI;
import rg0.j1;

/* loaded from: classes7.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderBlockListUI f266018d;

    public c0(FinderBlockListUI finderBlockListUI) {
        this.f266018d = finderBlockListUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (n1 n1Var : this.f266018d.K) {
            j1.i();
            j1.n().f345592b.d(n1Var);
        }
    }
}
