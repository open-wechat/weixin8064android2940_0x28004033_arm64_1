package x83;

/* loaded from: classes9.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f421484d;

    public e(o oVar) {
        this.f421484d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f421484d;
        c93.d dVar = oVar.f421524e;
        if (dVar != null) {
            w83.e eVar = oVar.f421523d;
            dVar.c(eVar != null ? eVar.getContentBitmap() : null, 3);
        }
    }
}
