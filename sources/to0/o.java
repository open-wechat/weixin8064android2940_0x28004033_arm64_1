package to0;

/* loaded from: classes6.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f366133d;

    public o(u uVar) {
        this.f366133d = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f366133d;
        d05.e.launchUI$default(uVar, null, null, new n(uVar, null), 3, null);
    }
}
