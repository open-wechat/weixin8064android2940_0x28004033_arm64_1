package ld2;

import android.widget.TextView;

/* loaded from: classes2.dex */
public final class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f297734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f297735e;

    public o1(n1 n1Var, TextView textView) {
        this.f297734d = n1Var;
        this.f297735e = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f297735e;
        textView.getPaint().setShader(this.f297734d.a(textView.getWidth(), textView.getHeight()));
        textView.invalidate();
    }
}
