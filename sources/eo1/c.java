package eo1;

/* loaded from: classes3.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d f222457d;

    public c(d dVar) {
        this.f222457d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f222457d;
        dVar.f222462h = true;
        a aVar = dVar.f222459e;
        if (aVar != null) {
            aVar.a(dVar.f222460f, dVar.f222461g);
        }
    }
}
