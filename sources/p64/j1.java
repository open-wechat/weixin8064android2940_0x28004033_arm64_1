package p64;

import android.widget.TextView;
import androidx.transition.Transition;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes10.dex */
public final class j1 extends n5.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f325355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f325356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CharSequence f325357f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f325358g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CharSequence f325359h;

    public j1(x1 x1Var, TextView textView, CharSequence charSequence, di5.l lVar, CharSequence charSequence2) {
        this.f325355d = x1Var;
        this.f325356e = textView;
        this.f325357f = charSequence;
        this.f325358g = lVar;
        this.f325359h = charSequence2;
    }

    @Override // n5.b1
    public void d(Transition transition) {
        kotlin.jvm.internal.o.g(transition, "transition");
        x1 x1Var = this.f325355d;
        x1Var.f(this);
        TextView textView = this.f325356e;
        textView.getLayoutParams().height = -2;
        textView.setLayoutParams(textView.getLayoutParams());
        textView.setText(z05.d.a(a3.f181960a, this.f325357f));
        di5.l lVar = this.f325358g;
        if (lVar != null) {
            lVar.invoke(this.f325359h);
        }
        x1Var.getClass();
    }
}
