package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class fs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ks f106664d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fs(ks ksVar) {
        super(0);
        this.f106664d = ksVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f106664d.f107218d.f3734d.getContext().getResources().getDimensionPixelOffset(R.dimen.db));
    }
}
