package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Context;
import android.graphics.Bitmap;

/* loaded from: classes6.dex */
public class e5 implements com.tencent.mm.pluginsdk.ui.tools.a9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ bu0.h0 f174052a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f174053b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z4 f174054c;

    public e5(z4 z4Var, bu0.h0 h0Var, String str) {
        this.f174054c = z4Var;
        this.f174052a = h0Var;
        this.f174053b = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.a9
    public Bitmap a(Bitmap bitmap) {
        yt.w2 w2Var = (yt.w2) bv4.n0.c(yt.w2.class);
        return ((av.g) w2Var).fa((Context) this.f174054c.f177526n.get(), bitmap, this.f174052a, this.f174053b);
    }
}
