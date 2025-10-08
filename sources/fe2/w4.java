package fe2;

import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import com.tencent.mm.plugin.finder.live.plugin.vf;

/* loaded from: classes3.dex */
public final class w4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vf f228375e;

    public w4(l5 l5Var, vf vfVar) {
        this.f228374d = l5Var;
        this.f228375e = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l5 l5Var = this.f228374d;
        nr nrVar = l5Var.f228209w;
        if (nrVar != null) {
            nrVar.Q = null;
        }
        ViewGroup.LayoutParams layoutParams = this.f228375e.f3734d.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.removeRule(12);
            layoutParams2.addRule(2, l5Var.f228199s);
        }
    }
}
