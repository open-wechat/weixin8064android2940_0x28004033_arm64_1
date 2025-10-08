package androidx.fragment.app;

/* loaded from: classes12.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Fragment f7173d;

    public w(Fragment fragment) {
        this.f7173d = fragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f7173d.callStartTransitionListener(false);
    }
}
