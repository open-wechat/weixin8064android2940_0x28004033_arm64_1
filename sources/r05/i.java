package r05;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.g0;

/* loaded from: classes6.dex */
public final class i implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ View f341345d;

    /* renamed from: e */
    public final /* synthetic */ j f341346e;

    /* renamed from: f */
    public final /* synthetic */ g0 f341347f;

    /* renamed from: g */
    public final /* synthetic */ float f341348g;

    /* renamed from: h */
    public final /* synthetic */ View f341349h;

    /* renamed from: i */
    public final /* synthetic */ boolean f341350i;

    /* renamed from: m */
    public final /* synthetic */ View f341351m;

    /* renamed from: n */
    public final /* synthetic */ int f341352n;

    public i(View view, j jVar, g0 g0Var, float f16, View view2, boolean z16, View view3, int i16) {
        this.f341345d = view;
        this.f341346e = jVar;
        this.f341347f = g0Var;
        this.f341348g = f16;
        this.f341349h = view2;
        this.f341350i = z16;
        this.f341351m = view3;
        this.f341352n = i16;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float f16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/dialog/HalfScreenDialogDragHelper$initDragView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        View view2 = this.f341345d;
        if (view2 != null) {
            view2.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        g0 g0Var = this.f341347f;
        j jVar = this.f341346e;
        if (action != 0) {
            View view3 = this.f341351m;
            if (action == 1) {
                if (System.currentTimeMillis() - g0Var.f292780d < 350) {
                    this.f341349h.performClick();
                }
                jVar.b(view3, this.f341352n);
                jVar.f341354b = 0.0f;
                jVar.f341356d = 0.0f;
                View view4 = this.f341349h;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/ui/dialog/HalfScreenDialogDragHelper$initDragView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view4.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view4, "com/tencent/mm/ui/dialog/HalfScreenDialogDragHelper$initDragView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            } else if (action == 2) {
                if (jVar.f341355c == 0.0f) {
                    g0Var.f292780d = System.currentTimeMillis();
                    jVar.f341355c = motionEvent.getRawY();
                    jVar.f341357e = motionEvent.getRawX();
                }
                jVar.f341357e = motionEvent.getRawX();
                jVar.f341355c = motionEvent.getRawY();
                float f17 = jVar.f341355c - jVar.f341354b;
                float f18 = jVar.f341357e - jVar.f341356d;
                if (this.f341350i) {
                    float f19 = jVar.f341358f;
                    float f26 = f17 + f19;
                    f16 = f26 >= 0.0f ? f26 : 0.0f;
                    if (!(f16 == f19)) {
                        jVar.f341358f = f16;
                        view3.setTranslationY(f16);
                    }
                } else {
                    float f27 = jVar.f341359g;
                    float f28 = f18 + f27;
                    f16 = f28 >= 0.0f ? f28 : 0.0f;
                    if (!(f16 == f27)) {
                        jVar.f341359g = f16;
                        view3.setTranslationX(f16);
                    }
                }
                jVar.f341354b = jVar.f341355c;
                jVar.f341356d = jVar.f341357e;
            }
        } else {
            jVar.f341354b = motionEvent.getRawY();
            jVar.f341356d = motionEvent.getRawX();
            g0Var.f292780d = System.currentTimeMillis();
            float f29 = this.f341348g;
            if (!(f29 == 1.0f)) {
                View view5 = this.f341349h;
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(Float.valueOf(f29));
                Collections.reverse(arrayList3);
                ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/ui/dialog/HalfScreenDialogDragHelper$initDragView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view5.setAlpha(((Float) arrayList3.get(0)).floatValue());
                ie0.a.f(view5, "com/tencent/mm/ui/dialog/HalfScreenDialogDragHelper$initDragView$1", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/dialog/HalfScreenDialogDragHelper$initDragView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
