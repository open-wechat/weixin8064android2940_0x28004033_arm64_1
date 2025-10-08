package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;

/* loaded from: classes8.dex */
public final class y implements com.tencent.mm.plugin.appbrand.widget.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HalfScreenConfig f86004a;

    public y(HalfScreenConfig halfScreenConfig) {
        this.f86004a = halfScreenConfig;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.o
    public final float[] a(Context context) {
        return this.f86004a.f72939g.a(context.getResources().getConfiguration().orientation);
    }
}
