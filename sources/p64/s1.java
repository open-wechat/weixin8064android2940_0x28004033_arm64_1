package p64;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes9.dex */
public final class s1 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f325429d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f325430e;

    /* renamed from: f */
    public final /* synthetic */ x1 f325431f;

    /* renamed from: g */
    public final /* synthetic */ CharSequence f325432g;

    /* renamed from: h */
    public final /* synthetic */ CharSequence f325433h;

    /* renamed from: i */
    public final /* synthetic */ int f325434i;

    /* renamed from: m */
    public final /* synthetic */ di5.q f325435m;

    /* renamed from: n */
    public final /* synthetic */ CharSequence f325436n;

    /* renamed from: o */
    public final /* synthetic */ di5.l f325437o;

    public s1(TextView textView, di5.l lVar, x1 x1Var, CharSequence charSequence, CharSequence charSequence2, int i16, di5.q qVar, CharSequence charSequence3, di5.l lVar2) {
        this.f325429d = textView;
        this.f325430e = lVar;
        this.f325431f = x1Var;
        this.f325432g = charSequence;
        this.f325433h = charSequence2;
        this.f325434i = i16;
        this.f325435m = qVar;
        this.f325436n = charSequence3;
        this.f325437o = lVar2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        TextView textView = this.f325429d;
        textView.removeOnLayoutChangeListener(this);
        if (textView.getLayout() != null) {
            TextView textView2 = this.f325429d;
            textView2.post(new r1(this.f325431f, this.f325432g, this.f325433h, this.f325434i, this.f325435m, this.f325430e, this.f325436n, textView2, this.f325437o));
        } else {
            CharSequence text = textView.getText();
            kotlin.jvm.internal.o.f(text, "getText(...)");
            this.f325430e.invoke(text);
        }
    }
}
