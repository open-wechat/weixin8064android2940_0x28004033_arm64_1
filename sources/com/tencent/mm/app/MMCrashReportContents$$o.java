package com.tencent.mm.app;

/* loaded from: classes11.dex */
public final /* synthetic */ class MMCrashReportContents$$o implements c {
    @Override // com.tencent.mm.app.a
    public final void a(Object obj, Object obj2, String str) {
        String str2;
        StringBuilder sb6 = (StringBuilder) obj2;
        String str3 = MMCrashReportContents.f50586a;
        sb6.append(str);
        c4 c4Var = MMCrashReportContents.D;
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) c4Var.d(false, bool)).booleanValue();
        long jLongValue = ((Long) MMCrashReportContents.E.d(false, 0L)).longValue();
        boolean zBooleanValue2 = ((Boolean) MMCrashReportContents.F.d(false, bool)).booleanValue();
        boolean zBooleanValue3 = ((Boolean) MMCrashReportContents.G.d(false, bool)).booleanValue();
        boolean zBooleanValue4 = ((Boolean) MMCrashReportContents.H.d(false, bool)).booleanValue();
        boolean z16 = zBooleanValue && jLongValue != 0 && !zBooleanValue2 && zBooleanValue3;
        boolean z17 = (!zBooleanValue || jLongValue == 0 || zBooleanValue2 || zBooleanValue3) ? false : true;
        boolean z18 = z16 || z17 || zBooleanValue4;
        if (!zBooleanValue) {
            str2 = "";
        } else if (jLongValue == 0) {
            str2 = "0";
        } else if (jLongValue > 0) {
            str2 = Long.toString(jLongValue, 10);
        } else {
            char[] cArr = new char[64];
            long j16 = (jLongValue >>> 1) / 5;
            long j17 = 10;
            int i16 = 63;
            cArr[63] = Character.forDigit((int) (jLongValue - (j16 * j17)), 10);
            for (long j18 = 0; j16 > j18; j18 = 0) {
                i16--;
                cArr[i16] = Character.forDigit((int) (j16 % j17), 10);
                j16 /= j17;
            }
            str2 = new String(cArr, i16, 64 - i16);
        }
        sb6.append(z18);
        sb6.append(':');
        sb6.append(str2);
        sb6.append(':');
        sb6.append(z16);
        sb6.append(':');
        sb6.append(z17);
        sb6.append(':');
        sb6.append(zBooleanValue4);
    }
}
