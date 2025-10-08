package w45;

/* loaded from: classes7.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f388933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f388934e;

    public k(u uVar, Runnable runnable) {
        this.f388934e = uVar;
        this.f388933d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f388933d.run();
        this.f388934e.notifyDataSetChanged();
    }
}
