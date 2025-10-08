package xn2;

import android.content.DialogInterface;
import android.widget.EditText;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.mm.ui.widget.edittext.PasterEditText;

/* loaded from: classes7.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f425467d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f425468e;

    public f(g0 g0Var, com.tencent.mm.ui.widget.dialog.g gVar) {
        this.f425467d = g0Var;
        this.f425468e = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        g0 g0Var = this.f425467d;
        g0Var.dismiss();
        com.tencent.mm.ui.widget.dialog.g gVar = this.f425468e;
        if (gVar != null) {
            String strH = g0Var.h();
            EditText editText = g0Var.f198412r;
            gVar.a(true, strH, editText instanceof PasterEditText ? ((PasterEditText) editText).getPasterLen() : 0);
        }
    }
}
