package com.tencent.mm.plugin.finder.view;

/* loaded from: classes.dex */
public final class wk implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f125274d;

    /* renamed from: e, reason: collision with root package name */
    public final int f125275e;

    /* renamed from: f, reason: collision with root package name */
    public final String f125276f;

    public wk(String nickname, int i16, String avatar) {
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(avatar, "avatar");
        this.f125274d = nickname;
        this.f125275e = i16;
        this.f125276f = avatar;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
