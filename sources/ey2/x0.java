package ey2;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f224604d;

    public x0(y0 y0Var) {
        this.f224604d = y0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewGroup viewGroup = (ViewGroup) this.f224604d.findViewById(R.id.h4j);
        if (viewGroup != null) {
            viewGroup.sendAccessibilityEvent(8);
        }
    }
}
