package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.io.IOException;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f177358d;

    public s2(t3 t3Var) {
        this.f177358d = t3Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException, IOException {
        t3 t3Var = this.f177358d;
        gj4.v2 v2Var = t3Var.f177373f;
        if (v2Var == null) {
            return;
        }
        v2Var.b();
        t3Var.f177373f.d();
    }
}
