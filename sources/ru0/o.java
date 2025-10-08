package ru0;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f349599d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f349600e;

    public o(p pVar, c cVar) {
        this.f349600e = pVar;
        this.f349599d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar;
        u uVar;
        ArrayList arrayList = new ArrayList();
        p pVar = this.f349600e;
        pVar.f349609f.lock();
        List list = pVar.f349607d;
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            cVar = this.f349599d;
            if (!zHasNext) {
                break;
            }
            WeakReference weakReference = (WeakReference) it.next();
            if (weakReference == null || weakReference.get() == null || ((c) weakReference.get()).equals(cVar)) {
                arrayList.add(weakReference);
            }
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            ((CopyOnWriteArrayList) list).remove((WeakReference) it5.next());
        }
        List list2 = pVar.f349608e;
        Iterator it6 = ((CopyOnWriteArrayList) list2).iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            c cVar2 = (c) it6.next();
            if (cVar2 != null && cVar2.equals(cVar)) {
                ((CopyOnWriteArrayList) list2).remove(cVar);
                break;
            }
        }
        m2.j("MicroMsg.LocationGeo", "stop listeners size %d, persistListeners size:%d", Integer.valueOf(((CopyOnWriteArrayList) list).size()), Integer.valueOf(((CopyOnWriteArrayList) list2).size()));
        if (((CopyOnWriteArrayList) list).size() == 0 && (uVar = pVar.f349605b) != null) {
            uVar.f349638a.post(new w(uVar));
        }
        pVar.f349609f.unlock();
    }
}
