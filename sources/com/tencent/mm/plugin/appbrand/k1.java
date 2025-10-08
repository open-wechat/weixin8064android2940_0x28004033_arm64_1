package com.tencent.mm.plugin.appbrand;

import wq4.ez;
import wq4.fz;

/* loaded from: classes2.dex */
public final class k1 extends com.tencent.mm.ipcinvoker.wx_extension.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f79139d;

    /* renamed from: e, reason: collision with root package name */
    public final String f79140e;

    /* renamed from: f, reason: collision with root package name */
    public final int f79141f;

    public k1(int i16) {
        ez ezVar = new ez();
        ezVar.f398632d = i16;
        super(ezVar, new fz());
        this.f79139d = "MicroMsg.AppBrand.CheckPreHotCgi";
        this.f79140e = "/cgi-bin/mmbiz-bin/wxasync/wxaapp_checkprehot";
        this.f79141f = 10699;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return this.f79141f;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return this.f79139d;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return this.f79140e;
    }
}
