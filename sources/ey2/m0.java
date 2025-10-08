package ey2;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n0 f224558d;

    public m0(n0 n0Var) {
        this.f224558d = n0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = (TextView) this.f224558d.findViewById(R.id.h3r);
        if (textView != null) {
            textView.sendAccessibilityEvent(8);
        }
    }
}
