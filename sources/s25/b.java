package s25;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f351519d;

    public b(TextView textView) {
        this.f351519d = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f351519d;
        textView.requestLayout();
        textView.invalidate();
    }
}
