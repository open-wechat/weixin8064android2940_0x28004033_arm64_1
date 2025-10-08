package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class tv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ fw f113242d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tv(fw fwVar) {
        super(0);
        this.f113242d = fwVar;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f113242d.B3().getResources().getDimensionPixelOffset(R.dimen.by));
    }
}
