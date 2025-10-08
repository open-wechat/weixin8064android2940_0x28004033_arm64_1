package md2;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class r3 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q2 f304177d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f304178e;

    public r3(kotlinx.coroutines.q2 q2Var, kotlin.jvm.internal.h0 h0Var) {
        this.f304177d = q2Var;
        this.f304178e = h0Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kotlinx.coroutines.q2 q2Var = this.f304177d;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f304178e.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
    }
}
