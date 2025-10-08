package ef4;

import android.widget.TextView;

/* loaded from: classes2.dex */
public final class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f221127d;

    public y3(TextView textView) {
        this.f221127d = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextView textView = this.f221127d;
        textView.setX((-textView.getWidth()) / 2.0f);
        textView.setY((-textView.getHeight()) / 2.0f);
    }
}
