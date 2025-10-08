package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.DialogInterface;
import nt0.w6;
import nt0.x7;

/* loaded from: classes.dex */
public class f3 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172275d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q5 f172276e;

    public f3(i3 i3Var, String str, q5 q5Var) {
        this.f172275d = str;
        this.f172276e = q5Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        ((w6) x7.a()).e(this.f172275d);
        this.f172276e.a("cancel", null);
    }
}
