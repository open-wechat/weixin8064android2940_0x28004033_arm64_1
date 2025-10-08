package com.tencent.wechat.mm.brand_service;

/* loaded from: classes10.dex */
public enum t implements com.tencent.mm.protobuf.h {
    BizShowReddotType_ShowUnReadNum(1),
    BizShowReddotType_ShowUnReadAsRedDot(2),
    BizShowReddotType_NotShowRedDot(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f204024d;

    t(int i16) {
        this.f204024d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f204024d;
    }
}
