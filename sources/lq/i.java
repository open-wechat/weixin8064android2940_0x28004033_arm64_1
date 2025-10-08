package lq;

import android.app.Activity;
import android.os.SystemClock;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import y45.b4;
import y45.c4;

/* loaded from: classes6.dex */
public final class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n f299205d;

    public i(n nVar) {
        this.f299205d = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n nVar = this.f299205d;
        Activity activity = nVar.f299211a;
        int i16 = c4.f429800t;
        b4 b4Var = new b4(activity);
        b4Var.f429784e = nVar.f299211a.getString(R.string.c03);
        b4Var.d(true);
        nVar.f299216f = b4Var.e();
        boolean z16 = x8.f182599a;
        nVar.f299215e = SystemClock.elapsedRealtime();
    }
}
