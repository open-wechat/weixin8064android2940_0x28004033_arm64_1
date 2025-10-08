package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class v0 implements com.tencent.mm.ui.widget.snackbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n1 f128737a;

    public v0(n1 n1Var) {
        this.f128737a = n1Var;
    }

    @Override // com.tencent.mm.ui.widget.snackbar.g
    public void a() {
        try {
            this.f128737a.f().getInvoke().favEditTag();
        } catch (Exception e16) {
            m2.e("MicroMsg.WebViewLongClickHelper", "favorite edittag fail, ex = " + e16.getMessage(), null);
        }
    }
}
