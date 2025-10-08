package rn3;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a extends b {

    /* renamed from: c, reason: collision with root package name */
    public final int f347571c;

    public a(int i16) {
        this.f347571c = i16;
    }

    @Override // rn3.e
    public void a(c animationInfo) {
        o.g(animationInfo, "animationInfo");
    }

    @Override // rn3.e
    public void b(float f16) {
        View view = this.f347572a;
        o.d(view);
        if (view.getAlpha() <= f16) {
            f(this.f347572a, f16);
        }
    }

    @Override // rn3.e
    public void c(float f16) {
        View view = this.f347572a;
        o.d(view);
        float f17 = 1.0f - f16;
        if (view.getAlpha() >= f17) {
            f(this.f347572a, f17);
        }
    }

    @Override // rn3.e
    public boolean d() {
        return this.f347571c == 2;
    }

    @Override // rn3.b, rn3.e
    public void e(c animationInfo) {
        o.g(animationInfo, "animationInfo");
        super.e(animationInfo);
    }

    public final void f(View view, float f16) {
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(f16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/ocr/animation/AlphaImageAnimator", "updateViewAlpha", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/scanner/ocr/animation/AlphaImageAnimator", "updateViewAlpha", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
