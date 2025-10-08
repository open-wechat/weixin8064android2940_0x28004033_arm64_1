package com.tencent.mm.plugin.zero;

import android.os.Process;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.o2;
import com.tencent.wcdb.support.Log;
import java.util.HashSet;

/* loaded from: classes11.dex */
public class b implements Log.LogCallback {

    /* renamed from: a */
    public final HashSet f178410a = new HashSet();

    public b(c cVar) {
    }

    @Override // com.tencent.wcdb.support.Log.LogCallback
    public void println(int i16, String str, String str2) {
        boolean zAdd;
        o2 o2Var = m2.f182329b;
        int iMyPid = Process.myPid();
        int iMyTid = Process.myTid();
        switch (i16) {
            case 2:
                o2Var.logV(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                return;
            case 3:
                o2Var.logD(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                return;
            case 4:
                o2Var.logI(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                return;
            case 5:
                o2Var.logW(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                if (str.equals("WCDB.SQLite") && str2.startsWith("[SQLite ErrCode: 284] automatic index on ")) {
                    String strSubstring = str2.substring(41);
                    synchronized (this.f178410a) {
                        zAdd = this.f178410a.add(strSubstring);
                    }
                    if (zAdd) {
                        return;
                    }
                    try {
                        ql3.f.INSTANCE.i("DBAutoIndex", strSubstring, null);
                        return;
                    } catch (Exception e16) {
                        m2.e("DBLogger", "Cannot report automatic index: " + e16.getMessage(), null);
                        return;
                    }
                }
                return;
            case 6:
                o2Var.logE(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                return;
            case 7:
                o2Var.logF(0L, str, "", "", 0, iMyPid, iMyTid, iMyPid, str2);
                return;
            default:
                return;
        }
    }
}
