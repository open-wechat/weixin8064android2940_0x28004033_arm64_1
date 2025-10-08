package com.tencent.mm.plugin.finder.storage;

/* loaded from: classes8.dex */
public final class yc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final yc f120704d = new yc();

    public yc() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("wifi");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        return oh5.f0.f319900a;
    }
}
