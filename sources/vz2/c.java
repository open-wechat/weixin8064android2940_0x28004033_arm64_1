package vz2;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f387492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f387493e;

    public c(d dVar, g gVar) {
        this.f387493e = dVar;
        this.f387492d = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f387493e;
        i iVar = dVar.f387497d;
        f fVar = new f(iVar, null);
        fVar.f387502b = dVar.f387495b;
        fVar.f387501a = this.f387492d;
        ((ConcurrentHashMap) iVar.f387510e).put(dVar.f387494a + "_" + Integer.toString(dVar.f387496c), fVar);
    }
}
