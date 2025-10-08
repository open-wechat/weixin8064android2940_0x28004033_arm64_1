package com.tencent.mm.plugin.zero;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.o2;
import com.tencent.stubs.logger.Log;

/* loaded from: classes11.dex */
public class g1 implements Log.Logger {
    public g1(n1 n1Var) {
    }

    @Override // com.tencent.stubs.logger.Log.Logger
    public boolean isLoggable(String str, int i16) {
        return i16 >= 2 && i16 <= 7 && n1.f178448g[i16] >= m2.g();
    }

    @Override // com.tencent.stubs.logger.Log.Logger
    public void println(int i16, String str, String str2) {
        if (isLoggable(str, i16)) {
            o2 o2Var = m2.f182329b;
            int iMyPid = Process.myPid();
            int iMyTid = Process.myTid();
            switch (i16) {
                case 2:
                    o2Var.logV(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                    break;
                case 3:
                    o2Var.logD(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                    break;
                case 4:
                    o2Var.logI(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                    break;
                case 5:
                    o2Var.logW(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                    break;
                case 6:
                    o2Var.logE(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                    break;
                case 7:
                    o2Var.logF(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                    break;
            }
        }
    }
}
