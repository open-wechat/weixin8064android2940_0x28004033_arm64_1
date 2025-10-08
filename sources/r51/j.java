package r51;

import android.widget.FrameLayout;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f342134d;

    public j(n1 n1Var) {
        this.f342134d = n1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        n1 n1Var = this.f342134d;
        FrameLayout frameLayout = n1Var.f342196c;
        synchronized (n1Var.R) {
            Iterator it = this.f342134d.R.iterator();
            while (it.hasNext()) {
                frameLayout.removeView(((f1) it.next()).f342107a);
            }
            this.f342134d.R.clear();
        }
    }
}
