package com.tencent.mm.plugin.scanner.model;

import android.content.DialogInterface;
import com.tencent.mm.plugin.scanner.ui.BaseScanUI;

/* loaded from: classes13.dex */
public final class z1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f149792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f149793e;

    public z1(b2 b2Var, long j16) {
        this.f149792d = b2Var;
        this.f149793e = j16;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScanProductForGalleryHelper", "processGoodsImage onCancel and resumeScan", null);
        b2 b2Var = this.f149792d;
        if (b2Var.f149497c == this.f149793e) {
            y1 y1Var = b2Var.f149496b;
        }
        ((BaseScanUI) b2Var.f149495a).g7();
        xn3.w wVar = b2Var.f149499e;
    }
}
