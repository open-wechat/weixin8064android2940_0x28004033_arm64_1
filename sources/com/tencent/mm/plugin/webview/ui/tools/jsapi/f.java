package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f174978d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f174979e;

    public f(y0 y0Var, int i16) {
        this.f174978d = y0Var;
        this.f174979e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, NumberFormatException, UnsupportedEncodingException {
        this.f174978d.mmOnActivityResult(this.f174979e, 1, new Intent());
    }
}
