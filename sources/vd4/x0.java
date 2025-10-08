package vd4;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f381145d;

    public x0(p1 p1Var) {
        this.f381145d = p1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p1 p1Var;
        pd4.a aVar;
        com.tencent.mm.ui.widget.dialog.g0 g0VarX;
        i iVar = this.f381145d.f381105s;
        if (iVar != null) {
            final com.tencent.mm.plugin.voip.model.d0 d0Var = (com.tencent.mm.plugin.voip.model.d0) iVar;
            if (d0Var.C || d0Var.f166324g == null || d0Var.f166324g.J4() == null || (p1Var = d0Var.f166323f) == null || (aVar = p1Var.f381089c) == null || ((rd4.a) aVar).f344468j) {
                return;
            }
            if (Build.MANUFACTURER.equalsIgnoreCase("meizu") && !yn.e.d() && eo.h.a(29)) {
                return;
            }
            if (eo.h.c(28)) {
                m2.j("MicroMsg.Voip.NewVoipMgr", "api level: %s, in keyguard, ignore", Integer.valueOf(Build.VERSION.SDK_INT));
                return;
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11306, 0, 0);
            if (!((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).fa(d0Var.f166324g.J4(), "android.permission.CAMERA", 19, "", "", new pp4.b0() { // from class: com.tencent.mm.plugin.voip.model.d0$$e
                @Override // pp4.b0
                public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
                    final d0 d0Var2 = d0Var;
                    d0Var2.getClass();
                    if (iArr[0] != 0) {
                        tw4.e1.B(d0Var2.f166324g.J4(), d0Var2.f166324g.J4().getResources().getString(R.string.hh8), d0Var2.f166324g.J4().getResources().getString(R.string.f46760aq2), d0Var2.f166324g.J4().getResources().getString(R.string.kct), d0Var2.f166324g.J4().getResources().getString(R.string.f46425vi), false, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.d0$$g
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i17) {
                                d0 d0Var3 = d0Var2;
                                d0Var3.getClass();
                                dialogInterface.dismiss();
                                h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
                                Context contextJ4 = d0Var3.f166324g.J4();
                                ((g70.f) jVar).getClass();
                                pp4.u.g(contextJ4);
                            }
                        }, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.d0$$h
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i17) {
                                d0Var2.r0(4103);
                                yc4.v.fa().k();
                                dialogInterface.dismiss();
                            }
                        });
                    }
                }
            })) {
                d0Var.C = true;
                return;
            }
            try {
                g0VarX = tw4.e1.x(d0Var.f166324g.J4(), d0Var.f166324g.J4().getString(R.string.kcm), null, d0Var.f166324g.J4().getString(R.string.f46425vi), new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.voip.model.d0$$f
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i16) {
                        d0Var.r0(4103);
                        yc4.v.fa().k();
                        dialogInterface.dismiss();
                    }
                });
            } catch (Exception e16) {
                m2.n("MicroMsg.Voip.NewVoipMgr", e16, "failed to show alert", new Object[0]);
                g0VarX = null;
            }
            if (g0VarX == null) {
                m2.e("MicroMsg.Voip.NewVoipMgr", "new dialog failed", null);
                return;
            }
            g0VarX.setCancelable(false);
            g0VarX.setCanceledOnTouchOutside(false);
            g0VarX.show();
            d0Var.C = true;
        }
    }
}
