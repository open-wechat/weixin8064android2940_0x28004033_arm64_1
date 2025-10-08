package eq3;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import rg0.j1;

/* loaded from: classes7.dex */
public class e0 implements Runnable {
    public e0(h0 h0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (j1.a()) {
            x8.i(n8.b().g(), "Sk", 604800000L);
        }
    }

    public String toString() {
        return super.toString() + "|onAccountPostReset";
    }
}
