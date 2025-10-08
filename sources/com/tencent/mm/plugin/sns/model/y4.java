package com.tencent.mm.plugin.sns.model;

import android.text.format.DateFormat;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes.dex */
public class y4 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        String str3;
        String str4;
        com.tencent.mm.vfs.r6[] r6VarArr;
        com.tencent.mm.vfs.r6[] r6VarArrE;
        String str5 = "run";
        String str6 = "com.tencent.mm.plugin.sns.model.SnsCore$21";
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsCore$21");
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsCore");
        SnsMethodCalculate.markStartTimeMs("dumpSnsFileImp", "com.tencent.mm.plugin.sns.model.SnsCore");
        if (l4.f154647q1) {
            SnsMethodCalculate.markEndTimeMs("dumpSnsFileImp", "com.tencent.mm.plugin.sns.model.SnsCore");
            str = "run";
            str2 = "com.tencent.mm.plugin.sns.model.SnsCore$21";
        } else {
            l4.f154647q1 = true;
            com.tencent.mm.vfs.r6[] r6VarArrE2 = new com.tencent.mm.vfs.r6(l4.ga()).E();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "snscheckfile start", null);
            long j16 = 0;
            int i16 = 0;
            while (i16 < r6VarArrE2.length) {
                com.tencent.mm.vfs.r6[] r6VarArrE3 = r6VarArrE2[i16].E();
                if (r6VarArrE3 != null) {
                    int i17 = 0;
                    while (i17 < r6VarArrE3.length) {
                        String[] strArrB = r6VarArrE3[i17].B();
                        if (strArrB == null || (r6VarArrE = r6VarArrE3[i17].E()) == null) {
                            str3 = str5;
                            str4 = str6;
                            r6VarArr = r6VarArrE2;
                        } else {
                            StringBuffer stringBuffer = new StringBuffer();
                            r6VarArr = r6VarArrE2;
                            int i18 = 0;
                            while (i18 < r6VarArrE.length) {
                                com.tencent.mm.vfs.r6 r6Var = r6VarArrE[i18];
                                long jZ = j16 + r6Var.z();
                                String str7 = (String) DateFormat.format("yyyy-M-d kk:mm", r6Var.y());
                                StringBuilder sb6 = new StringBuilder();
                                sb6.append(r6Var.o());
                                sb6.append(" ");
                                String str8 = str5;
                                sb6.append(r6Var.z());
                                sb6.append(" ");
                                sb6.append(r6Var.y());
                                sb6.append(" ");
                                sb6.append(str7);
                                String string = sb6.toString();
                                stringBuffer.append(string + APLogFileUtil.SEPARATOR_LINE);
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", string, null);
                                i18++;
                                j16 = jZ;
                                r6VarArrE = r6VarArrE;
                                str5 = str8;
                                str6 = str6;
                            }
                            str3 = str5;
                            str4 = str6;
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "filepath %s %d", r6VarArrE3[i17].o(), Integer.valueOf(strArrB.length));
                        }
                        i17++;
                        r6VarArrE2 = r6VarArr;
                        str5 = str3;
                        str6 = str4;
                    }
                }
                i16++;
                r6VarArrE2 = r6VarArrE2;
                str5 = str5;
                str6 = str6;
            }
            str = str5;
            str2 = str6;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCore", "snscheckfile end " + j16, null);
            l4.f154647q1 = false;
            SnsMethodCalculate.markEndTimeMs("dumpSnsFileImp", "com.tencent.mm.plugin.sns.model.SnsCore");
        }
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.SnsCore");
        SnsMethodCalculate.markEndTimeMs(str, str2);
    }
}
