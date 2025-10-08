package cg0;

import dg0.c;
import dg0.d;
import wf0.e;

/* loaded from: classes9.dex */
public class a implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        dg0.a aVar = b.f23555a;
        aVar.getClass();
        aVar.f211076d.i("ChattingEvent", "DELETE FROM ChattingEvent where timestamp<=" + (System.currentTimeMillis() - (e.c() * 86400000)));
        d dVar = b.f23556b;
        dVar.getClass();
        dVar.f211082d.i("SnsFeature", "DELETE FROM SnsFeature where timestamp<=" + (System.currentTimeMillis() - (e.c() * 86400000)));
        c cVar = b.f23557c;
        cVar.getClass();
        cVar.f211080d.i("LiveHomeRedDotEvent", "DELETE FROM LiveHomeRedDotEvent where timestamp<=" + (System.currentTimeMillis() - (e.c() * 86400000)));
        dg0.b bVar = b.f23558d;
        bVar.getClass();
        bVar.f211078d.i("LiveHomeNoRedDotEvent", "DELETE FROM LiveHomeNoRedDotEvent where timestamp<=" + (System.currentTimeMillis() - 604800000));
    }
}
