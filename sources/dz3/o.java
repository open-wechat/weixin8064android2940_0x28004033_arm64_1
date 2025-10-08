package dz3;

import android.app.Activity;
import android.content.DialogInterface;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public final class o implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ d0 f217617d;

    public o(d0 d0Var) {
        this.f217617d = d0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$onRequestPermissionsResult$2");
        dialogInterface.dismiss();
        h70.j jVar = (h70.j) n0.c(h70.j.class);
        Activity context = this.f217617d.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$onRequestPermissionsResult$2");
    }
}
