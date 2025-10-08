package fe2;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.plugin.finder.live.plugin.vf;

/* loaded from: classes3.dex */
public final class v4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f228359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228360e;

    public v4(vf vfVar, l5 l5Var) {
        this.f228359d = vfVar;
        this.f228360e = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup.LayoutParams layoutParams = this.f228359d.f3734d.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            l5 l5Var = this.f228360e;
            nr nrVar = l5Var.f228209w;
            if (nrVar != null) {
                nrVar.Q = null;
            }
            layoutParams2.removeRule(12);
            layoutParams2.addRule(2, l5Var.f228199s);
        }
    }
}
