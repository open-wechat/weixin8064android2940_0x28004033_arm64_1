package kw4;

import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public abstract class c extends g {

    /* renamed from: e */
    public final int f294405e;

    public c(int i16) {
        this.f294405e = i16;
    }

    @Override // kw4.g
    public void a() {
        View view = this.f294420d;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(this.f294405e));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/anim/inout/AnimOutAction", "afterAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/anim/inout/AnimOutAction", "afterAnim", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // kw4.g
    public Interpolator c() {
        return super.c();
    }

    @Override // kw4.g
    public void d(ViewPropertyAnimator viewPropertyAnimator) {
        kotlin.jvm.internal.o.g(viewPropertyAnimator, "viewPropertyAnimator");
        h hVar = this.f294417a;
        if (hVar != null) {
            viewPropertyAnimator.alpha(hVar.f294421a);
        }
        k kVar = this.f294418b;
        if (kVar != null) {
            viewPropertyAnimator.scaleX(kVar.f294423a);
            viewPropertyAnimator.scaleY(kVar.f294424b);
        }
        q qVar = this.f294419c;
        if (qVar != null) {
            viewPropertyAnimator.translationX(((Number) qVar.f294430a.invoke(Float.valueOf(this.f294420d != null ? r1.getMeasuredWidth() : 0.0f))).floatValue());
            viewPropertyAnimator.translationY(((Number) qVar.f294431b.invoke(Float.valueOf(this.f294420d != null ? r1.getMeasuredHeight() : 0.0f))).floatValue());
        }
    }

    public boolean f() {
        View view = this.f294420d;
        return view != null && view.getVisibility() == this.f294405e;
    }

    public /* synthetic */ c(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this((i17 & 1) != 0 ? 4 : i16);
    }
}
