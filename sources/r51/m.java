package r51;

import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes11.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f342157d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f342158e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n1 f342159f;

    public m(n1 n1Var, ImageView imageView, FrameLayout.LayoutParams layoutParams) {
        this.f342159f = n1Var;
        this.f342157d = imageView;
        this.f342158e = layoutParams;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f342159f.f342196c.addView(this.f342157d, this.f342158e);
        synchronized (this.f342159f.R) {
            n1 n1Var = this.f342159f;
            n1Var.R.add(new f1(n1Var, this.f342157d));
        }
    }
}
