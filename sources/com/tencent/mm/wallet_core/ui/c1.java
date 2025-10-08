package com.tencent.mm.wallet_core.ui;

import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes10.dex */
public class c1 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f200762a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f200763b;

    public c1(o1 o1Var, o3 o3Var) {
        this.f200762a = o1Var;
        this.f200763b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        o1 o1Var = this.f200762a;
        if (o1Var != null) {
            o1Var.a();
        }
        this.f200763b.z();
    }
}
