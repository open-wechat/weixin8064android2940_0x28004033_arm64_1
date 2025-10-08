package com.tencent.mm.plugin.finder.ui;

import android.content.Context;

/* loaded from: classes9.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderBaseConversationFragment f122231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(FinderBaseConversationFragment finderBaseConversationFragment) {
        super(0);
        this.f122231d = finderBaseConversationFragment;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f122231d.getContext();
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context);
        return np2.c.e(context);
    }
}
