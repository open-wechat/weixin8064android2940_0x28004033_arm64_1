package sp3;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class c implements View.OnScrollChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f357908a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextView f357909b;

    public c(int i16, TextView textView) {
        this.f357908a = i16;
        this.f357909b = textView;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i16, int i17, int i18, int i19) {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/setting/ui/setting/permission/BaseSettingPermissionUI$initScrollView$1$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        this.f357909b.setAlpha(i17 / this.f357908a);
        ie0.a.h(this, "com/tencent/mm/plugin/setting/ui/setting/permission/BaseSettingPermissionUI$initScrollView$1$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}
