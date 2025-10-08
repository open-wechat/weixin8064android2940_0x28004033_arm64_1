package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;
import android.content.res.Resources;

/* loaded from: classes7.dex */
public class mo implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no f151830d;

    public mo(no noVar) {
        this.f151830d = noVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        if (this.f151830d.f151859d.f151363w != null) {
            rg0.j1.i();
            rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX, this.f151830d.f151859d.f151363w);
            cp cpVar = this.f151830d.f151859d.f151363w;
            cpVar.f151467i = 0;
            cpVar.f151465g = 0;
            cpVar.f151466h = 0;
            cpVar.f151468m.clear();
            cpVar.f151469n.clear();
            cpVar.b();
            fp fpVar = cpVar.f151463e;
            if (fpVar != null) {
                String str = UnfamiliarContactDetailUI.C;
                ((lo) fpVar).f151792a.M6(true);
            }
            ((rd5.t0) rd5.t0.f344539d).g(cpVar);
        }
        UnfamiliarContactDetailUI.K6(this.f151830d.f151859d, false);
    }
}
