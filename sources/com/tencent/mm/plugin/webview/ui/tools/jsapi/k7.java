package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class k7 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175113d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175114e;

    public k7(y0 y0Var, gj4.y2 y2Var) {
        this.f175114e = y0Var;
        this.f175113d = y2Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f175114e.j5(this.f175113d, "makePhoneCall:dialog dismiss", null);
    }
}
