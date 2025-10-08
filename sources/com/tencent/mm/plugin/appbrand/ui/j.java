package com.tencent.mm.plugin.appbrand.ui;

/* loaded from: classes10.dex */
public class j implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeDetailUI f84568d;

    public j(AppBrandAuthorizeDetailUI appBrandAuthorizeDetailUI) {
        this.f84568d = appBrandAuthorizeDetailUI;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandAuthorizeDetailUI", "initLocationForOverseaUser getLocation:%b", Boolean.valueOf(z16));
        ((ru0.p) this.f84568d.f84072p).k(this);
        if (!z16) {
            return false;
        }
        o20.h hVar = new o20.h(f17, f16);
        hVar.f316077c = 11;
        hVar.f316080f = Integer.valueOf(hashCode());
        hVar.f316081g = true;
        ((ru0.g) ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa()).b(hVar, new i(this));
        return false;
    }
}
