package hu0;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes14.dex */
public class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f265095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ dm.g f265096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w1 f265097f;

    public t1(w1 w1Var, String str, dm.g gVar) {
        this.f265097f = w1Var;
        this.f265095d = str;
        this.f265096e = gVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        dm.k kVar;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.f265097f.f265158s;
        String str = this.f265095d;
        dm.l lVar = (dm.l) concurrentHashMap.get(str);
        if (lVar == null || (kVar = lVar.X) == null) {
            return;
        }
        kVar.y(str, this.f265096e);
    }
}
