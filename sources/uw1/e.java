package uw1;

import java.util.ArrayList;
import java.util.Iterator;
import pw1.n;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f376429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f376430e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f376431f;

    public e(l lVar, long j16, String str) {
        this.f376431f = lVar;
        this.f376429d = j16;
        this.f376430e = str;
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
            if (bVar.f417761b == 2 && (mVar = this.f376431f.f376451a) != null) {
                ((kw1.f) mVar).ga(this.f376429d, bVar, this.f376430e);
            }
        }
    }
}
