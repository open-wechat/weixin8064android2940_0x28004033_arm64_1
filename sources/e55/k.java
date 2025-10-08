package e55;

import android.os.Build;

/* loaded from: classes12.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e0 f218819d;

    public k(e0 e0Var) {
        this.f218819d = e0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        y yVar = this.f218819d.f218746f;
        if (Build.VERSION.SDK_INT >= 28) {
            yVar.f218906a.update();
        } else {
            yVar.getClass();
        }
    }
}
