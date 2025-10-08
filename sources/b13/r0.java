package b13;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class r0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11051d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t0 f11052e;

    public r0(t0 t0Var, int i16) {
        this.f11052e = t0Var;
        this.f11051d = i16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        s0 s0Var = this.f11052e.f11057b;
        if (s0Var != null) {
            com.tencent.mm.plugin.location.ui.impl.o0 o0Var = (com.tencent.mm.plugin.location.ui.impl.o0) s0Var;
            o0Var.getClass();
            int i17 = this.f11051d;
            if (i17 == 0) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, "8", "", 0, 0);
                o0Var.I();
            } else if (i17 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10997, "8", "", 0, 0);
                o0Var.I();
            } else if (i17 == 2) {
                o0Var.I();
            }
        }
    }
}
