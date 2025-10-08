package com.tencent.mm.feature.performance;

import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes11.dex */
public class j2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f63648d;

    public j2(c2 c2Var) {
        this.f63648d = c2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        if (com.tencent.mm.network.u2.c() != null && com.tencent.mm.network.u2.c().f67861n != null) {
            int i16 = com.tencent.mm.network.u2.c().f67861n.f67779n;
            com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
            String string = r4VarG.getString("MMKV_LOGIN_DATE", "");
            String string2 = r4VarG.getString("MMKV_LOGIN_CLIENT_VERSION_REV", "");
            int i17 = r4VarG.getInt("MMKV_LOGIN_UIN", 0);
            if (!str.equals(string) || !string2.equals(com.tencent.mm.sdk.platformtools.z.f182620e) || i17 != i16) {
                ql3.f fVar = ql3.f.INSTANCE;
                fVar.e(28611, fVar.r(com.tencent.mm.sdk.platformtools.z.f182620e), true, true);
                r4VarG.putString("MMKV_LOGIN_DATE", str);
                r4VarG.putString("MMKV_LOGIN_CLIENT_VERSION_REV", com.tencent.mm.sdk.platformtools.z.f182620e);
                r4VarG.putInt("MMKV_LOGIN_UIN", i16);
            }
        }
        ((rd5.t0) rd5.t0.f344539d).j(this.f63648d.f63590d, 300000L);
    }
}
