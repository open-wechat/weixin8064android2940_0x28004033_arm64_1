package se;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f354970d;

    public d(e eVar) {
        this.f354970d = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f354970d;
        List list = eVar.f354978n;
        if (list != null && ((CopyOnWriteArrayList) list).size() > 0) {
            e.a(eVar, eVar.f354978n, -1, "timeout", null);
        }
        List list2 = eVar.f354979o;
        if (list2 == null || ((CopyOnWriteArrayList) list2).size() <= 0) {
            return;
        }
        e.a(eVar, eVar.f354979o, -1, "timeout", null);
    }
}
