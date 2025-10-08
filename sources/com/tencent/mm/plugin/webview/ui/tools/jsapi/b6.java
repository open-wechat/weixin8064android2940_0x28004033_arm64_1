package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class b6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174884d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174885e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174886f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f174887g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f174888h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f174889i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f174890m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f174891n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ y0 f174892o;

    public b6(y0 y0Var, gj4.y2 y2Var, String str, String str2, int i16, int i17, int i18, String str3, boolean z16) {
        this.f174892o = y0Var;
        this.f174884d = y2Var;
        this.f174885e = str;
        this.f174886f = str2;
        this.f174887g = i16;
        this.f174888h = i17;
        this.f174889i = i18;
        this.f174890m = str3;
        this.f174891n = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f174892o.g7(this.f174884d, this.f174885e, this.f174886f, this.f174887g, this.f174888h, this.f174889i, this.f174890m, this.f174891n);
    }
}
