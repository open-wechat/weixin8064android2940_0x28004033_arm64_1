package androidx.appcompat.widget;

import android.view.View;

/* loaded from: classes12.dex */
public class z extends f1 {

    /* renamed from: p */
    public final /* synthetic */ ActivityChooserView f5603p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(ActivityChooserView activityChooserView, View view) {
        super(view);
        this.f5603p = activityChooserView;
    }

    @Override // androidx.appcompat.widget.f1
    public l0.k0 b() {
        return this.f5603p.getListPopupWindow();
    }

    @Override // androidx.appcompat.widget.f1
    public boolean c() {
        ActivityChooserView activityChooserView = this.f5603p;
        if (activityChooserView.b() || !activityChooserView.f5211r) {
            return true;
        }
        activityChooserView.f5200d.getClass();
        throw new IllegalStateException("No data model. Did you call #setDataModel?");
    }

    @Override // androidx.appcompat.widget.f1
    public boolean d() {
        this.f5603p.a();
        return true;
    }
}
