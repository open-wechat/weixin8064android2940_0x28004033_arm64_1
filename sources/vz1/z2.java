package vz1;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class z2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a3 f387482d;

    public z2(a3 a3Var) {
        this.f387482d = a3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        this.f387482d.f387291m = SystemClock.elapsedRealtime();
    }
}
