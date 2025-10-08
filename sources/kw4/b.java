package kw4;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public abstract class b extends g {

    /* renamed from: e */
    public float f294403e;

    @Override // kw4.g
    public void a() {
    }

    @Override // kw4.g
    public void b() {
        super.b();
        View view = this.f294420d;
        if (view != null) {
            float f16 = this.f294403e;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/anim/inout/AnimInAction", "beforeAnimExt", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/ui/anim/inout/AnimInAction", "beforeAnimExt", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            h hVar = this.f294417a;
            if (hVar != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Float.valueOf(hVar.f294421a));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/anim/inout/AnimInAction", "beforeAnimExt", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/ui/anim/inout/AnimInAction", "beforeAnimExt", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            float measuredWidth = this.f294420d != null ? r0.getMeasuredWidth() : 0.0f;
            float measuredHeight = this.f294420d != null ? r2.getMeasuredHeight() : 0.0f;
            q qVar = this.f294419c;
            if (qVar != null) {
                view.setTranslationX(((Number) qVar.f294430a.invoke(Float.valueOf(measuredWidth))).floatValue());
                view.setTranslationY(((Number) qVar.f294431b.invoke(Float.valueOf(measuredHeight))).floatValue());
            }
        }
    }

    @Override // kw4.g
    public void d(ViewPropertyAnimator viewPropertyAnimator) {
        kotlin.jvm.internal.o.g(viewPropertyAnimator, "viewPropertyAnimator");
        viewPropertyAnimator.alpha(1.0f);
        viewPropertyAnimator.scaleX(1.0f);
        viewPropertyAnimator.scaleY(1.0f);
        viewPropertyAnimator.translationX(0.0f);
        viewPropertyAnimator.translationY(0.0f);
    }

    public void f() {
        k kVar;
        View view = this.f294420d;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/anim/inout/AnimInAction", "beforeAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/anim/inout/AnimInAction", "beforeAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f294420d;
        this.f294403e = view2 != null ? view2.getAlpha() : 0.0f;
        View view3 = this.f294420d;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/anim/inout/AnimInAction", "beforeAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/ui/anim/inout/AnimInAction", "beforeAnim", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view4 = this.f294420d;
        if (view4 == null || (kVar = this.f294418b) == null) {
            return;
        }
        view4.setScaleX(kVar.f294423a);
        view4.setScaleY(kVar.f294424b);
    }

    public boolean g() {
        return false;
    }
}
