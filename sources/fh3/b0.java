package fh3;

import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes7.dex */
public class b0 implements Runnable {
    public b0(d0 d0Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (j1.a()) {
            x8.i(py2.a.a(), "ReaderApp_", 604800000L);
        }
    }

    public String toString() {
        return super.toString() + "|onAccountPostReset";
    }
}
