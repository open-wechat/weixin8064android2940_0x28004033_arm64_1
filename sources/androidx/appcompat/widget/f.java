package androidx.appcompat.widget;

/* loaded from: classes12.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ActionBarOverlayLayout f5434d;

    public f(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f5434d = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f5434d;
        actionBarOverlayLayout.b();
        actionBarOverlayLayout.C = actionBarOverlayLayout.f5171g.animate().translationY(0.0f).setListener(actionBarOverlayLayout.D);
    }
}
