package ft2;

import android.os.SystemClock;
import java.io.IOException;

/* loaded from: classes10.dex */
public class u0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f233525d;

    /* renamed from: e */
    public final /* synthetic */ x0 f233526e;

    public u0(x0 x0Var, i iVar, String str) {
        this.f233526e = x0Var;
        this.f233525d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        SystemClock.currentThreadTimeMillis();
        SystemClock.uptimeMillis();
        boolean zA = this.f233525d.a();
        SystemClock.currentThreadTimeMillis();
        SystemClock.uptimeMillis();
        this.f233526e.a().post(new t0(this, zA));
    }
}
