package fd;

import android.animation.ValueAnimator;
import android.view.View;

/* loaded from: classes8.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f227804d;

    public a(e eVar) {
        this.f227804d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        e eVar = this.f227804d;
        if (eVar.f227828d) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new c(eVar));
            valueAnimatorOfFloat.start();
            eVar.f227828d = false;
            return;
        }
        float fA = eVar.a();
        y yVar = eVar.f227825a;
        yVar.h(fA);
        yVar.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(new d(eVar));
        valueAnimatorOfFloat2.start();
        eVar.f227828d = true;
    }
}
