package xi1;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.l0;
import java.util.Map;
import wk5.n0;

/* loaded from: classes12.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f424010a = new o();

    public final l0 a(String str) {
        l0 l0Var = new l0();
        if (str == null || n0.K(str)) {
            return l0Var;
        }
        int I = n0.I(str, "<sysmsg", 0, false, 6, null);
        Map mapC = null;
        if (I != -1) {
            String strSubstring = str.substring(I);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            mapC = da.c(strSubstring, "sysmsg", null);
        }
        if (mapC == null) {
            m2.e("MicroMsg.BizPayAlbumLogic", "XmlParser values is null, msgContent %s", str);
            return l0Var;
        }
        String str2 = (String) mapC.get(".sysmsg.BizNotification.BizAccount.UserName");
        if (str2 == null) {
            str2 = "";
        }
        l0Var.f183588a = str2;
        String str3 = (String) mapC.get(".sysmsg.BizNotification.BizAccount.NickName");
        if (str3 == null) {
            str3 = "";
        }
        l0Var.f183589b = str3;
        String str4 = (String) mapC.get(".sysmsg.BizNotification.plain");
        if (str4 == null) {
            str4 = "";
        }
        l0Var.f183590c = str4;
        String str5 = (String) mapC.get(".sysmsg.BizNotification.BizAccount.HeadImgUrl");
        if (str5 == null) {
            str5 = "";
        }
        l0Var.f183591d = str5;
        String str6 = (String) mapC.get(".sysmsg.BizNotification.AppMsg.Title");
        if (str6 == null) {
            str6 = "";
        }
        l0Var.f183592e = str6;
        String str7 = (String) mapC.get(".sysmsg.BizNotification.AppMsg.WebUrl");
        l0Var.f183593f = str7 != null ? str7 : "";
        return l0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.util.Map r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xi1.o.b(java.util.Map, java.lang.String):void");
    }
}
