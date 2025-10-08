package kb3;

/* loaded from: classes10.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f288227d;

    public l(o oVar) {
        this.f288227d = oVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f288227d;
        int size = oVar.f288237e.getTracks().size();
        oVar.getClass();
        oVar.notifyItemChanged(size + 1);
    }
}
