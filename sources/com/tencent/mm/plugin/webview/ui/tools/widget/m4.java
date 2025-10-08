package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.view.View;

/* loaded from: classes6.dex */
public final class m4 implements com.tencent.xweb.g1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n4 f177247a;

    public m4(n4 n4Var) {
        this.f177247a = n4Var;
    }

    @Override // com.tencent.xweb.g1
    public void d(int i16, int i17, int i18, int i19, View view) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // com.tencent.xweb.g1
    public void e(int i16, int i17, boolean z16, boolean z17, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f177247a.D = z17;
    }

    @Override // com.tencent.xweb.g1
    public boolean f(int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29, boolean z16, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        boolean z17 = i17 > 0;
        n4 n4Var = this.f177247a;
        n4Var.C = z17;
        n4Var.B = !z17;
        return true;
    }

    @Override // com.tencent.xweb.g1
    public void g(int i16) {
        this.f177247a.s(i16);
    }
}
