package wm2;

import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.view.FinderHighLightTopicEditView;

/* loaded from: classes2.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f393651d;

    public v(c0 c0Var) {
        this.f393651d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f393651d;
        c0Var.d().setVisibility(8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        View decorView = c0Var.f393574d.getWindow().getDecorView();
        kotlin.jvm.internal.o.e(decorView, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) decorView).addView(c0Var.d(), layoutParams);
        FinderHighLightTopicEditView finderHighLightTopicEditViewD = c0Var.d();
        t tVar = new t(c0Var);
        u uVar = new u(c0Var);
        finderHighLightTopicEditViewD.getClass();
        finderHighLightTopicEditViewD.f123352i = tVar;
        finderHighLightTopicEditViewD.f123353m = uVar;
    }
}
