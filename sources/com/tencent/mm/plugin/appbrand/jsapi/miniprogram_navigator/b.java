package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public enum b {
    RELEASE(0),
    DEVELOP(1),
    TRIAL(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f77340d;

    b(int i16) {
        this.f77340d = i16;
    }

    public static b a(String str, b bVar) {
        if (x8.K0(str)) {
            return bVar;
        }
        for (b bVar2 : values()) {
            if (bVar2.name().toLowerCase().equals(str)) {
                return bVar2;
            }
        }
        return bVar;
    }

    public static b b(int i16) {
        for (b bVar : values()) {
            if (bVar.f77340d == i16) {
                return bVar;
            }
        }
        return RELEASE;
    }
}
