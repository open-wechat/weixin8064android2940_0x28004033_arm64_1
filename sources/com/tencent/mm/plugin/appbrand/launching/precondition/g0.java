package com.tencent.mm.plugin.appbrand.launching.precondition;

import com.tencent.mm.plugin.appbrand.launching.params.LaunchParcel;
import com.tencent.mm.sdk.platformtools.x8;
import h21.q3;

/* loaded from: classes8.dex */
public class g0 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LaunchParcel f80118d;

    public g0(LaunchParcel launchParcel) {
        this.f80118d = launchParcel;
    }

    @Override // di5.a
    public Object invoke() {
        LaunchParcel launchParcel = this.f80118d;
        String str = launchParcel.f80016e;
        return x8.K0(str) ? q3.d(launchParcel.f80015d) : str;
    }
}
