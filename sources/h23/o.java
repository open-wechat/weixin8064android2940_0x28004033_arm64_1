package h23;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TextView f258505d;

    /* renamed from: e */
    public final /* synthetic */ s f258506e;

    /* renamed from: f */
    public final /* synthetic */ k f258507f;

    public o(TextView textView, s sVar, k kVar) {
        this.f258505d = textView;
        this.f258506e = sVar;
        this.f258507f = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f258506e;
        float f16 = sVar.f258518e.x;
        TextView textView = this.f258505d;
        textView.setX(f16 - (textView.getWidth() / 2));
        textView.setY(sVar.f258518e.y - (textView.getHeight() / 2));
        textView.setAlpha(sVar.f258520g);
        ArrayList arrayList = (ArrayList) sVar.f258516c;
        k kVar = this.f258507f;
        arrayList.add(kVar);
        float f17 = kVar.f258491d - sVar.f258520g;
        float f18 = kVar.f258490c - sVar.f258519f;
        PointF pointF = kVar.f258489b;
        PointF pointF2 = sVar.f258518e;
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(-pointF2.x, -pointF2.y);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TextView textView2 = this.f258505d;
        valueAnimatorOfFloat.setDuration(sVar.f258517d);
        valueAnimatorOfFloat.setInterpolator(sVar.f258522i);
        valueAnimatorOfFloat.addUpdateListener(new m(f18, textView2, sVar, f17, pointF3));
        valueAnimatorOfFloat.addListener(new n(sVar, kVar));
        valueAnimatorOfFloat.start();
    }
}
