package com.tencent.mm.plugin.card.ui.v3;

import wq4.br;

/* loaded from: classes4.dex */
public final class t0 implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public br f89995d;

    public final br a() {
        br brVar = this.f89995d;
        if (brVar != null) {
            return brVar;
        }
        kotlin.jvm.internal.o.o("vipCardInfo");
        throw null;
    }

    @Override // c75.c
    public long getItemId() {
        return a().f395851d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}
