package xp4;

import android.content.DialogInterface;
import android.widget.EditText;
import com.tencent.mm.ui.widget.edittext.PasterEditText;

/* loaded from: classes7.dex */
public class c1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g0 f425914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g f425915e;

    public c1(com.tencent.mm.ui.widget.dialog.g0 g0Var, com.tencent.mm.ui.widget.dialog.g gVar) {
        this.f425914d = g0Var;
        this.f425915e = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f425914d;
        g0Var.dismiss();
        com.tencent.mm.ui.widget.dialog.g gVar = this.f425915e;
        if (gVar != null) {
            String strH = g0Var.h();
            EditText editText = g0Var.f198412r;
            gVar.a(true, strH, editText instanceof PasterEditText ? ((PasterEditText) editText).getPasterLen() : 0);
        }
    }
}
