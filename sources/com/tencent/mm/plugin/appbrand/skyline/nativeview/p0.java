package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;

/* loaded from: classes8.dex */
public final class p0 implements com.tencent.mm.plugin.appbrand.jsapi.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f83736d;

    public p0(int i16) {
        this.f83736d = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.x
    public final void b() {
        StringBuilder sb6 = new StringBuilder("id:");
        int i16 = this.f83736d;
        sb6.append(i16);
        sb6.append(" onForeground");
        m2.j("SkylineNativeViewPluginHandler", sb6.toString(), null);
        ga1.g gVarB = k0.f83707a.b(i16);
        if (gVarB != null) {
            gVarB.resume();
            return;
        }
        String str = z9.f182649a;
        Bundle bundle = new Bundle();
        bundle.putInt(d4.COL_ID, i16);
        com.tencent.mm.ipcinvoker.d0.d(str, bundle, d0.f83696d.getClass(), e0.f83699d);
    }
}
