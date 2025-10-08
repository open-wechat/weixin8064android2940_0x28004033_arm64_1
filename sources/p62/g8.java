package p62;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class g8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f324770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l8 f324771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnCancelListener f324772f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8(boolean z16, l8 l8Var, DialogInterface.OnCancelListener onCancelListener) {
        super(0);
        this.f324770d = z16;
        this.f324771e = l8Var;
        this.f324772f = onCancelListener;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f324770d;
        l8 l8Var = this.f324771e;
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = l8Var.f324942v1;
            DialogInterface.OnCancelListener onCancelListener = this.f324772f;
            if (r3Var == null) {
                l8Var.f324942v1 = com.tencent.mm.ui.widget.dialog.r3.g(l8Var.getActivity(), l8Var.getActivity().getString(R.string.f9y), true, 2, onCancelListener);
            } else {
                if (r3Var.isShowing() ? false : true) {
                    com.tencent.mm.ui.widget.dialog.r3 r3Var2 = l8Var.f324942v1;
                    if (r3Var2 != null) {
                        r3Var2.setOnCancelListener(onCancelListener);
                    }
                    com.tencent.mm.ui.widget.dialog.r3 r3Var3 = l8Var.f324942v1;
                    if (r3Var3 != null) {
                        r3Var3.show();
                    }
                }
            }
        } else {
            com.tencent.mm.ui.widget.dialog.r3 r3Var4 = l8Var.f324942v1;
            if (r3Var4 != null) {
                r3Var4.dismiss();
            }
        }
        return oh5.f0.f319900a;
    }
}
