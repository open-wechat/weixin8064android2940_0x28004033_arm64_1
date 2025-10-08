package com.tencent.mm.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes.dex */
public class o3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f196270d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f196271e;

    public o3(Runnable runnable, Context context) {
        this.f196270d = runnable;
        this.f196271e = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f196270d.run();
        if (oj.y()) {
            boolean zA = oj.A();
            Context context = this.f196271e;
            if (zA && context.getResources().getConfiguration().orientation == 1) {
                return;
            }
            oq4.l.u(context, ".ui.EmptyActivity", new Intent(), null);
        }
    }
}
