package com.tencent.mm.voipmp.support.history;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements a {

    /* renamed from: d, reason: collision with root package name */
    public final String f200411d;

    /* renamed from: e, reason: collision with root package name */
    public final String f200412e;

    public b(String talker, String str) {
        o.g(talker, "talker");
        this.f200411d = talker;
        this.f200412e = str;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
