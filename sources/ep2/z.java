package ep2;

import android.content.DialogInterface;
import com.tencent.mm.ui.widget.dialog.g0;

/* loaded from: classes6.dex */
public final class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f223009d;

    public z(a0 a0Var) {
        this.f223009d = a0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        g0 g0Var = dialogInterface instanceof g0 ? (g0) dialogInterface : null;
        String strH = g0Var != null ? g0Var.h() : null;
        if (strH == null) {
            strH = "";
        }
        di5.l lVar = this.f223009d.f222949m;
        if (lVar != null) {
        }
    }
}
