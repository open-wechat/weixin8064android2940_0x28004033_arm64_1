package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes6.dex */
public class r6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f176658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f176659e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f176660f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.permission.d f176661g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Intent f176662h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a6 f176663i;

    public r6(a6 a6Var, boolean z16, String str, String str2, com.tencent.mm.plugin.webview.permission.d dVar, Intent intent) {
        this.f176663i = a6Var;
        this.f176658d = z16;
        this.f176659e = str;
        this.f176660f = str2;
        this.f176661g = dVar;
        this.f176662h = intent;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f176663i.E(this.f176658d, this.f176659e, this.f176660f, this.f176661g, this.f176662h);
    }
}
