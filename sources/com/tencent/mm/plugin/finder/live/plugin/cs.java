package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Point;

/* loaded from: classes.dex */
public final class cs extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ks f106274d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cs(ks ksVar) {
        super(0);
        this.f106274d = ksVar;
    }

    @Override // di5.a
    public Object invoke() {
        Point pointB = com.tencent.mm.ui.nk.b(this.f106274d.f107218d.f3734d.getContext());
        int i16 = pointB.x;
        int i17 = pointB.y;
        if (i16 < i17) {
            i16 = i17;
        }
        return Integer.valueOf(i16);
    }
}
