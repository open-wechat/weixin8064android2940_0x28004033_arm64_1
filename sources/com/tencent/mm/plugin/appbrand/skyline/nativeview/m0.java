package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.z9;
import gl.d4;

/* loaded from: classes8.dex */
public final class m0 implements re.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f83726a;

    public m0(int i16) {
        this.f83726a = i16;
    }

    public void a(int i16, int i17) {
        k0 k0Var = k0.f83707a;
        int i18 = this.f83726a;
        ga1.g gVarB = k0Var.b(i18);
        if (gVarB != null) {
            gVarB.a(i16, i17);
            return;
        }
        String str = z9.f182649a;
        Bundle bundle = new Bundle();
        bundle.putInt(d4.COL_ID, i18);
        bundle.putInt("width", i16);
        bundle.putInt("height", i17);
        com.tencent.mm.ipcinvoker.d0.d(str, bundle, i0.f83702d.getClass(), j0.f83704d);
    }
}
