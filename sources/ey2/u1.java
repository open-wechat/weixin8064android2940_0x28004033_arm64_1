package ey2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class u1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ v1 f224596d;

    public u1(v1 v1Var) {
        this.f224596d = v1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = (TextView) this.f224596d.findViewById(R.id.h59);
        if (textView != null) {
            textView.sendAccessibilityEvent(8);
        }
    }
}
