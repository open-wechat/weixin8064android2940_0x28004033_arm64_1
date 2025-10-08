package com.tencent.mm.plugin.appbrand.appcache.predownload;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Map;
import r53.a4;
import wq4.c17;

/* loaded from: classes4.dex */
public enum b1 implements a4 {
    INSTANCE;

    public static void b(b1 b1Var, String str) {
        b1Var.getClass();
        c17 c17Var = new c17();
        c17Var.parseFrom(Base64.decode(str, 0));
        LinkedList linkedList = c17Var.f396085d;
        if (linkedList == null || linkedList.size() == 0) {
            m2.e("MicroMsg.AppBrand.PredownloadXmlProcessor", "process, empty RespInfoList, time %d", Long.valueOf(zc1.f0.b(c17Var.f396086e)));
        } else {
            o11.f.INSTANCE.b(0, 3);
            z0.a(linkedList, null);
        }
    }

    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        String str2 = (String) map.get(".sysmsg.WeAppSyncCommand.Base64JsonContent");
        if (x8.K0(str2)) {
            return null;
        }
        ma5.h.c(str2).H(new a1(this));
        return null;
    }
}
