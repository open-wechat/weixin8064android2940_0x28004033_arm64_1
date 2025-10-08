package bs2;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final int f17723a;

    public a(int i16) {
        this.f17723a = i16;
    }

    @Override // bs2.c
    public void a(View view) {
        if (view == null) {
            return;
        }
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/ui/view/DefaultScaleAnimator", "resetViewAnimateProperty", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/forcenotify/ui/view/DefaultScaleAnimator", "resetViewAnimateProperty", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // bs2.c
    public void b(View view, int i16, int i17, float f16, View view2, View view3) {
        float f17;
        float f18 = f16;
        if (view == null) {
            return;
        }
        int i18 = i16 - i17;
        float scaleY = (view2 == null || view2.getMeasuredHeight() == 0 || view.getMeasuredHeight() == 0) ? 0.0f : ((view2.getScaleY() * view2.getMeasuredHeight()) * 1.0f) / view.getMeasuredHeight();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/forcenotify/ui/view/DefaultScaleAnimator", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/forcenotify/ui/view/DefaultScaleAnimator", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i18 == 0) {
            f17 = 1 - ((float) (f18 * 0.2d));
            scaleY = f17;
            f18 = 1.0f;
        } else {
            double dPow = Math.pow(0.95d, i18);
            float fPow = (float) (dPow + ((Math.pow(0.95d, i18 - 1) - dPow) * f18));
            if (i18 == 1) {
                scaleY += (1.0f - scaleY) * f18;
            }
            if (i18 == this.f17723a) {
                if (f18 == 0.0f) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(4);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/forcenotify/ui/view/DefaultScaleAnimator", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/forcenotify/ui/view/DefaultScaleAnimator", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                f17 = fPow;
            } else {
                f17 = fPow;
                f18 = 1.0f;
            }
        }
        view.setPivotX(view.getMeasuredWidth() / 2);
        view.setPivotY(0.0f);
        if (i18 != 0) {
            view.setScaleX(f17);
            view.setScaleY(scaleY);
        } else {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Float.valueOf(f18));
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/forcenotify/ui/view/DefaultScaleAnimator", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/forcenotify/ui/view/DefaultScaleAnimator", "doAnimate", "(Landroid/view/View;IIFLandroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
