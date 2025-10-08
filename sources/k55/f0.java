package k55;

import android.view.View;
import com.tencent.mm.ui.kk;

/* loaded from: classes12.dex */
public final class f0 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f286454d;

    public f0(k0 k0Var) {
        this.f286454d = k0Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        k0 k0Var = this.f286454d;
        int iF = k0Var.f();
        k0Var.getClass();
        if (iF > 0) {
            int[] iArr = k0Var.I;
            int[] iArr2 = {iArr[0], iArr[1]};
            k0Var.f286472h.getLocationInWindow(iArr);
            kk.a("SelectableEditTextHelper", "LayoutChangeFromWindow l:%d,t:%d,r:%d,b:%d,oldl:%d,oldt:%d,oldr:%d,oldb:%d,oldx:%d, newx:%d, oldy:%d, newy:%d", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27), Integer.valueOf(i28), Integer.valueOf(i29), Integer.valueOf(iArr2[0]), Integer.valueOf(k0Var.I[0]), Integer.valueOf(iArr2[1]), Integer.valueOf(k0Var.I[1]));
            if (i17 == i27 && i19 == i29 && iArr2[1] == k0Var.I[1]) {
                return;
            }
            k0Var.a();
        }
    }
}
