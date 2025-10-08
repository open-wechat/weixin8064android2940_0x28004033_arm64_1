package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class o2 {

    /* renamed from: a */
    public final String[] f72127a;

    public o2() {
        String[] strArr = new String[9];
        this.f72127a = strArr;
        Arrays.fill(strArr, "0");
        strArr[0] = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_MSG_ID_STRING, "");
        strArr[1] = String.valueOf(rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_APP_BRAND_ENTRANCE_RED_DOT_NEW_XML_PUSH_TIME_LONG, 0L));
        strArr[2] = String.valueOf(x8.i1());
    }
}
