package com.tencent.mapsdk.internal;

import com.tencent.mapsdk.internal.gl;
import java.util.Collection;

/* loaded from: classes11.dex */
public final class gm {

    /* renamed from: a, reason: collision with root package name */
    public final gl.b f31051a;

    /* renamed from: b, reason: collision with root package name */
    public final gl f31052b = new gl();

    public gm(gl.b bVar) {
        this.f31051a = bVar;
    }

    private void a(gl.a.EnumC0040a enumC0040a, int i16, String str) {
        gl.b bVar = new gl.b(this.f31051a);
        bVar.f31038a = new gl.a(enumC0040a, i16, str, 1);
        this.f31052b.a(bVar);
    }

    private Collection<? extends gl.b> a() {
        return this.f31052b.f31030a;
    }
}
