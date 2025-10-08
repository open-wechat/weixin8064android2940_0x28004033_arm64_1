package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class k4 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68511a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f68512b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68513c;

    public k4(LaunchAAUI launchAAUI, String str, Context context) {
        this.f68513c = launchAAUI;
        this.f68511a = str;
        this.f68512b = context;
    }

    @Override // a65.a
    public Object call(Object obj) {
        Boolean bool = (Boolean) obj;
        LaunchAAUI launchAAUI = this.f68513c;
        Dialog dialog = launchAAUI.U;
        if (dialog != null) {
            dialog.dismiss();
        }
        boolean zBooleanValue = bool.booleanValue();
        Context context = this.f68512b;
        if (!zBooleanValue) {
            co.a.makeText(context, R.string.f48211ga2, 1).show();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 5);
            return null;
        }
        String str = this.f68511a;
        LaunchAAUI.Y6(launchAAUI, str);
        co.a.makeText(context, R.string.gas, 1).show();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 4);
        ((hm.k0) ((r53.s3) bv4.n0.c(r53.s3.class))).aa(str);
        return null;
    }
}
