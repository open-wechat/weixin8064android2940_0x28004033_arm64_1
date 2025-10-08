package com.tencent.mm.plugin.appbrand.extendplugin;

import ff.i0;
import m81.k;
import p81.q;
import t81.z;

/* loaded from: classes8.dex */
public class h implements lf.c {

    /* renamed from: d, reason: collision with root package name */
    public static h f73614d;

    @Override // lf.c
    public lf.b M5(String str) {
        str.getClass();
        switch (str) {
            case "camera":
                return new i81.a();
            case "map":
                return new r81.g();
            case "video":
                p003if.f fVar = new p003if.f(false, null);
                fVar.F(new z());
                return fVar;
            case "liveplayer":
                df.b bVar = new df.b();
                bVar.f210836o = new m81.e();
                bVar.f210835n = new k();
                bVar.f210834m = new l81.g();
                ((m81.e) bVar.f210836o).f303316a = bVar;
                return bVar;
            case "livepusher":
                i0 i0Var = new i0();
                i0Var.f228512o = new p81.h();
                i0Var.f228511n = new q();
                i0Var.f228510m = new l81.g();
                return i0Var;
            default:
                return null;
        }
    }
}
