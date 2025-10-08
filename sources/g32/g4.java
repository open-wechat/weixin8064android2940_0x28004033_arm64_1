package g32;

import android.content.Context;
import java.util.LinkedList;
import wq4.dw1;
import wq4.zp0;

/* loaded from: classes2.dex */
public abstract class g4 {
    public static zp0 a(zp0 zp0Var, String str, String str2, int i16, long j16, dw1 dw1Var, String str3, int i17, int i18, String str4, String str5, int i19, String str6, LinkedList linkedList, String str7, int i26, Object obj) {
        String str8 = (i26 & 1) != 0 ? null : str;
        String str9 = (i26 & 2) != 0 ? null : str2;
        int i27 = (i26 & 4) != 0 ? 0 : i16;
        long j17 = (i26 & 8) != 0 ? 0L : j16;
        dw1 dw1Var2 = (i26 & 16) != 0 ? null : dw1Var;
        String str10 = (i26 & 32) != 0 ? null : str3;
        int i28 = (i26 & 64) != 0 ? 0 : i17;
        int i29 = (i26 & 128) != 0 ? 0 : i18;
        String str11 = (i26 & 256) != 0 ? null : str4;
        String str12 = (i26 & 512) == 0 ? str5 : null;
        int i36 = (i26 & 1024) == 0 ? i19 : 0;
        String qrcodeUrl = (i26 & 2048) != 0 ? "" : str6;
        LinkedList noticeTypeList = (i26 & 4096) != 0 ? new LinkedList() : linkedList;
        String gmsg_id = (i26 & 8192) != 0 ? "" : str7;
        kotlin.jvm.internal.o.g(zp0Var, "<this>");
        kotlin.jvm.internal.o.g(qrcodeUrl, "qrcodeUrl");
        kotlin.jvm.internal.o.g(noticeTypeList, "noticeTypeList");
        kotlin.jvm.internal.o.g(gmsg_id, "gmsg_id");
        zp0Var.set(1, str8);
        zp0Var.set(2, str9);
        zp0Var.set(3, Integer.valueOf(i27));
        zp0Var.set(4, Long.valueOf(j17));
        zp0Var.set(5, dw1Var2);
        zp0Var.set(6, str10);
        zp0Var.set(7, Integer.valueOf(i28));
        zp0Var.set(8, Integer.valueOf(i29));
        zp0Var.set(9, str11);
        zp0Var.set(10, str12);
        zp0Var.set(11, Integer.valueOf(i36));
        zp0Var.set(12, qrcodeUrl);
        zp0Var.set(13, noticeTypeList);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        zp0Var.set(15, np2.c.e(context));
        zp0Var.set(16, i4.f235504a.a(6276));
        zp0Var.set(17, gmsg_id);
        return zp0Var;
    }
}
