package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e f83372d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar) {
        super(0);
        this.f83372d = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(e.a(this.f83372d), "<init>", null);
        r11.b bVar = r11.b.FOREGROUND;
        r11.h hVar = this.f83372d.f83378a.M;
        if (bVar == (hVar != null ? hVar.b() : null)) {
            m2.j(e.a(this.f83372d), "<init>, isForegroundNow, startWatching", null);
            x0 x0Var = this.f83372d.f83381d;
            w0 w0Var = x0Var.f83439a;
            if (w0Var != null) {
                w0Var.startWatching();
            }
            w0 w0Var2 = x0Var.f83440b;
            if (w0Var2 != null) {
                w0Var2.startWatching();
            }
        }
        com.tencent.mm.plugin.appbrand.x0.a(this.f83372d.f83378a.f70470m, new a(this.f83372d));
        return oh5.f0.f319900a;
    }
}
