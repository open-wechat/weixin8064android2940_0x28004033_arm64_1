package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.graphics.Point;

/* loaded from: classes.dex */
public final class yx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f113736d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx(Context context) {
        super(0);
        this.f113736d = context;
    }

    @Override // di5.a
    public Object invoke() {
        Point pointB = com.tencent.mm.ui.nk.b(this.f113736d);
        return Integer.valueOf(Math.min(pointB.x, pointB.y));
    }
}
