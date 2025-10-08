package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final n f72303d = new n();

    public n() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        m2.j("MicroMsg.AVDeviceUsageDatas", "observePhoneInUse, state: " + iIntValue, null);
        o.f72306b.postValue(Boolean.valueOf(2 == iIntValue));
        return oh5.f0.f319900a;
    }
}
