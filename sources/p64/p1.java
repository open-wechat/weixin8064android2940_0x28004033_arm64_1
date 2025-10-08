package p64;

import android.widget.TextView;
import androidx.transition.Transition;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class p1 extends n5.d1 {

    /* renamed from: d */
    public final /* synthetic */ x1 f325400d;

    /* renamed from: e */
    public final /* synthetic */ TextView f325401e;

    public p1(x1 x1Var, TextView textView) {
        this.f325400d = x1Var;
        this.f325401e = textView;
    }

    @Override // n5.b1
    public void d(Transition transition) {
        kotlin.jvm.internal.o.g(transition, "transition");
        x1 x1Var = this.f325400d;
        x1Var.f(this);
        TextView textView = this.f325401e;
        textView.getLayoutParams().height = -2;
        textView.setLayoutParams(textView.getLayoutParams());
        textView.setMaxLines(x1Var.f325495p);
        x1Var.f325480a.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), x1Var.f325482c);
        textView.setText(z05.d.a(a3.f181960a, x1Var.f325485f));
        x1Var.getClass();
    }
}
