package ue;

import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.y2;

/* loaded from: classes8.dex */
public abstract class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f372554d = {false};

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.appbrand.widget.q qVar;
        boolean[] zArr = this.f372554d;
        try {
            if (!zArr[0]) {
                y2 y2Var = (y2) this;
                View view = y2Var.f86898e;
                view.sendAccessibilityEvent(32768);
                int i16 = 0;
                while (true) {
                    AppBrandRuntime appBrandRuntime = y2Var.f86900g;
                    int childCount = appBrandRuntime.f70478r.getChildCount();
                    qVar = appBrandRuntime.f70478r;
                    if (i16 >= childCount) {
                        break;
                    }
                    View childAt = qVar.getChildAt(i16);
                    if (y2Var.f86899f.getView() != childAt) {
                        childAt.setImportantForAccessibility(4);
                    }
                    i16++;
                }
                qVar.f86601g = true;
                qVar.f86602h = view;
            }
        } finally {
            zArr[0] = true;
        }
    }
}
