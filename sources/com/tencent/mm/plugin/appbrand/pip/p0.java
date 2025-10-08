package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.autogen.mmdata.rpt.WeAppFloatingVideoStruct;

/* loaded from: classes8.dex */
public enum p0 implements k {
    INSTANCE;

    public final WeAppFloatingVideoStruct a(j jVar) {
        WeAppFloatingVideoStruct weAppFloatingVideoStruct = new WeAppFloatingVideoStruct();
        weAppFloatingVideoStruct.f59367d = weAppFloatingVideoStruct.b("AppId", jVar.f82402a, true);
        weAppFloatingVideoStruct.f59368e = weAppFloatingVideoStruct.b("PagePath", jVar.f82403b, true);
        weAppFloatingVideoStruct.f59369f = weAppFloatingVideoStruct.b("VideoUrl", jVar.f82404c, true);
        return weAppFloatingVideoStruct;
    }

    public void b(j jVar, n nVar) {
        WeAppFloatingVideoStruct weAppFloatingVideoStructA = a(jVar);
        int iOrdinal = nVar.ordinal();
        int i16 = 1;
        int i17 = iOrdinal != 0 ? iOrdinal != 1 ? 6 : 5 : 4;
        weAppFloatingVideoStructA.f59370g = i17;
        if (6 == i17) {
            int iOrdinal2 = nVar.ordinal();
            if (iOrdinal2 != 2) {
                i16 = 3;
                if (iOrdinal2 == 3) {
                    i16 = 2;
                } else if (iOrdinal2 != 4) {
                    i16 = iOrdinal2 != 5 ? 0 : 4;
                }
            }
            weAppFloatingVideoStructA.f59371h = i16;
        }
        weAppFloatingVideoStructA.k();
    }
}
