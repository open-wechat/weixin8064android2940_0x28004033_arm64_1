package com.tencent.mm.pluginsdk.ui.chat;

/* loaded from: classes7.dex */
public class y7 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a8 f180348d;

    public y7(a8 a8Var) {
        this.f180348d = a8Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        tw4.d5 d5Var = this.f180348d.f179878h;
        if (d5Var == null) {
            return false;
        }
        d5Var.dismiss();
        return false;
    }
}
