package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class o4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68547a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f68548b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68549c;

    public o4(LaunchAAUI launchAAUI, String str, Context context) {
        this.f68549c = launchAAUI;
        this.f68547a = str;
        this.f68548b = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        cVar.a(0);
        LaunchAAUI launchAAUI = this.f68549c;
        Dialog dialog = launchAAUI.U;
        if (dialog != null) {
            dialog.dismiss();
        }
        boolean zBooleanValue = ((Boolean) cVar.a(0)).booleanValue();
        Context context = this.f68548b;
        if (!zBooleanValue) {
            co.a.makeText(context, R.string.f48211ga2, 1).show();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 10);
            return null;
        }
        String str = this.f68547a;
        LaunchAAUI.Y6(launchAAUI, str);
        co.a.makeText(context, R.string.gas, 1).show();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 9);
        ((hm.k0) ((r53.s3) bv4.n0.c(r53.s3.class))).aa(str);
        return null;
    }
}
