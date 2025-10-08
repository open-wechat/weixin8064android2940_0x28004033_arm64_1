package hw4;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import lw4.h;
import n4.t;
import n4.u;

/* loaded from: classes3.dex */
public abstract class d {
    public static void a(View view, ji5.f range, boolean z16, final di5.a aVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        if ((i16 & 4) != 0) {
            aVar = null;
        }
        o.g(view, "<this>");
        o.g(range, "range");
        float fDoubleValue = (float) ((Number) range.h()).doubleValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fDoubleValue));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/anim/basic/AnimBasicKt", "fade", "(Landroid/view/View;Lkotlin/ranges/ClosedFloatingPointRange;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/ui/anim/basic/AnimBasicKt", "fade", "(Landroid/view/View;Lkotlin/ranges/ClosedFloatingPointRange;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if (!z16) {
            view.animate().alpha((float) ((Number) range.g()).doubleValue()).setInterpolator(h.f301234a.a()).withEndAction(aVar != null ? new Runnable(aVar) { // from class: hw4.c

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f265508d;

                {
                    o.g(aVar, "function");
                    this.f265508d = aVar;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f265508d.invoke();
                }
            } : null).start();
            return;
        }
        float fDoubleValue2 = (float) ((Number) range.g()).doubleValue();
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        viewPropertyAnimatorAnimate.setInterpolator(h.f301234a.a()).setUpdateListener(new a(view, fDoubleValue2)).withEndAction(new b(viewPropertyAnimatorAnimate, aVar)).start();
    }

    public static void b(View view, e property, float f16, float f17, float f18, float f19, n4.o oVar, int i16, Object obj) {
        if ((i16 & 4) != 0) {
            f17 = 1.0f;
        }
        if ((i16 & 8) != 0) {
            f18 = 0.5f;
        }
        if ((i16 & 16) != 0) {
            f19 = 200.0f;
        }
        if ((i16 & 32) != 0) {
            oVar = null;
        }
        o.g(view, "<this>");
        o.g(property, "property");
        u uVar = new u(f17);
        uVar.a(f18);
        uVar.b(f19);
        int iA = lk.a(view.getContext(), (int) f16);
        t tVar = new t(view, new f());
        tVar.f308630i = 0.002f;
        tVar.f308633s = uVar;
        tVar.f308622a = iA;
        if (oVar != null) {
            ArrayList arrayList = tVar.f308631j;
            if (!arrayList.contains(oVar)) {
                arrayList.add(oVar);
            }
        }
        tVar.d();
    }
}
