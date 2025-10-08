package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s4 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f68583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68584b;

    public s4(LaunchAAUI launchAAUI, Context context) {
        this.f68584b = launchAAUI;
        this.f68583a = context;
    }

    @Override // e65.e
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "onInterrupt: %s", obj);
        LaunchAAUI launchAAUI = this.f68584b;
        Dialog dialog = launchAAUI.U;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (obj != null && (obj instanceof String) && !obj.toString().equalsIgnoreCase("ok")) {
            tw4.e1.D(this.f68583a, obj.toString(), "", launchAAUI.getString(R.string.ga_), false, new q4(this));
        } else if (obj == null || !(obj instanceof wq4.g0)) {
            Context context = this.f68583a;
            if (obj == null || !(obj instanceof wq4.a)) {
                co.a.makeText(context, R.string.f48211ga2, 1).show();
            } else {
                wq4.a aVar = (wq4.a) obj;
                String str = aVar.f394323e;
                String str2 = aVar.f394324f;
                String str3 = aVar.f394325g;
                com.tencent.mm.ui.widget.dialog.a aVar2 = new com.tencent.mm.ui.widget.dialog.a();
                aVar2.f198335s = str;
                aVar2.f198338v = str3;
                aVar2.E = new r4(this, aVar);
                aVar2.f198339w = str2;
                com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
                g0Var.e(aVar2);
                com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar2.f198329m;
                if (a0Var != null) {
                    a0Var.a(g0Var.f198412r);
                }
                g0Var.show();
            }
        } else {
            iz0.o.e(launchAAUI.getContext(), (wq4.g0) obj);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 10);
    }
}
