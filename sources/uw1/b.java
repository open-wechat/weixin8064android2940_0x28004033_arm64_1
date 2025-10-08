package uw1;

import java.util.ArrayList;
import java.util.Iterator;
import pw1.n;

/* loaded from: classes8.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f376419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376420e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f376421f;

    public b(l lVar, long j16, String str) {
        this.f376421f = lVar;
        this.f376419d = j16;
        this.f376420e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar;
        ArrayList arrayList = (ArrayList) n.da().fa();
        if (arrayList.size() <= 0) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ww1.b bVar = (ww1.b) it.next();
            if (bVar.f417761b == 11 && (mVar = this.f376421f.f376451a) != null) {
                ((kw1.f) mVar).ga(this.f376419d, bVar, this.f376420e);
            }
        }
    }
}
