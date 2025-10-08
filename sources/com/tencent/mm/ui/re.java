package com.tencent.mm.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class re implements com.tencent.mm.plugin.newtips.model.n {

    /* renamed from: a, reason: collision with root package name */
    public WeakReference f196438a;

    public re(v1 v1Var) {
        this.f196438a = new WeakReference(v1Var);
    }

    @Override // com.tencent.mm.plugin.newtips.model.n
    public void a(com.tencent.mm.plugin.newtips.model.d dVar) {
        v1 v1Var;
        if (dVar == null || dVar.field_tipId != 1 || !jc3.i.da().e(1) || (v1Var = (v1) this.f196438a.get()) == null) {
            return;
        }
        v1Var.b(true);
    }
}
