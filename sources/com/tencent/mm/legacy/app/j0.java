package com.tencent.mm.legacy.app;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class j0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeChatSplashStartup f64502a;

    public j0(WeChatSplashStartup weChatSplashStartup) {
        this.f64502a = weChatSplashStartup;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ArrayList arrayList = com.tencent.mm.splash.j.f183175s.f183202a;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            long[] jArr = (long[]) it.next();
            m2.j("MicroMsg.WeChatSplashStartup", "splash %s, %s, %s", Long.valueOf(jArr[0]), Long.valueOf(jArr[1]), Long.valueOf(jArr[2]));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(jArr[0], jArr[1], jArr[2], false);
        }
        ArrayList arrayList2 = com.tencent.mm.splash.j.f183175s.f183203b;
        HashMap map = new HashMap();
        map.put("processName", this.f64502a.f64488b);
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            String str = (String) it5.next();
            m2.j("MicroMsg.WeChatSplashStartup", "splash message %s", str);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.i("NewSplash", str, map);
        }
        m2.j("MicroMsg.WeChatSplashStartup", "report splash info %s %s", Integer.valueOf(arrayList.size()), Integer.valueOf(arrayList2.size()));
        return null;
    }
}
