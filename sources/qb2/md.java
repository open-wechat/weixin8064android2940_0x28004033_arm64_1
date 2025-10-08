package qb2;

/* loaded from: classes9.dex */
public final class md implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final md f334648d = new md();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("live_exception_monitor");
        long j16 = r4VarM.getLong("PARAM_LIVE_ID", 0L);
        boolean z16 = r4VarM.getBoolean("PARAM_IS_FOREGROUND", false);
        boolean z17 = r4VarM.getBoolean("PARAM_IS_FLOAT", false);
        int i16 = r4VarM.getInt("PARAM_THREAD_CNT_IN_PROCESS", 0);
        int i17 = r4VarM.getInt("PARAM_THREAD_CNT_IN_JAVA", 0);
        boolean z18 = r4VarM.getBoolean("PARAM_IS_SCREEN_OFF", false);
        int i18 = r4VarM.getInt("PARAM_LIVING_BATTERY", 0);
        Integer numD0 = md2.k4.f304092a.d0();
        String str = com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir().getAbsolutePath() + "/crashFlag.live";
        boolean zK = com.tencent.mm.vfs.w6.k(str);
        boolean zH = com.tencent.mm.vfs.w6.h(str);
        String string = r4VarM.getString("PARAM_MEM_INFO", "");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveExceptionMonitor", "checkAndReportExceptionQuit [lastLiveId:" + j16 + ", isForeground:" + z16 + ", isFloat:" + z17 + ", screenOff:" + z18 + ", battery:" + i18 + ", curBattery:" + numD0 + ", threadCntInProcess:" + i16 + ", threadCntInJava:" + i17 + ", meminfo:" + string + " hasStack:" + zK + " deleteSuc:" + zH, null);
        ah0.z.a(np2.b.f313277b, "liveKillByUserOrSys", j16 == 0, null, null, false, false, new ld(j16, z17, z16, i16, i17, z18, i18, numD0, string, zK, zH), 60, null);
        vd.a(vd.f335039a);
    }
}
