package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class s6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175284d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175285e;

    public s6(y0 y0Var, gj4.y2 y2Var) {
        this.f175285e = y0Var;
        this.f175284d = y2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f175285e.j5(this.f175284d, "makePhoneCall:cancel", null);
    }
}
