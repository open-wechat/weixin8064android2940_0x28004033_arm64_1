package f45;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import n25.l0;

/* loaded from: classes7.dex */
public final class k extends k10.g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    /* JADX WARN: Removed duplicated region for block: B:142:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0127  */
    @Override // k10.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public cn.a I3(e15.a r13, f15.d r14) {
        /*
            Method dump skipped, instructions count: 797
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f45.k.I3(e15.a, f15.d):cn.a");
    }

    @Override // k10.g
    public View J3(cn.a aVar) {
        ux4.i model = (ux4.i) aVar;
        kotlin.jvm.internal.o.g(model, "model");
        l0 l0Var = new l0();
        ux4.i iVar = l0Var.f308483c;
        l0Var.f308483c = model;
        l0Var.c(iVar, model);
        return l0Var.a(getActivity());
    }

    @Override // k10.g
    public void L3(View previewChattingView) {
        kotlin.jvm.internal.o.g(previewChattingView, "previewChattingView");
        previewChattingView.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
    }
}
