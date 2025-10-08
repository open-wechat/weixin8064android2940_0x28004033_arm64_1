package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class d4 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f194737d;

    public d4(h4 h4Var) {
        this.f194737d = h4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        h4 h4Var = this.f194737d;
        if (!h4Var.B) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new e4(h4Var));
        return false;
    }
}
