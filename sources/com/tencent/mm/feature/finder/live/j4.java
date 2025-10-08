package com.tencent.mm.feature.finder.live;

import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class j4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j4 f62929d = new j4();

    public j4() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        try {
            String str = rg0.j1.u().h() + "oly/";
            if (w6.k(str)) {
                w6.f(str);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.OlympicsLiveRoomUtil", "clearOlympicFiles succ", null);
            }
        } catch (Throwable unused) {
        }
        return oh5.f0.f319900a;
    }
}
