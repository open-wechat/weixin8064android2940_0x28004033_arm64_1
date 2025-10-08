package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f171146d;

    public k0(l0 l0Var) {
        this.f171146d = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        l0 l0Var = this.f171146d;
        intent.putExtra("closeWebView", (String) ((HashMap) l0Var.f171151a.f171083g).get("closeWebView"));
        l0Var.f171151a.setResult(-1, intent);
        l0Var.f171151a.finish();
    }
}
