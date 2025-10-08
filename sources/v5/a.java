package v5;

import c6.w;
import t5.a0;

/* loaded from: classes11.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f378352d;

    /* renamed from: e */
    public final /* synthetic */ b f378353e;

    public a(b bVar, w wVar) {
        this.f378353e = bVar;
        this.f378352d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a0 a0VarC = a0.c();
        String str = b.f378354d;
        w wVar = this.f378352d;
        a0VarC.a(str, String.format("Scheduling work %s", wVar.f19742a), new Throwable[0]);
        this.f378353e.f378355a.e(wVar);
    }
}
