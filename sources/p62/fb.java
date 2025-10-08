package p62;

import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class fb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f324755d;

    /* renamed from: e */
    public final /* synthetic */ gb f324756e;

    /* renamed from: f */
    public final /* synthetic */ DialogInterface.OnCancelListener f324757f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(boolean z16, gb gbVar, DialogInterface.OnCancelListener onCancelListener) {
        super(0);
        this.f324755d = z16;
        this.f324756e = gbVar;
        this.f324757f = onCancelListener;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = this.f324755d;
        gb gbVar = this.f324756e;
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = gbVar.f324776J;
            DialogInterface.OnCancelListener onCancelListener = this.f324757f;
            if (r3Var == null) {
                gbVar.f324776J = com.tencent.mm.ui.widget.dialog.r3.g(gbVar.getActivity(), gbVar.getActivity().getString(R.string.f9y), true, 2, onCancelListener);
            } else {
                if (r3Var.isShowing() ? false : true) {
                    com.tencent.mm.ui.widget.dialog.r3 r3Var2 = gbVar.f324776J;
                    if (r3Var2 != null) {
                        r3Var2.setOnCancelListener(onCancelListener);
                    }
                    com.tencent.mm.ui.widget.dialog.r3 r3Var3 = gbVar.f324776J;
                    if (r3Var3 != null) {
                        r3Var3.show();
                    }
                }
            }
        } else {
            com.tencent.mm.ui.widget.dialog.r3 r3Var4 = gbVar.f324776J;
            if (r3Var4 != null) {
                r3Var4.dismiss();
            }
        }
        return oh5.f0.f319900a;
    }
}
