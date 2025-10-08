package md2;

import android.animation.ValueAnimator;
import android.view.View;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes6.dex */
public final class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f304102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f304103e;

    public l(LinkedList linkedList, di5.p pVar, float f16) {
        this.f304102d = linkedList;
        this.f304103e = pVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator it) {
        kotlin.jvm.internal.o.g(it, "it");
        Object animatedValue = it.getAnimatedValue();
        kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        LinkedList<i> linkedList = this.f304102d;
        Iterator it5 = linkedList.iterator();
        while (true) {
            boolean z16 = false;
            if (!it5.hasNext()) {
                break;
            }
            i iVar = (i) it5.next();
            j jVar = iVar.f304059c;
            boolean z17 = jVar.f304069b != jVar.f304070c;
            View view = iVar.f304057a;
            if (z17) {
                view.getLayoutParams().height = (int) (iVar.f304059c.f304069b + ((r5.f304070c - r7) * fFloatValue));
                z16 = true;
            }
            iVar.f304060d.getClass();
            if (z16) {
                view.requestLayout();
            }
        }
        di5.p pVar = this.f304103e;
        if (pVar != null) {
            pVar.invoke(Float.valueOf(fFloatValue), Boolean.valueOf(fFloatValue == 1.0f));
        }
        if (fFloatValue == 1.0f) {
            for (i iVar2 : linkedList) {
                if (iVar2.f304058b) {
                    j jVar2 = iVar2.f304059c;
                    if (jVar2.f304069b != jVar2.f304070c) {
                        iVar2.f304057a.post(new k(iVar2));
                    }
                    iVar2.f304060d.getClass();
                }
            }
        }
    }
}
