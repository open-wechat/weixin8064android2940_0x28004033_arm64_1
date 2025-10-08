package com.tencent.mm.ui.tools;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.applet.SecurityImage;

/* loaded from: classes13.dex */
public class g6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NewTaskUI f197137d;

    public g6(NewTaskUI newTaskUI) {
        this.f197137d = newTaskUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        StringBuilder sb6 = new StringBuilder("dkwt dlg imgSid:");
        NewTaskUI newTaskUI = this.f197137d;
        sb6.append(newTaskUI.f196892g.f197059b);
        sb6.append(" img len");
        sb6.append(newTaskUI.f196892g.f197061d.length);
        sb6.append(" ");
        sb6.append(eo.k.c());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewTaskUI", sb6.toString(), null);
        SecurityImage securityImage = newTaskUI.f196891f;
        if (securityImage == null) {
            return;
        }
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(newTaskUI.f196892g.f197062e, securityImage.getSecImgCode(), newTaskUI.f196891f.getSecImgSid(), newTaskUI.f196891f.getSecImgEncryptKey());
        nt0.n8.e().g(v0Var);
        NewTaskUI newTaskUI2 = this.f197137d;
        newTaskUI2.f196893h = tw4.e1.P(newTaskUI2, newTaskUI2.getString(R.string.yv), newTaskUI.getString(R.string.gic), true, true, new f6(this, v0Var));
    }
}
