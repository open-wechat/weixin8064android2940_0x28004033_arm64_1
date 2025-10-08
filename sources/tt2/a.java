package tt2;

/* loaded from: classes4.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b f366968d;

    public a(b bVar) {
        this.f366968d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b bVar = this.f366968d;
        if (bVar.isShowing()) {
            bVar.dismiss();
        }
    }
}
