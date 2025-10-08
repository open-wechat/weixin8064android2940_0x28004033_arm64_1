package com.tencent.mm.plugin.brandservice.ui.timeline;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final g f88713d = new g();

    public g() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4VarM = r4.M("brandService");
        boolean z16 = !r4VarM.i("ProfileAllaysShowLive", false);
        r4VarM.C("ProfileAllaysShowLive", z16);
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "Success! AllaysShowProfileLive=" + z16, 1).show();
        return oh5.f0.f319900a;
    }
}
