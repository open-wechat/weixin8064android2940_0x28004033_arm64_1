package com.tencent.mm.pluginsdk.model.app;

/* loaded from: classes9.dex */
public enum y4 {
    OK(1),
    TOKEN_EMPTY(2),
    TOKEN_DATA_NOT_MATCH(3),
    PACKAGE_NAME_INVALID(4),
    GET_TOKEN(99);


    /* renamed from: d, reason: collision with root package name */
    public final int f178927d;

    y4(int i16) {
        this.f178927d = i16;
    }

    @Override // java.lang.Enum
    public String toString() {
        return String.format("%s(%s)", super.toString(), Integer.valueOf(this.f178927d));
    }
}
