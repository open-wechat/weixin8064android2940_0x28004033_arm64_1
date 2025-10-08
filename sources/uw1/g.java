package uw1;

import java.util.ArrayList;
import java.util.Iterator;
import pw1.n;

/* loaded from: classes8.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f376435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f376436e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f376437f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f376438g;

    public g(l lVar, int i16, long j16, String str) {
        this.f376438g = lVar;
        this.f376435d = i16;
        this.f376436e = j16;
        this.f376437f = str;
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
            if (bVar.f417761b == 4 && bVar.f417762c == this.f376435d && (mVar = this.f376438g.f376451a) != null) {
                ((kw1.f) mVar).ga(this.f376436e, bVar, this.f376437f);
            }
        }
    }
}
