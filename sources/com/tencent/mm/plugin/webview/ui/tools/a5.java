package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public class a5 implements com.tencent.mm.pluginsdk.ui.tools.a9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bu0.h0 f173832a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f173833b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z4 f173834c;

    public a5(z4 z4Var, bu0.h0 h0Var, String str) {
        this.f173834c = z4Var;
        this.f173832a = h0Var;
        this.f173833b = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.a9
    public Bitmap a(Bitmap bitmap) {
        yt.w2 w2Var = (yt.w2) bv4.n0.c(yt.w2.class);
        return ((av.g) w2Var).fa((Context) this.f173834c.f177526n.get(), bitmap, this.f173832a, this.f173833b);
    }
}
