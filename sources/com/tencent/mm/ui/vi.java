package com.tencent.mm.ui;

/* loaded from: classes.dex */
public final class vi implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f197775d;

    /* renamed from: e, reason: collision with root package name */
    public final int f197776e;

    /* renamed from: f, reason: collision with root package name */
    public final int f197777f;

    public vi(String userName, int i16, int i17) {
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f197775d = userName;
        this.f197776e = i16;
        this.f197777f = i17;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f197775d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
