package androidx.appcompat.widget;

/* loaded from: classes12.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ActionBarOverlayLayout f5445d;

    public g(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f5445d = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f5445d;
        actionBarOverlayLayout.b();
        actionBarOverlayLayout.C = actionBarOverlayLayout.f5171g.animate().translationY(-actionBarOverlayLayout.f5171g.getHeight()).setListener(actionBarOverlayLayout.D);
    }
}
