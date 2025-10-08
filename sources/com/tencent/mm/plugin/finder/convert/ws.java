package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.R;

/* loaded from: classes.dex */
public abstract class ws extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f99201e = oh5.h.a(vs.f99116d);

    public final String n(int i16) {
        if (((Boolean) ((oh5.n) this.f99201e).getValue()).booleanValue()) {
            String string = i16 < 10000 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lge, Integer.valueOf(i16)) : i16 < 100000 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lga, Double.valueOf(((i16 * 1.0f) / 10000) - 0.05d)) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lgc, 10);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (i16 < 10000) {
            return String.valueOf(i16);
        }
        if (i16 < 100000) {
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lgb, Double.valueOf(((i16 * 1.0f) / 1000) - 0.05d));
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.lgd, 100);
        kotlin.jvm.internal.o.d(string3);
        return string3;
    }
}
