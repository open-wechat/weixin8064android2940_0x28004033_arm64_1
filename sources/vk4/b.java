package vk4;

import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.ba;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;

/* loaded from: classes6.dex */
public enum b {
    INSTANCE;


    /* renamed from: d */
    public int f383982d = 0;

    /* renamed from: e */
    public int f383983e = 0;

    /* renamed from: f */
    public String f383984f = "";

    b() {
    }

    public void a(String str, long j16, int i16, int i17, int i18, int i19, int i26) {
        if (j16 <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 3600000) {
            return;
        }
        m2.j("MicroMsg.AuthReport", str + "," + i17 + "," + i16 + "," + i18 + "," + jCurrentTimeMillis + "," + i19 + "," + i26, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(16488, str, Integer.valueOf(i17), Integer.valueOf(i16), Integer.valueOf(i18), Long.valueOf(jCurrentTimeMillis), Integer.valueOf(i19), 0, Integer.valueOf(i26), Integer.valueOf(this.f383982d), this.f383984f);
    }

    public void b(int i16, int i17, int i18) {
        int iH = rn0.f0.h();
        if (iH == 100) {
            iH = 0;
        }
        if (i17 < 0 || i17 > 3600000) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17614, Integer.valueOf(this.f383982d), Integer.valueOf(this.f383983e), Integer.valueOf(i16), Integer.valueOf(iH), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    public void c(int i16, String str) {
        this.f383982d = (int) (System.currentTimeMillis() / 1000);
        this.f383983e = i16;
        m6 m6Var = z8.f181549a;
        this.f383984f = ba.a(str);
    }
}
