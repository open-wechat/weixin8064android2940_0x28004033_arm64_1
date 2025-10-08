package oh3;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a3 f319885d;

    public y2(a3 a3Var) {
        this.f319885d = a3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        this.f319885d.f319624m = SystemClock.elapsedRealtime();
    }
}
