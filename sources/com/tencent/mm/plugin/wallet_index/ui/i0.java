package com.tencent.mm.plugin.wallet_index.ui;

import android.content.Intent;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f171143d;

    public i0(j0 j0Var) {
        this.f171143d = j0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        Intent intent = new Intent();
        j0 j0Var = this.f171143d;
        intent.putExtra("closeWebView", (String) ((HashMap) j0Var.f171144a.f171083g).get("closeWebView"));
        j0Var.f171144a.setResult(-1, intent);
        j0Var.f171144a.finish();
    }
}
