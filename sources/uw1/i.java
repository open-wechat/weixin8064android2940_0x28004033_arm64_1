package uw1;

import java.util.ArrayList;
import java.util.Iterator;
import pw1.n;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f376442d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376443e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f376444f;

    public i(l lVar, long j16, String str) {
        this.f376444f = lVar;
        this.f376442d = j16;
        this.f376443e = str;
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
            if (bVar.f417761b == 6 && (mVar = this.f376444f.f376451a) != null) {
                ((kw1.f) mVar).ga(this.f376442d, bVar, this.f376443e);
            }
        }
    }
}
