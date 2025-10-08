package com.tencent.wechat.mm.biz;

/* loaded from: classes4.dex */
public enum c3 implements com.tencent.mm.protobuf.h {
    FinderShowType_DEFAULT(0),
    FinderShowType_FINDER_NORMAL(1),
    FinderShowType_FINDER_RECOMMEND_HORIZON(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f203101d;

    c3(int i16) {
        this.f203101d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f203101d;
    }
}
