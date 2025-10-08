package fl3;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f231524d;

    public y(TextView textView) {
        this.f231524d = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f231524d.setText("Warn Text");
    }
}
