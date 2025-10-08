package uw1;

import java.util.ArrayList;
import java.util.Iterator;
import pw1.n;

/* loaded from: classes8.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f376422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f376423e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f376424f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f376425g;

    public c(l lVar, int i16, long j16, String str) {
        this.f376425g = lVar;
        this.f376422d = i16;
        this.f376423e = j16;
        this.f376424f = str;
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
            if (bVar.f417761b == 1 && bVar.f417762c == this.f376422d && (mVar = this.f376425g.f376451a) != null) {
                ((kw1.f) mVar).ga(this.f376423e, bVar, this.f376424f);
            }
        }
    }
}
