package r93;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;

/* loaded from: classes9.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f343628d;

    public t(e0 e0Var) {
        this.f343628d = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById = this.f343628d.getRootView().findViewById(R.id.jv9);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = MultiTaskUIC.f141772J;
        marginLayoutParams.topMargin = 0;
        int i16 = MultiTaskUIC.P;
        marginLayoutParams.width = i16;
        marginLayoutParams.height = (int) (i16 * MultiTaskUIC.Z);
        viewFindViewById.setLayoutParams(marginLayoutParams);
    }
}
