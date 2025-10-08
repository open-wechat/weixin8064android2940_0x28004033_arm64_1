package com.tencent.mm.plugin.appbrand.widget.input;

import com.tencent.mm.pointers.PBool;

/* loaded from: classes12.dex */
public class u implements q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PBool f86423a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f86424b;

    public u(p0 p0Var, PBool pBool, Runnable runnable) {
        this.f86423a = pBool;
        this.f86424b = runnable;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.q3
    public void a(int i16) {
        if (this.f86423a.value || i16 != 2) {
            return;
        }
        this.f86424b.run();
    }
}
