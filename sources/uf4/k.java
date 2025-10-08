package uf4;

/* loaded from: classes5.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f372650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f372651e;

    public k(p pVar, int i16) {
        this.f372650d = pVar;
        this.f372651e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f372650d;
        int i16 = this.f372651e;
        pVar.f372675b = i16;
        i iVar = pVar.f372678e;
        if (iVar != null) {
            iVar.a(i16);
        }
    }
}
