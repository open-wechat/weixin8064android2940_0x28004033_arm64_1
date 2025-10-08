package ko1;

import android.widget.TextView;
import java.util.Arrays;

/* loaded from: classes6.dex */
public final class l6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f292215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m6 f292216e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f292217f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f292218g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f292219h;

    public l6(TextView textView, m6 m6Var, int i16, TextView textView2, int i17) {
        this.f292215d = textView;
        this.f292216e = m6Var;
        this.f292217f = i16;
        this.f292218g = textView2;
        this.f292219h = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m6 m6Var = this.f292216e;
        String str = String.format(m6Var.f292241a, Arrays.copyOf(new Object[]{Integer.valueOf(this.f292217f)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        this.f292215d.setText(str);
        String str2 = String.format(m6Var.f292242b, Arrays.copyOf(new Object[]{Integer.valueOf(this.f292219h)}, 1));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        this.f292218g.setText(str2);
    }
}
