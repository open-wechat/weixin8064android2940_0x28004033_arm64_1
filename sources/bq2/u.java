package bq2;

/* loaded from: classes14.dex */
public class u implements c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17399a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f17400b;

    public u(w wVar, int i16) {
        this.f17400b = wVar;
        this.f17399a = i16;
    }

    @Override // bq2.c
    public void onStart() {
    }

    @Override // bq2.c
    public void onStop() {
        w wVar = this.f17400b;
        a aVar = wVar.f17404f;
        if (aVar != null) {
            aVar.onAuthSuccess(this.f17399a, wVar.f17406h);
            wVar.f17404f = null;
        }
        wVar.f17402d.dismiss();
    }
}
