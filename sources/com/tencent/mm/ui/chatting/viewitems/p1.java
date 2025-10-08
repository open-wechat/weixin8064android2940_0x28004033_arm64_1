package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class p1 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f192025a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f192026b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ rn0.q f192027c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f192028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192029e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192030f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a0 f192031g;

    public p1(com.tencent.mm.ui.widget.dialog.r3 r3Var, boolean z16, rn0.q qVar, View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, a0 a0Var) {
        this.f192025a = r3Var;
        this.f192026b = z16;
        this.f192027c = qVar;
        this.f192028d = view;
        this.f192029e = cVar;
        this.f192030f = i8Var;
        this.f192031g = a0Var;
    }

    @Override // i40.f0
    public void fail() {
        boolean z16 = this.f192026b;
        nx4.c cVar = this.f192029e;
        if (z16) {
            h2.e0(this.f192027c, this.f192028d, cVar, this.f192030f, new ss(this.f192031g));
        } else {
            tw4.u7.makeText(cVar.g(), R.string.ggb, 0).show();
        }
        this.f192025a.cancel();
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 32L, 1L);
        this.f192025a.cancel();
    }
}
