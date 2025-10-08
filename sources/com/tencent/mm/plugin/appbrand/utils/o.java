package com.tencent.mm.plugin.appbrand.utils;

import android.content.Context;

/* loaded from: classes8.dex */
public final class o implements p2 {

    /* renamed from: b */
    public static final n f85270b = new n(null);

    /* renamed from: a */
    public final Context f85271a;

    public o(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f85271a = context;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.p2
    public d4 a() {
        int i16 = this.f85271a.getResources().getConfiguration().orientation;
        return i16 != 1 ? i16 != 2 ? d4.f85170d : d4.f85172f : d4.f85171e;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.p2
    public String getName() {
        return "AndroidOrientationGetter";
    }
}
