package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.app.Activity;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;

/* loaded from: classes6.dex */
public final class l4 implements wj4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n4 f177220a;

    public l4(n4 n4Var) {
        this.f177220a = n4Var;
    }

    @Override // wj4.f
    public int a() {
        com.tencent.mm.plugin.webview.permission.d dVarP;
        com.tencent.mm.plugin.webview.core.q0 q0Var = this.f177220a.G;
        if (q0Var == null || (dVarP = q0Var.P()) == null) {
            return 0;
        }
        return dVarP.f173336j;
    }

    @Override // wj4.f
    public int b() {
        return this.f177220a.f177294u;
    }

    @Override // wj4.f
    public int c() {
        return this.f177220a.f177293t;
    }

    @Override // wj4.f
    public MultiCodeMaskView d() {
        n4 n4Var = this.f177220a;
        MultiCodeMaskView multiCodeMaskView = n4Var.f177290q;
        if (multiCodeMaskView == null) {
            return null;
        }
        multiCodeMaskView.setTopOffset(n4Var.c());
        return multiCodeMaskView;
    }

    @Override // wj4.f
    public Activity getContext() {
        return this.f177220a.f177280d;
    }

    @Override // wj4.f
    public com.tencent.mm.plugin.webview.core.q0 getController() {
        com.tencent.mm.plugin.webview.core.q0 q0Var = this.f177220a.G;
        kotlin.jvm.internal.o.d(q0Var);
        return q0Var;
    }

    @Override // wj4.f
    public int getWVTopOffset() {
        return this.f177220a.c();
    }
}
