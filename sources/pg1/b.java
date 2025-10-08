package pg1;

import java.util.Iterator;
import nt0.w6;
import nt0.x7;
import qd3.p;

/* loaded from: classes7.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f326982d;

    public b(d dVar) {
        this.f326982d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f326982d;
        Iterator it = dVar.f326985a.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i16 = cVar.f326983a;
            Object obj = cVar.f326984b;
            if (i16 == 2 && obj != null && (obj instanceof String)) {
                ((w6) x7.a()).f((String) obj, "");
            } else if (i16 == 1 && obj != null && (obj instanceof String)) {
                p.ma().f((String) obj);
            }
        }
        dVar.f326985a.clear();
    }
}
