package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class s0 extends w3.p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f5556a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t0 f5557b;

    public s0(t0 t0Var, WeakReference weakReference) {
        this.f5557b = t0Var;
        this.f5556a = weakReference;
    }

    @Override // w3.p
    public void c(int i16) {
    }

    @Override // w3.p
    public void d(Typeface typeface) {
        t0 t0Var = this.f5557b;
        if (t0Var.f5571k) {
            t0Var.f5570j = typeface;
            TextView textView = (TextView) this.f5556a.get();
            if (textView != null) {
                textView.setTypeface(typeface, t0Var.f5569i);
            }
        }
    }
}
