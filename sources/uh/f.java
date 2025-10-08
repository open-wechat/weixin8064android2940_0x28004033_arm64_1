package uh;

import com.tencent.mm.matrix.a0;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes11.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f372948d;

    public f(i iVar) {
        this.f372948d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16;
        synchronized (this.f372948d.f372953i) {
            LinkedList linkedList = new LinkedList();
            Iterator it = this.f372948d.f372953i.iterator();
            while (it.hasNext()) {
                vh.e eVar = (vh.e) it.next();
                if (eVar != null) {
                    if (this.f372948d.f372951g != null) {
                        vh.h hVar = vh.h.f381634e;
                        synchronized (hVar.f381636b) {
                            z16 = !((LinkedList) hVar.f381636b).contains(eVar);
                        }
                        if (!z16) {
                            this.f372948d.f372951g.a(eVar);
                            linkedList.add(eVar);
                        }
                    }
                    it.remove();
                }
            }
            g gVar = this.f372948d.f372952h;
            if (gVar != null) {
                ((a0) gVar).a(linkedList);
            }
        }
    }
}
