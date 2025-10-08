package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class d6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174947d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174948e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f174949f;

    public d6(y0 y0Var, gj4.y2 y2Var, String str) {
        this.f174949f = y0Var;
        this.f174947d = y2Var;
        this.f174948e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f174949f.j5(this.f174947d, this.f174948e + ":cancel", null);
    }
}
