package com.tencent.mm.plugin.finder.service;

/* loaded from: classes9.dex */
public final class a implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ b f118554d;

    public a(b bVar) {
        this.f118554d = bVar;
    }

    @Override // ru0.c
    public final boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        b bVar = this.f118554d;
        bVar.f118561a = f16;
        bVar.f118562b = f17;
        return false;
    }
}
