package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.ui.qc;

/* loaded from: classes.dex */
public final class u8 implements qc {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b9 f175338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175339e;

    public u8(b9 b9Var, gj4.y2 y2Var) {
        this.f175338d = b9Var;
        this.f175339e = y2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        gj4.y2 y2Var = this.f175339e;
        b9 b9Var = this.f175338d;
        if (i17 == -1) {
            b9Var.f174895a.j5(y2Var, "ok", ph5.b1.d(new oh5.l("err_msg", "ok")));
        } else {
            b9Var.f174895a.j5(y2Var, "cancel", ph5.b1.d(new oh5.l("err_msg", "cancel")));
        }
    }
}
