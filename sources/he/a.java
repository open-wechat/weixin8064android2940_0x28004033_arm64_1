package he;

import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public final class a implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f260733d;

    public a(b bVar) {
        this.f260733d = bVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        b bVar = this.f260733d;
        Object objC = bVar.c();
        bVar.f260738e = System.currentTimeMillis() - jCurrentTimeMillis;
        return objC;
    }
}
