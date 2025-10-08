package cb1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandSingleCloseCapsuleBar;
import com.tencent.mm.plugin.appbrand.page.capsulebar.AppBrandeEmbedSingleCloseCapsuleBar;
import com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar;

/* loaded from: classes8.dex */
public final class c0 {

    /* renamed from: a */
    public static final c0 f21508a = new c0();

    public final BaseAppBrandSingleCloseCapsuleBar a(k6 runtime, Context context, boolean z16) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        kotlin.jvm.internal.o.g(context, "context");
        HalfScreenConfig halfScreenConfig = runtime.a0().D1;
        kotlin.jvm.internal.o.f(halfScreenConfig, "halfScreenConfig");
        h21.r rVarP = runtime.P();
        boolean z17 = false;
        boolean zF = rVarP != null ? rVarP.f() : false;
        boolean z18 = halfScreenConfig.f72940h;
        if (!z16 ? z18 || !zF : z18 || halfScreenConfig.b() == h21.q0.f258334e) {
            z17 = true;
        }
        int iOrdinal = halfScreenConfig.D.ordinal();
        if (iOrdinal == 0) {
            return new AppBrandSingleCloseCapsuleBar(context, z17);
        }
        if (iOrdinal == 1) {
            return new AppBrandeEmbedSingleCloseCapsuleBar(context, z17);
        }
        throw new oh5.j();
    }
}
