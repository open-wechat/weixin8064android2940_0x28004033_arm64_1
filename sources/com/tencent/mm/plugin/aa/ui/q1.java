package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class q1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r1 f68563d;

    public q1(r1 r1Var) {
        this.f68563d = r1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f68563d.f68569d.finish();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 2, 10);
    }
}
