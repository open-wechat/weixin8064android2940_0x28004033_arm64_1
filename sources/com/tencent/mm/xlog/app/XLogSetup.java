package com.tencent.mm.xlog.app;

import android.os.Looper;
import com.tencent.mars.Mars;
import com.tencent.mars.comm.PlatformComm;
import com.tencent.mars.xlog.LogLogic;
import com.tencent.mars.xlog.Xlog;
import com.tencent.mm.cso.log.CsoLog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.q4;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v0;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mmkv.MMKV;
import eo.d0;
import java.util.Set;
import oh5.g;
import rd5.t0;
import sa5.a$$a;

/* loaded from: classes11.dex */
public class XLogSetup {
    public static Boolean appendIsSync;
    public static String cachePath;
    public static Boolean isLogcatOpen;
    public static String logPath;
    public static String nameprefix;
    private static boolean setup;
    public static Integer toolsLevel;
    public static Xlog xlog = new Xlog();
    public static boolean hasInit = false;

    public static void keep_setupXLog(boolean z16, String str, String str2, Integer num, Boolean bool, Boolean bool2, String str3) {
        if (!hasInit) {
            i0 i0Var = v0.f182545a;
            ((t0) t0.f344539d).a(new a$$a());
            hasInit = true;
        }
        cachePath = str;
        logPath = str2;
        toolsLevel = num;
        appendIsSync = bool;
        isLogcatOpen = bool2;
        nameprefix = str3;
        if (z16 && !setup) {
            setup = true;
            d0.o(Mars.libMarsXlog);
            xlog.setConsoleLogOpen(0L, isLogcatOpen.booleanValue());
            if (toolsLevel == null) {
                xlog.appenderOpen(2, 0, cachePath, logPath, nameprefix, 3);
                xlog.setMaxAliveTime(0L, 345600L);
                LogLogic.initIPxxLogInfo();
            } else {
                xlog.appenderOpen(toolsLevel.intValue(), bool.booleanValue() ? 1 : 0, cachePath, logPath, nameprefix, 0);
                xlog.setMaxAliveTime(0L, 604800L);
            }
            m2.q(xlog);
            Set set = r4.f182463i;
            m2.j("MMKV", "reset handler", null);
            MMKV.registerHandler(q4.f182446a);
            g gVar = so.g.f357641a;
            if (!z.f182635t) {
                m2.j("MicroMsg.CsoStartup", "skip initialize because cso is not enabled", null);
                return;
            }
            String strMapLibraryName = System.mapLibraryName(Mars.libMarsXlog);
            CsoLog.startXLogEngine(strMapLibraryName);
            m2.j("MicroMsg.CsoStartup", "pending xlog engine " + strMapLibraryName, null);
        }
    }

    public static void lambda$keep_setupXLog$0() {
        PlatformComm.init(a3.f181960a, new q3(Looper.getMainLooper()));
    }

    public static void realSetupXlog() {
        keep_setupXLog(true, cachePath, logPath, toolsLevel, appendIsSync, isLogcatOpen, nameprefix);
    }
}
