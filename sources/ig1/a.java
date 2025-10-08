package ig1;

import java.util.Iterator;
import nt0.w6;
import nt0.x7;
import qd3.p;

/* loaded from: classes7.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f269883d;

    public a(c cVar) {
        this.f269883d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f269883d;
        Iterator it = cVar.f269886a.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            int i16 = bVar.f269884a;
            Object obj = bVar.f269885b;
            if (i16 == 2 && obj != null && (obj instanceof String)) {
                ((w6) x7.a()).f((String) obj, "");
            } else if (i16 == 1 && obj != null && (obj instanceof String)) {
                p.ma().f((String) obj);
            }
        }
        cVar.f269886a.clear();
    }
}
