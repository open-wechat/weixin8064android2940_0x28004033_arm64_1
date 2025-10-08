package mi3;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes4.dex */
public final class e implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f305518d;

    public e(l lVar) {
        this.f305518d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.EditCropVideoPlugin", "dialog cancel", null);
        l lVar = this.f305518d;
        g0 g0Var = lVar.f305541r;
        if (g0Var != null) {
            kotlin.jvm.internal.o.e(g0Var, "null cannot be cast to non-null type android.app.Dialog");
            if (g0Var.isShowing()) {
                g0 g0Var2 = lVar.f305541r;
                if (g0Var2 != null) {
                    g0Var2.dismiss();
                }
                m2.j("MicroMsg.EditCropVideoPlugin", "click no dismiss dialog", null);
            }
        }
    }
}
