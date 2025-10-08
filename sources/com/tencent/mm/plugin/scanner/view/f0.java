package com.tencent.mm.plugin.scanner.view;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.ScanPassportResultEvent;
import com.tencent.mm.plugin.scanner.ui.m1;
import com.tencent.mm.sdk.platformtools.e4;

/* loaded from: classes10.dex */
public final class f0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f150564d;

    public f0(t0 t0Var) {
        this.f150564d = t0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        t0 t0Var = this.f150564d;
        e4 e4Var = t0Var.f150625v;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = t0Var.I;
        if (e4Var2 != null) {
            e4Var2.d();
        }
        e4 e4Var3 = t0Var.P;
        if (e4Var3 != null) {
            e4Var3.d();
        }
        u uVar = t0Var.f150621r;
        if (uVar != null) {
            ScanPassportResultEvent scanPassportResultEvent = new ScanPassportResultEvent();
            scanPassportResultEvent.f52079g.f214495a = 0;
            scanPassportResultEvent.e();
            ((m1) uVar).f150252a.finish();
        }
    }
}
