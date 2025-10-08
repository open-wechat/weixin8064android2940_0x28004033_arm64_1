package androidx.appcompat.widget;

import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class x implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ ActivityChooserView f5593d;

    public x(ActivityChooserView activityChooserView) {
        this.f5593d = activityChooserView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        g4.d dVar;
        ActivityChooserView activityChooserView = this.f5593d;
        if (activityChooserView.b()) {
            if (!activityChooserView.isShown()) {
                activityChooserView.getListPopupWindow().dismiss();
                return;
            }
            activityChooserView.getListPopupWindow().show();
            g4.f fVar = activityChooserView.f5207n;
            if (fVar == null || (dVar = fVar.f235884b) == null) {
                return;
            }
            ((q) dVar).n(true);
        }
    }
}
