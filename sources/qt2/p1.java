package qt2;

import android.widget.TextView;

/* loaded from: classes10.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f339963d;

    public p1(q1 q1Var, TextView textView) {
        this.f339963d = textView;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = this.f339963d;
        if (8 == textView.getVisibility()) {
            return;
        }
        textView.animate().alpha(0.0f).setDuration(300L).withEndAction(new o1(this));
    }
}
