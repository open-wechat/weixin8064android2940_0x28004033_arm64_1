package com.google.protobuf;

/* loaded from: classes14.dex */
public final class k9 implements l8 {

    /* renamed from: a, reason: collision with root package name */
    public final o8 f26884a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26885b;

    /* renamed from: c, reason: collision with root package name */
    public final Object[] f26886c;

    /* renamed from: d, reason: collision with root package name */
    public final int f26887d;

    public k9(o8 o8Var, String str, Object[] objArr) {
        this.f26884a = o8Var;
        this.f26885b = str;
        this.f26886c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < '\ud800') {
            this.f26887d = cCharAt;
            return;
        }
        int i16 = cCharAt & '\u1fff';
        int i17 = 13;
        int i18 = 1;
        while (true) {
            int i19 = i18 + 1;
            char cCharAt2 = str.charAt(i18);
            if (cCharAt2 < '\ud800') {
                this.f26887d = i16 | (cCharAt2 << i17);
                return;
            } else {
                i16 |= (cCharAt2 & '\u1fff') << i17;
                i17 += 13;
                i18 = i19;
            }
        }
    }

    @Override // com.google.protobuf.l8
    public boolean a() {
        return (this.f26887d & 2) == 2;
    }

    @Override // com.google.protobuf.l8
    public o8 b() {
        return this.f26884a;
    }

    @Override // com.google.protobuf.l8
    public g9 c() {
        return (this.f26887d & 1) == 1 ? g9.PROTO2 : g9.PROTO3;
    }
}
