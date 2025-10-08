package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class t80 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d */
    public final /* synthetic */ v80 f108391d;

    public t80(v80 v80Var) {
        this.f108391d = v80Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        v80 v80Var = this.f108391d;
        int i16 = v80Var.f108653r;
        v80Var.getClass();
        if (i16 <= 0) {
            v80Var.getClass();
            ah0.v.V(new s80(v80Var));
            return false;
        }
        v80Var.f108653r--;
        v80Var.getClass();
        ah0.v.V(new u80(v80Var));
        return true;
    }
}
