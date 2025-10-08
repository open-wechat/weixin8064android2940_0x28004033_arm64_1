package uy2;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f376900d;

    public i(l lVar) {
        this.f376900d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        this.f376900d.f376905f = SystemClock.elapsedRealtime();
    }
}
