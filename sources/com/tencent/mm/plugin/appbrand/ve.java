package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class ve extends wd1.b {
    public final /* synthetic */ k6 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve(Context context, final k6 k6Var) {
        super(context);
        this.X = k6Var;
        setCanceledOnTouchOutside(false);
        setCancelable(false);
        s(com.tencent.mm.sdk.platformtools.a3.j(k6Var.M1() ? R.string.f46589a03 : R.string.f46588a02));
        w(R.string.f46587a01, new DialogInterface.OnClickListener() { // from class: com.tencent.mm.plugin.appbrand.ve$$a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i16) {
                k6 k6Var2 = k6Var;
                k91.b bVar = k91.b.f287800d;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.RuntimeRestartHelper", "restartAppImplOnLaunchRequestedLatestVersion appId:%s", k6Var2.f70470m);
                new qe$$a(k6Var2, bVar).run();
            }
        });
    }
}
