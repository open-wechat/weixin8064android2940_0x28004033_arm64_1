package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.vfs.w6;

/* loaded from: classes10.dex */
public abstract class d {

    /* renamed from: a */
    public static String f135017a;

    /* renamed from: b */
    public static String f135018b;

    public static void a(String str, String str2, b bVar) {
        String strE = com.tencent.mm.plugin.lite.logic.p2.e(str, "bundle", null);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strE);
        sb6.append("MMVideo_");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b(str2.getBytes()));
        sb6.append(".mp4");
        f135018b = sb6.toString();
        f135017a = "MMVideo_" + com.tencent.mm.sdk.platformtools.z2.b(str2.getBytes());
        long jCurrentTimeMillis = System.currentTimeMillis();
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_GameVideoDownloadUI";
        nVar.field_mediaId = f135017a;
        nVar.D1 = str2;
        nVar.f214980y1 = 0;
        nVar.W = 3;
        nVar.Z = 4;
        w6.v(w6.s(f135018b));
        nVar.field_fullpath = f135018b;
        nVar.T1 = new a(jCurrentTimeMillis, str2, bVar);
        com.tencent.mm.sdk.platformtools.x3.i(new c(nVar), 0L);
    }
}
