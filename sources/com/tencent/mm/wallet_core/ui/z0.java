package com.tencent.mm.wallet_core.ui;

import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;

/* loaded from: classes10.dex */
public class z0 implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o3 f200917a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.wallet_core.model.q f200918b;

    public z0(o3 o3Var, com.tencent.mm.wallet_core.model.q qVar) {
        this.f200917a = o3Var;
        this.f200918b = qVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f200917a.z();
        this.f200918b.onCancel();
    }
}
