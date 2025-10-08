package qt2;

import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f340091d;

    public y(b0 b0Var) {
        this.f340091d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView;
        b0 b0Var = this.f340091d;
        if (b0Var.f339736f != null) {
            int i16 = b0Var.f339735e.f130059w;
            WeakReference weakReference = b0Var.f339734d;
            if (weakReference == null || (textView = (TextView) weakReference.get()) == null) {
                return;
            }
            b0.c(textView, i16);
            b0.f339733h.remove(textView);
        }
    }
}
