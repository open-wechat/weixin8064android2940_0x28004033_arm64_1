package kd5;

import android.os.CancellationSignal;
import gd5.h;
import qd5.n;

/* loaded from: classes15.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public CancellationSignal f288552a;

    public c() {
        this.f288552a = null;
        this.f288552a = new CancellationSignal();
    }

    public boolean a(boolean z16) {
        h.e("Soter.SoterBiometricCanceller", "soter: publishing cancellation. should publish: %b", Boolean.valueOf(z16));
        if (this.f288552a.isCanceled()) {
            h.c("Soter.SoterBiometricCanceller", "soter: cancellation signal already expired.", new Object[0]);
            return false;
        }
        n.a().c(new a(this));
        n nVarA = n.a();
        nVarA.f335767b.postDelayed(new b(this), 350L);
        return true;
    }
}
