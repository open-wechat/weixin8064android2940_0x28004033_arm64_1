package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import wq4.ts0;

/* loaded from: classes2.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderProfileAllLayoutUIC f117457d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts0 f117458e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(FinderProfileAllLayoutUIC finderProfileAllLayoutUIC, ts0 ts0Var) {
        super(0);
        this.f117457d = finderProfileAllLayoutUIC;
        this.f117458e = ts0Var;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.protobuf.g byteString;
        Intent intent = new Intent();
        FinderProfileAllLayoutUIC finderProfileAllLayoutUIC = this.f117457d;
        intent.putExtra("finder_username", finderProfileAllLayoutUIC.getUsername());
        ts0 ts0Var = this.f117458e;
        intent.putExtra("KEY_LAST_BUFFER", (ts0Var == null || (byteString = ts0Var.getByteString(2)) == null) ? null : byteString.g());
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Xd(finderProfileAllLayoutUIC.getContext(), intent);
        return oh5.f0.f319900a;
    }
}
