package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.plugin.scanner.ui.BaseScanUI;
import com.tencent.mm.plugin.scanner.ui.ScanUIRectView;
import com.tencent.mm.plugin.scanner.view.BaseScanMaskView;

/* loaded from: classes13.dex */
public final class a2 implements xn3.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b2 f149480a;

    public a2(b2 b2Var) {
        this.f149480a = b2Var;
    }

    @Override // xn3.q
    public void a(xn3.a0 result, int i16, String str) {
        kotlin.jvm.internal.o.g(result, "result");
    }

    @Override // xn3.q
    public boolean b(xn3.d0 scanProductResult) {
        kotlin.jvm.internal.o.g(scanProductResult, "scanProductResult");
        return false;
    }

    @Override // xn3.q
    public void c(xn3.a0 result) {
        kotlin.jvm.internal.o.g(result, "result");
    }

    @Override // xn3.q
    public void d(xn3.a0 result, int i16, String str) {
        kotlin.jvm.internal.o.g(result, "result");
        b2 b2Var = this.f149480a;
        long j16 = b2Var.f149497c;
        long j17 = result.f425489b;
        if (j16 == j17) {
            y1 y1Var = b2Var.f149496b;
            if (y1Var != null) {
                y1Var.a(result, result.f425488a, j17, i16, str);
            }
            ScanUIRectView scanUIRectView = ((BaseScanUI) b2Var.f149495a).f149826f;
            BaseScanMaskView scanMaskView = scanUIRectView != null ? scanUIRectView.getScanMaskView() : null;
            if (scanMaskView != null) {
                scanMaskView.s(false, null);
            }
        }
    }

    @Override // xn3.q
    public void e(xn3.a0 result) {
        y1 y1Var;
        kotlin.jvm.internal.o.g(result, "result");
        b2 b2Var = this.f149480a;
        if (b2Var.f149497c != result.f425489b || (y1Var = b2Var.f149496b) == null) {
            return;
        }
        y1Var.b(result);
    }
}
