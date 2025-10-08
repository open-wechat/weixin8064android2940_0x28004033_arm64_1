package md;

import android.os.SystemClock;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f303877d;

    public b(g gVar) {
        this.f303877d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g gVar = this.f303877d;
        if (gVar.f303888f != null) {
            int i16 = gVar.f303889g;
            gVar.f303890h = ((r1.c() - i16) * 1000.0f) / (SystemClock.elapsedRealtime() - r1.f228815b.get(i16));
        }
    }
}
