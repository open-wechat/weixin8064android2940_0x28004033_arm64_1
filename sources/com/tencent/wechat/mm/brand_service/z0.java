package com.tencent.wechat.mm.brand_service;

/* loaded from: classes4.dex */
public enum z0 implements com.tencent.mm.protobuf.h {
    FinderShowType_DEFAULT(0),
    FinderShowType_FINDER_NORMAL(1),
    FinderShowType_FINDER_RECOMMEND_HORIZON(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f204087d;

    z0(int i16) {
        this.f204087d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f204087d;
    }
}
