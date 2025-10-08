package com.tencent.wechat.mm.biz;

/* loaded from: classes9.dex */
public enum y2 implements com.tencent.mm.protobuf.h {
    IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_TIMELINE(1),
    IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_INTERACTION(2),
    IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_NOTIFY(3),
    IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_COMMENT(4),
    IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_LIKE(5),
    IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_FOLLOW(6),
    IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_FANS_MSG(99),
    IAM_BIZ_PERSONAL_CENTER_RED_DOT_SCENE_CREATOR(100);


    /* renamed from: d, reason: collision with root package name */
    public final int f203660d;

    y2(int i16) {
        this.f203660d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f203660d;
    }
}
