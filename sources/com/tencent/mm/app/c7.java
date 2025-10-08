package com.tencent.mm.app;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.g9;

/* loaded from: classes8.dex */
public class c7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f50678d;

    /* renamed from: e */
    public final /* synthetic */ Context f50679e;

    /* renamed from: f */
    public final /* synthetic */ g9 f50680f;

    public c7(String str, Context context, g9 g9Var) {
        this.f50678d = str;
        this.f50679e = context;
        this.f50680f = g9Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f50678d);
        oq4.l.j(this.f50679e, "webview", ".ui.tools.WebViewUI", intent, null);
        f4.a aVar = this.f50680f.f182107h;
        if (aVar != null) {
            aVar.accept(0);
        }
    }
}
