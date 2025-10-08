package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes.dex */
public class m2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175150d;

    public m2(y0 y0Var) {
        this.f175150d = y0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((com.tencent.mm.app.p7) wi4.a.f392260a).g(new Intent(), this.f175150d.f175432d);
    }
}
