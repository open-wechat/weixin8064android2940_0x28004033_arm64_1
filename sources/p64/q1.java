package p64;

import android.widget.TextView;
import androidx.transition.Transition;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class q1 extends n5.d1 {

    /* renamed from: d */
    public final /* synthetic */ x1 f325405d;

    /* renamed from: e */
    public final /* synthetic */ TextView f325406e;

    /* renamed from: f */
    public final /* synthetic */ CharSequence f325407f;

    public q1(x1 x1Var, TextView textView, CharSequence charSequence) {
        this.f325405d = x1Var;
        this.f325406e = textView;
        this.f325407f = charSequence;
    }

    @Override // n5.b1
    public void d(Transition transition) {
        kotlin.jvm.internal.o.g(transition, "transition");
        x1 x1Var = this.f325405d;
        x1Var.f(this);
        TextView textView = this.f325406e;
        textView.getLayoutParams().height = -2;
        textView.setLayoutParams(textView.getLayoutParams());
        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), x1Var.f325482c);
        textView.setText(z05.d.a(a3.f181960a, this.f325407f));
        x1Var.getClass();
    }
}
