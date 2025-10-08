package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class h2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f194832d;

    public h2(o2 o2Var) {
        this.f194832d = o2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        o2 o2Var = this.f194832d;
        if (!o2Var.F) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new i2(o2Var));
        return false;
    }
}
