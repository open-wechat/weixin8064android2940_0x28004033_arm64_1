package fl3;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import wq4.c96;

/* loaded from: classes9.dex */
public final class f4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231359d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c96 f231360e;

    public f4(RepairerPatchDemoUI repairerPatchDemoUI, c96 c96Var) {
        this.f231359d = repairerPatchDemoUI;
        this.f231360e = c96Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        n70.y yVar = (n70.y) bv4.n0.c(n70.y.class);
        AppCompatActivity context = this.f231359d.getContext();
        c96 c96Var = this.f231360e;
        String str = c96Var.f396245e;
        ((m70.c) yVar).getClass();
        com.tencent.mm.pluginsdk.model.app.o1.d(context, str, null, false);
        if (c96Var.f396257t != 4) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 50L, 1L, false);
        } else {
            ((du.e0) ((eu.l0) bv4.n0.c(eu.l0.class))).getClass();
            fy2.f.k(123);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 123L, 1L, false);
        }
        dialogInterface.dismiss();
    }
}
