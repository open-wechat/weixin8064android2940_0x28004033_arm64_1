package i84;

import b94.e2;
import b94.k2;
import b94.n1;
import b94.p1;
import com.tencent.unit_rc.WeakPtr;

/* loaded from: classes9.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f268340d;

    public g(h hVar) {
        this.f268340d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n1 n1Var;
        e2 e2VarO0;
        h hVar = this.f268340d;
        WeakPtr weakPtr = hVar.f268343c;
        if (((weakPtr == null || (n1Var = (n1) weakPtr.lock()) == null || (e2VarO0 = ((p1) n1Var).o0()) == null) ? 0 : ((k2) e2VarO0).c()) == 3) {
            hVar.f268341a.stopForeground(false);
        }
    }
}
