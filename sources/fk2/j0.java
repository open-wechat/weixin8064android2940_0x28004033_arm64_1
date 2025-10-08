package fk2;

import java.util.HashMap;

/* loaded from: classes4.dex */
public final class j0 implements bv4.m {

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f230371d = new j0();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f230372e = new HashMap();

    public String b(int i16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('-');
        Object obj = f230372e.get(Integer.valueOf(i16));
        if (obj == null) {
            obj = 0L;
        }
        sb6.append(((Number) obj).longValue());
        return sb6.toString();
    }

    public void f(int i16, int i17, String sourceUsr, String str, String str2, int i18, String userName, String str3, long j16, String messageSvrId) {
        String str4 = str2;
        kotlin.jvm.internal.o.g(sourceUsr, "sourceUsr");
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(messageSvrId, "messageSvrId");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strB = b(i16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedCardReporter", "report22144 entersessionId=" + strB + ", entersession=" + i16 + ", eventTime=" + jCurrentTimeMillis + ", cardType=" + i17 + ", sourceUsr=" + sourceUsr + ", feedId=" + str4 + ", sourceCommentScene=" + i18, null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[12];
        objArr[0] = strB;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Long.valueOf(jCurrentTimeMillis);
        objArr[3] = Integer.valueOf(i17);
        objArr[4] = sourceUsr;
        if (str4 == null) {
            str4 = "";
        }
        objArr[5] = str4;
        objArr[6] = str == null ? "" : str;
        objArr[7] = Integer.valueOf(i18);
        objArr[8] = userName;
        objArr[9] = str3 != null ? str3 : "";
        objArr[10] = Long.valueOf(j16);
        objArr[11] = messageSvrId;
        g0Var.c(22144, objArr);
    }

    public void l(int i16) {
        f230372e.put(Integer.valueOf(i16), Long.valueOf(System.currentTimeMillis() / 1000));
    }
}
