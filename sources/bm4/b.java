package bm4;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f17005d;

    public b(d dVar) {
        this.f17005d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        this.f17005d.f17011i = SystemClock.elapsedRealtime();
    }
}
