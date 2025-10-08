package com.tencent.mm.plugin.appbrand.luggage.customize;

import android.app.Activity;
import com.tencent.mm.app.i6;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public final class p extends i6 implements x61.n {

    /* renamed from: d */
    public static final p f80638d = new p();

    /* renamed from: e */
    public static float f80639e;

    @Override // x61.n
    public float H5() {
        float fQ;
        if (f80639e <= 0.0f) {
            try {
                fQ = is4.a.q(a3.f181960a);
            } catch (Throwable unused) {
                fQ = 1.0f;
            }
            f80639e = fQ;
        }
        return f80639e;
    }

    @Override // com.tencent.mm.app.i6, com.tencent.mm.app.h6
    public void onActivityResumed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (activity instanceof AppBrandUI) {
            ah0.v.J(null, o.f80637d);
        }
    }
}
