package wd2;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f390989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x3 f390990e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ DialogInterface.OnCancelListener f390991f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(boolean z16, x3 x3Var, DialogInterface.OnCancelListener onCancelListener) {
        super(0);
        this.f390989d = z16;
        this.f390990e = x3Var;
        this.f390991f = onCancelListener;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f390989d;
        x3 x3Var = this.f390990e;
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = x3Var.f391184y1;
            DialogInterface.OnCancelListener onCancelListener = this.f390991f;
            if (r3Var == null) {
                x3Var.f391184y1 = com.tencent.mm.ui.widget.dialog.r3.g(x3Var.getActivity(), x3Var.getActivity().getString(R.string.f9y), true, 2, onCancelListener);
            } else {
                if (r3Var.isShowing() ? false : true) {
                    com.tencent.mm.ui.widget.dialog.r3 r3Var2 = x3Var.f391184y1;
                    if (r3Var2 != null) {
                        r3Var2.setOnCancelListener(onCancelListener);
                    }
                    com.tencent.mm.ui.widget.dialog.r3 r3Var3 = x3Var.f391184y1;
                    if (r3Var3 != null) {
                        r3Var3.show();
                    }
                }
            }
        } else {
            com.tencent.mm.ui.widget.dialog.r3 r3Var4 = x3Var.f391184y1;
            if (r3Var4 != null) {
                r3Var4.dismiss();
            }
        }
        return oh5.f0.f319900a;
    }
}
