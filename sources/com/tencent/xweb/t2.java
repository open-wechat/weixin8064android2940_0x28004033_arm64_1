package com.tencent.xweb;

import java.lang.reflect.Array;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.support_lib_boundary.util.Features;

/* loaded from: classes6.dex */
public class t2 extends i0 {
    @Override // com.tencent.xweb.i0
    public void a(e0 e0Var, Executor executor, Runnable runnable) {
        List listUnmodifiableList = Collections.unmodifiableList(e0Var.f204244a);
        String[][] strArr = (String[][]) Array.newInstance((Class<?>) String.class, listUnmodifiableList.size(), 2);
        for (int i16 = 0; i16 < listUnmodifiableList.size(); i16++) {
            strArr[i16][0] = ((d0) listUnmodifiableList.get(i16)).f204226a;
            strArr[i16][1] = ((d0) listUnmodifiableList.get(i16)).f204227b;
        }
        String[] strArr2 = (String[]) Collections.unmodifiableList(e0Var.f204245b).toArray(new String[0]);
        boolean zA = k1.a("PROXY_OVERRIDE");
        f1 f1Var = f1.WV_KIND_PINUS;
        if (zA) {
            if (!WebView.f204181q) {
                gg5.t0.e(1749L, 84L, 1L);
                throw new IllegalStateException("WebViewFeature.PROXY_OVERRIDE Supported, ReverseBypass Disabled, XWebCore is not inited!");
            }
            zf5.h hVarB = zf5.j.b(f1Var);
            if (hVarB != null) {
                hVarB.invokeRuntimeChannel(80026, new Object[]{strArr, strArr2, runnable, executor});
                gg5.t0.e(1749L, 83L, 1L);
                return;
            }
            return;
        }
        if (!k1.a("PROXY_OVERRIDE") || !k1.a(Features.PROXY_OVERRIDE_REVERSE_BYPASS)) {
            gg5.t0.e(1749L, 84L, 1L);
            throw new IllegalStateException("WebViewFeature.PROXY_OVERRIDE Unsupported");
        }
        if (!WebView.f204181q) {
            gg5.t0.e(1749L, 87L, 1L);
            throw new IllegalStateException("WebViewFeature.PROXY_OVERRIDE Supported, ReverseBypass Enabled, WebViewFeature.PROXY_OVERRIDE_REVERSE_BYPASS Supported, XWebCore is not inited!");
        }
        zf5.h hVarB2 = zf5.j.b(f1Var);
        if (hVarB2 != null) {
            hVarB2.invokeRuntimeChannel(80028, new Object[]{strArr, strArr2, runnable, executor, Boolean.FALSE});
            gg5.t0.e(1749L, 86L, 1L);
        }
    }
}
