package com.tencent.wechat.aff.data_report;

import com.tencent.mm.protobuf.h;

/* loaded from: classes9.dex */
public enum a implements h {
    DEFAULT(0),
    PAGE_OUT(1),
    SESSION_OUT(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f202679d;

    a(int i16) {
        this.f202679d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f202679d;
    }
}
