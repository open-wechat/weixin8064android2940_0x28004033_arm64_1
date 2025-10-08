package b45;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class r4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t4 f12298d;

    public r4(t4 t4Var) {
        this.f12298d = t4Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        t4 t4Var = this.f12298d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = t4Var.f12351a;
        if (g0Var != null) {
            g0Var.dismiss();
            t4Var.f12351a = null;
        }
        ((w1) t4Var.f12352b).f12426a.finish();
    }
}
