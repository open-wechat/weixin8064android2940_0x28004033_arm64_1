package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class k5 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f84598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.h2 f84599e;

    public k5(Context context, com.tencent.mm.ui.widget.dialog.h2 h2Var) {
        this.f84598d = context;
        this.f84599e = h2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        Activity activityA = mt4.a.a(this.f84598d);
        if (activityA != null) {
            activityA.finish();
        }
        this.f84599e.setOnCancelListener(null);
    }
}
