package com.tencent.mm.plugin.ipcall.ui;

import android.widget.ImageView;

/* loaded from: classes10.dex */
public class z implements com.tencent.mm.sdk.platformtools.k6 {

    /* renamed from: d */
    public final /* synthetic */ String f134613d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f134614e;

    /* renamed from: f */
    public final /* synthetic */ String f134615f;

    /* renamed from: g */
    public final /* synthetic */ c0 f134616g;

    public z(c0 c0Var, String str, ImageView imageView, String str2) {
        this.f134616g = c0Var;
        this.f134613d = str;
        this.f134614e = imageView;
        this.f134615f = str2;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean a() {
        c0 c0Var = this.f134616g;
        c0.a(c0Var, this.f134614e, this.f134615f, cz2.c.d(c0Var.f134294d, this.f134613d, false));
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.k6
    public boolean b() {
        return true;
    }
}
