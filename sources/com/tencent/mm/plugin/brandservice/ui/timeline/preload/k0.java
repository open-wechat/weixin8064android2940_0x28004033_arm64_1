package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;

/* loaded from: classes.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k0 f88969d = new k0();

    public k0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4VarH = r4.H("PrefechLocalData");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return new y3(r4VarH, 2592000L);
    }
}
