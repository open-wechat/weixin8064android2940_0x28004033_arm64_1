package com.tencent.mm.plugin.appbrand.jsapi.auth;

import android.graphics.Bitmap;
import wq4.vi5;

/* loaded from: classes8.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f75316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ie.i f75318f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vi5 f75319g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kb1.z f75320h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(h4 h4Var, com.tencent.mm.plugin.appbrand.y yVar, ie.i iVar, vi5 vi5Var, kb1.z zVar) {
        super(1);
        this.f75316d = h4Var;
        this.f75317e = yVar;
        this.f75318f = iVar;
        this.f75319g = vi5Var;
        this.f75320h = zVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        com.tencent.mm.plugin.appbrand.y yVar = this.f75317e;
        h4 h4Var = this.f75316d;
        h4Var.e(h4Var.c(yVar), bitmap, this.f75318f.zg(), this.f75319g.f412557d, this.f75320h);
        return oh5.f0.f319900a;
    }
}
