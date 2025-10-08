package c70;

/* loaded from: classes6.dex */
public abstract class r3 {
    public static boolean a() {
        int i16 = qy1.d.g().i("clicfg_deep_background_process_reclaim", 0, true, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProcessReclaimSwitch", "isAppDeepBackgroundEnabled:" + i16, null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return i16 == 0;
    }

    public static boolean b() {
        int i16 = qy1.d.g().i("clicfg_exdevice_auto_release", 1, true, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProcessReclaimSwitch", "isExDeviceProcessReclaimDisabled:" + i16, null);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return i16 == 0;
    }
}
