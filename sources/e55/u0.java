package e55;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public float f218896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f218897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f218898f;

    public u0(View view, c1 c1Var) {
        this.f218897e = view;
        this.f218898f = c1Var;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$fullScreenEdtLayout$2$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f218896d = motionEvent.getRawY();
        } else {
            float f16 = 0.0f;
            c1 c1Var = this.f218898f;
            View view2 = this.f218897e;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                float rawY = motionEvent.getRawY() - this.f218896d;
                int height = view2.getHeight() / 2;
                c1Var.f218720b.getSelectHelper().a();
                if (rawY > 0.0f) {
                    f16 = height;
                    if (rawY < f16) {
                        f16 = rawY;
                    }
                }
                view2.setTranslationY(f16);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                int height2 = view2.getHeight() / 8;
                float translationY = view2.getTranslationY();
                if (translationY > height2) {
                    c1Var.b();
                } else {
                    if (translationY < ((Number) ((oh5.n) c1Var.f218729k).getValue()).intValue() && view != null) {
                        view.performClick();
                    }
                    view2.animate().translationY(0.0f).start();
                }
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen$fullScreenEdtLayout$2$1$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
