package com.tencent.mm.plugin.mv.ui.uic;

import android.view.View;
import android.widget.TextView;

/* loaded from: classes10.dex */
public final class i5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z5 f142388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f142389e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f142390f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(z5 z5Var, long j16, j5 j5Var) {
        super(0);
        this.f142388d = z5Var;
        this.f142389e = j16;
        this.f142390f = j5Var;
    }

    @Override // di5.a
    public Object invoke() {
        xa3.q qVar;
        z5 z5Var = this.f142388d;
        if (z5Var.D3().getChildCount() > 0) {
            View childAt = z5Var.D3().getChildAt(0);
            float f16 = (-childAt.getLeft()) / z5Var.f142768v;
            float width = (z5Var.D3().getWidth() - childAt.getLeft()) / z5Var.f142768v;
            long j16 = this.f142389e;
            z5Var.F3().setCursorPos(((j16 - f16) * 1.0f) / (width - f16));
            xa3.q qVar2 = z5Var.f142769w;
            if (qVar2 != null) {
                ((TextView) ((oh5.n) z5Var.f142763q).getValue()).setText(qVar2.c(((int) j16) + qVar2.f421950e + 33));
            }
            j5 j5Var = this.f142390f;
            if (j5Var.f142406a > j16 && (qVar = z5Var.f142769w) != null) {
                ca3.t.g().a().c(qVar.f421950e);
            }
            j5Var.f142406a = j16;
        }
        return oh5.f0.f319900a;
    }
}
