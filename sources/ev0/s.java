package ev0;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f224118d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f224119e;

    public s(t tVar, a aVar) {
        this.f224118d = tVar;
        this.f224119e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t tVar = this.f224118d;
        tVar.f224129p = true;
        ((LinkedList) tVar.f224131r).add(this.f224119e);
        while (tVar.f()) {
        }
        tVar.f224129p = false;
    }
}
