package com.tencent.mm.ui.chatting;

import android.view.View;

/* loaded from: classes7.dex */
public class e5 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f5 f188498d;

    public e5(f5 f5Var) {
        this.f188498d = f5Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        tw4.d5 d5Var;
        f5 f5Var = this.f188498d;
        View view = f5Var.f188534r;
        if (view != null && (d5Var = f5Var.f188523d) != null) {
            f5Var.getClass();
            d5Var.showAsDropDown(view, 0, f5Var.f188529m);
        }
        return false;
    }
}
