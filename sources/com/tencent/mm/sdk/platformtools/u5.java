package com.tencent.mm.sdk.platformtools;

/* loaded from: classes10.dex */
public class u5 implements a6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x5 f182539a;

    public u5(x5 x5Var) {
        this.f182539a = x5Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.a6
    public void onCompletion() {
        x5 x5Var = this.f182539a;
        if (x5Var != null) {
            x5Var.onCompletion();
        }
    }
}
