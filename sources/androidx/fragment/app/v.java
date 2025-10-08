package androidx.fragment.app;

/* loaded from: classes12.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Fragment f7167d;

    public v(Fragment fragment) {
        this.f7167d = fragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f7167d.startPostponedEnterTransition();
    }
}
