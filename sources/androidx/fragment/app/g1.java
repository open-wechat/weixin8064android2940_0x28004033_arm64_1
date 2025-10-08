package androidx.fragment.app;

/* loaded from: classes12.dex */
public class g1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f6995d;

    public g1(FragmentManager fragmentManager) {
        this.f6995d = fragmentManager;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f6995d.execPendingActions(true);
    }
}
