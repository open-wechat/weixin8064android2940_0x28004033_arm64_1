package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.ui.u7;

/* loaded from: classes6.dex */
public final class v5 implements u7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y5 f177411a;

    public v5(y5 y5Var) {
        this.f177411a = y5Var;
    }

    @Override // com.tencent.mm.ui.u7
    public final void a(int i16) {
        int i17 = y5.f177441p1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MPWriteCommentLayout", "onKeyBoardStateChange, state = " + i16, null);
        y5 y5Var = this.f177411a;
        if (i16 == -3) {
            int keyBoardHeight = y5Var.f177447w.getKeyBoardHeight();
            if (keyBoardHeight > 0) {
                y5.k(y5Var, keyBoardHeight);
                y5.k(y5Var, keyBoardHeight);
            }
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new t5(y5Var), 10L);
        } else {
            y5.k(y5Var, 0);
            y5.k(y5Var, 0);
            new com.tencent.mm.sdk.platformtools.q3().postDelayed(new u5(y5Var), 10L);
        }
        y5Var.I = i16;
    }
}
