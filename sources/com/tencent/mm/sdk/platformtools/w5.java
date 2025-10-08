package com.tencent.mm.sdk.platformtools;

/* loaded from: classes10.dex */
public class w5 implements a6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x5 f182563a;

    public w5(x5 x5Var) {
        this.f182563a = x5Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.a6
    public void onCompletion() {
        x5 x5Var = this.f182563a;
        if (x5Var != null) {
            x5Var.onCompletion();
        }
    }
}
