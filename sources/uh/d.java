package uh;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes11.dex */
public class d {

    /* renamed from: a */
    public final int f372945a;

    /* renamed from: b */
    public final c f372946b;

    public d(e eVar, int i16, c cVar) {
        this.f372945a = i16;
        this.f372946b = cVar;
    }

    public List a() {
        ArrayList arrayList = new ArrayList();
        c cVar = this.f372946b;
        if (cVar == null) {
            return arrayList;
        }
        vh.i iVar = cVar.f372944a;
        iVar.getClass();
        vh.h hVar = vh.h.f381634e;
        synchronized (hVar.f381635a) {
            ((LinkedList) hVar.f381635a).remove(iVar);
        }
        return cVar.f372944a.f381639a;
    }

    public void b() {
        c cVar = this.f372946b;
        if (cVar != null) {
            vh.i iVar = cVar.f372944a;
            synchronized (iVar.f381639a) {
                ((LinkedList) iVar.f381639a).clear();
            }
            vh.i iVar2 = cVar.f372944a;
            iVar2.getClass();
            vh.h hVar = vh.h.f381634e;
            synchronized (hVar.f381635a) {
                if (!((LinkedList) hVar.f381635a).contains(iVar2)) {
                    ((LinkedList) hVar.f381635a).add(iVar2);
                }
            }
        }
    }

    public String toString() {
        return "ActivityLeakMonitor{mActivityHashCode=" + this.f372945a + ", mMonitor=" + this.f372946b + '}';
    }
}
