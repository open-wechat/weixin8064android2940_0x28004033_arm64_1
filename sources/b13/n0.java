package b13;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class n0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t0 f11039d;

    public n0(t0 t0Var) {
        this.f11039d = t0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        s0 s0Var = this.f11039d.f11057b;
        if (s0Var != null) {
            com.tencent.mm.plugin.location.ui.impl.o0 o0Var = (com.tencent.mm.plugin.location.ui.impl.o0) s0Var;
            o0Var.Y.f419294y = o0Var.f136063i.f136134f.getZoom();
            o0Var.f136058d.finish();
        }
    }
}
