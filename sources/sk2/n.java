package sk2;

/* loaded from: classes2.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f356995d;

    public n(u uVar) {
        this.f356995d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f356995d;
        if (uVar.f357011p) {
            return;
        }
        uVar.f357011p = true;
        uVar.E3("photo");
    }
}
