package mi3;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes4.dex */
public final class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f305521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f305522e;

    public g(boolean z16, l lVar) {
        this.f305521d = z16;
        this.f305522e = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        if (this.f305521d) {
            yi3.h.f437076a.n("KEY_WESEE_DIALOG_OPERATION", 2);
        } else {
            yi3.h.f437076a.n("KEY_WESEE_DIALOG_OPERATION", 4);
        }
        m2.j("MicroMsg.EditCropVideoPlugin", "dialog cancel", null);
        l lVar = this.f305522e;
        g0 g0Var = lVar.f305540q;
        if (g0Var != null) {
            kotlin.jvm.internal.o.e(g0Var, "null cannot be cast to non-null type android.app.Dialog");
            if (g0Var.isShowing()) {
                g0 g0Var2 = lVar.f305540q;
                if (g0Var2 != null) {
                    g0Var2.dismiss();
                }
                m2.j("MicroMsg.EditCropVideoPlugin", "click no dismiss dialog", null);
            }
        }
    }
}
