package com.tencent.mm.plugin.appbrand.page;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.io.IOException;
import java.io.InputStream;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class m5 {

    /* renamed from: a */
    public static final wt0.v f81773a = new wt0.n();

    /* renamed from: b */
    public static final zc1.a0 f81774b = new zc1.a0();

    public static void a(AppBrandRuntime appBrandRuntime) {
        Set<String> setF;
        if (appBrandRuntime == null || (setF = f81774b.f(appBrandRuntime)) == null) {
            return;
        }
        for (String str : setF) {
            wt0.n nVar = (wt0.n) f81773a;
            synchronized (nVar.f417036a) {
                ((com.tencent.mm.sdk.platformtools.u2) nVar.f417036a).remove(str);
            }
        }
    }

    public static Bitmap b(AppBrandRuntime appBrandRuntime, String str) {
        if (appBrandRuntime == null) {
            return null;
        }
        String strH = com.tencent.mm.plugin.appbrand.appstorage.k1.h(str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strH)) {
            return null;
        }
        String str2 = (appBrandRuntime.hashCode() + 35) + strH;
        f81774b.d(appBrandRuntime, str2);
        wt0.v vVar = f81773a;
        Bitmap bitmapA = ((wt0.n) vVar).a(str2);
        if (bitmapA != null && !bitmapA.isRecycled()) {
            return bitmapA;
        }
        InputStream inputStreamQ = com.tencent.mm.plugin.appbrand.appcache.u9.q(appBrandRuntime, strH);
        try {
            if (inputStreamQ != null) {
                try {
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPageIconCache", "try decode icon e = %s", e16);
                    if (inputStreamQ != null) {
                    }
                }
                if (inputStreamQ.available() > 0) {
                    Bitmap bitmapK = com.tencent.mm.sdk.platformtools.x.K(inputStreamQ);
                    if (bitmapK != null && !bitmapK.isRecycled()) {
                        ((wt0.n) vVar).b(str2, bitmapK);
                        com.tencent.mm.sdk.platformtools.x8.v1(inputStreamQ);
                        return bitmapK;
                    }
                    com.tencent.mm.sdk.platformtools.x8.v1(inputStreamQ);
                    return null;
                }
            }
            return null;
        } finally {
            if (inputStreamQ != null) {
                com.tencent.mm.sdk.platformtools.x8.v1(inputStreamQ);
            }
        }
    }
}
