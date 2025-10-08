package com.tencent.mm.ui.chatting.adapter;

import android.content.Context;
import com.tencent.mm.ui.ad;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f186753d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar) {
        super(0);
        this.f186753d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        Object value = ((oh5.n) this.f186753d.L).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return ad.b((Context) value);
    }
}
