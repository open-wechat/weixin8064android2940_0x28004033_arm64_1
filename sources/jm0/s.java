package jm0;

/* loaded from: classes13.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f281004d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ um0.h f281005e;

    public s(w wVar, um0.h hVar) {
        this.f281004d = wVar;
        this.f281005e = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f281004d;
        rm0.g gVar = wVar.f281022h;
        if (gVar != null) {
            gVar.n();
        }
        um0.i.f374260a.s(this.f281005e);
        wVar.f281023i = null;
    }
}
