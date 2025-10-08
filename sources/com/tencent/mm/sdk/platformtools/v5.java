package com.tencent.mm.sdk.platformtools;

/* loaded from: classes10.dex */
public class v5 implements a6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x5 f182555a;

    public v5(x5 x5Var) {
        this.f182555a = x5Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.a6
    public void onCompletion() {
        x5 x5Var = this.f182555a;
        if (x5Var != null) {
            x5Var.onCompletion();
        }
    }
}
