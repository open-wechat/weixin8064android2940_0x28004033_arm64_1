package com.tencent.mm.plugin.appbrand.complaint;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.page.h7;
import oh5.f0;
import rd5.t0;

/* loaded from: classes8.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h7 f72756d;

    /* renamed from: e */
    public final /* synthetic */ String f72757e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(h7 h7Var, String str) {
        super(0);
        this.f72756d = h7Var;
        this.f72757e = str;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmapZ0 = this.f72756d.Z0();
        ((t0) t0.f344539d).g(new a(bitmapZ0, this.f72757e));
        return f0.f319900a;
    }
}
