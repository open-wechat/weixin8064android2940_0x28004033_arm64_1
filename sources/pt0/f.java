package pt0;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.kc;

/* loaded from: classes4.dex */
public class f extends a {
    @Override // pt0.a
    public String[] d() {
        return new String[]{"wording", "linkname", "linksrc", "showtype", "expiretime"};
    }

    @Override // pt0.a
    public String e() {
        return "ChattingSecurityBannerStorage_user_status_";
    }

    @Override // pt0.a
    public boolean f(String str) {
        if (!super.f(str)) {
            return false;
        }
        if (c(str, "showtype").equals("3")) {
            long j16 = Long.parseLong(c(str, "expiretime")) * 1000;
            long jC = kc.c();
            m2.j("MicroMsg.ChattingSecurityBannerStorage", "isShowBanner now:" + jC + ", expireTime:" + j16, null);
            if (jC >= j16 && j16 != 0) {
                b(str);
                return false;
            }
        }
        return true;
    }
}
