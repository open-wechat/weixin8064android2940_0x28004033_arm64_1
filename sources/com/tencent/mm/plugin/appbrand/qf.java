package com.tencent.mm.plugin.appbrand;

import android.content.Context;
import com.tencent.mm.weapp_core.WeAppDownloader;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class qf {

    /* renamed from: b */
    public static final WeAppDownloader f82657b;

    /* renamed from: a */
    public static final qf f82656a = new qf();

    /* renamed from: c */
    public static final Object f82658c = new Object();

    /* renamed from: d */
    public static final HashMap f82659d = new HashMap();

    static {
        jd1.b.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        String strI = com.tencent.mm.vfs.w6.i("wcf://WxaChromiumCronetCache/", true);
        kotlin.jvm.internal.o.d(strI);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        of ofVar = new of();
        f82657b = ofVar;
        String property = System.getProperty("http.agent");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (property == null) {
            property = "";
        }
        String strA = zc1.o0.a(context, property, (zc1.n0) uc.f.a(zc1.n0.class));
        kotlin.jvm.internal.o.d(strA);
        ofVar.initialize(strA, strI, false);
    }
}
