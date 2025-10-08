package xp4;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class w3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d4 f426170d;

    public w3(d4 d4Var) {
        this.f426170d = d4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        d4 d4Var = this.f426170d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = d4Var.f425923e;
        if (g0Var != null) {
            g0Var.dismiss();
            d4Var.f425923e = null;
        }
        d4Var.e();
        gr.h hVar = d4Var.f425924f;
        if (hVar != null) {
            hVar.a(false);
        }
    }
}
