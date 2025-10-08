package as2;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class t0 implements bs2.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f8987a;

    public t0(l1 l1Var) {
        this.f8987a = l1Var;
    }

    @Override // bs2.c
    public void a(View view) {
        Drawable background;
        if (view == null || (background = view.getBackground()) == null) {
            return;
        }
        background.clearColorFilter();
    }

    @Override // bs2.c
    public void b(View view, int i16, int i17, float f16, View view2, View view3) {
        View view4;
        View view5;
        int i18 = i16 - i17;
        l1 l1Var = this.f8987a;
        int iMax = 255 - ((int) ((Math.max(0.0f, i18 - f16) * (l1Var.f8934g ? 0.2f : 0.05f)) * 255));
        int iRgb = Color.rgb(iMax, iMax, iMax);
        Drawable background = view != null ? view.getBackground() : null;
        if (background != null) {
            background.setColorFilter(new PorterDuffColorFilter(iRgb, PorterDuff.Mode.MULTIPLY));
        }
        ArrayList arrayList = l1Var.f8960q;
        if (i18 == 0 && i17 == arrayList.size() - 2 && (view5 = l1Var.f8958o) != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(Float.valueOf(1 - f16));
            Collections.reverse(arrayList2);
            ie0.a.d(view5, arrayList2.toArray(), "com/tencent/mm/plugin/forcenotify/ui/MsgWindow$layoutAnimator$1", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view5.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow$layoutAnimator$1", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (i18 == 0 && i17 == arrayList.size() - 1 && (view4 = l1Var.f8958o) != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/forcenotify/ui/MsgWindow$layoutAnimator$1", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/forcenotify/ui/MsgWindow$layoutAnimator$1", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
    }
}
