package nt0;

/* loaded from: classes9.dex */
public abstract class k8 {
    public static void a(int i16) {
        boolean zP = ho.b.p();
        boolean zQ = ho.b.q();
        boolean zA = ho.b.a();
        boolean zB = ho.b.b();
        boolean zH = ho.b.h();
        boolean zO = ho.b.o();
        int i17 = ho.b.s().getInt("settings_active_begin_time_hour", 8);
        int i18 = ho.b.s().getInt("settings_active_begin_time_min", 0);
        int i19 = ho.b.s().getInt("settings_active_end_time_hour", 23);
        int i26 = ho.b.s().getInt("settings_active_end_time_min", 0);
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        Boolean bool = Boolean.TRUE;
        boolean zBooleanValue = ((Boolean) r2VarD.l(73217, bool)).booleanValue();
        rg0.j1.i();
        boolean zBooleanValue2 = ((Boolean) rg0.j1.u().d().l(73218, bool)).booleanValue();
        boolean z16 = zBooleanValue || zBooleanValue2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KvNotificationStat", "doStatNotification, isNewMsgNotification: %s, isNewVoipMsgNotification: %s, isNotificationShowDetail: %s, isNotificationSound: %s, isNotificationShake: %s, isActiveSilentTime: %s, activeBegin: %s, activeEnd: %s, scene: %s, voipSound: %s, voipAudioSound: %s, voipHasSound: %s", Boolean.valueOf(zP), Boolean.valueOf(zQ), Boolean.valueOf(zA), Boolean.valueOf(zB), Boolean.valueOf(zH), Boolean.valueOf(zO), c(i17) + c(i18), c(i19) + c(i26), Integer.valueOf(i16), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2), Boolean.valueOf(z16));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[10];
        objArr[0] = Integer.valueOf(zP ? 1 : 2);
        objArr[1] = Integer.valueOf(zQ ? 1 : 2);
        objArr[2] = Integer.valueOf(zA ? 1 : 2);
        objArr[3] = Integer.valueOf(zB ? 1 : 2);
        objArr[4] = Integer.valueOf(zH ? 1 : 2);
        objArr[5] = Integer.valueOf(zO ? 2 : 1);
        objArr[6] = c(i19) + c(i26);
        objArr[7] = c(i17) + c(i18);
        objArr[8] = Integer.valueOf(i16);
        objArr[9] = Integer.valueOf(z16 ? 1 : 2);
        g0Var.c(15308, objArr);
    }

    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static void b(boolean z16, boolean z17) {
        boolean zP = ho.b.p();
        boolean zQ = ho.b.q();
        rg0.j1.i();
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        Boolean bool = Boolean.TRUE;
        boolean zBooleanValue = ((Boolean) r2VarD.l(73217, bool)).booleanValue();
        rg0.j1.i();
        boolean zBooleanValue2 = ((Boolean) rg0.j1.u().d().l(73218, bool)).booleanValue();
        int i16 = 1;
        ?? r76 = (zBooleanValue || zBooleanValue2) ? 1 : 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.KvNotificationStat", "doStatSysNotificationAfterModify, switchNewMsg: %s, switchVoipInvite: %s, isNewMsgNotification: %s, isNewVoipMsgNotification: %s, voipSound: %s, voipAudioSound: %s, voipHasSound: %s", Boolean.valueOf(z16), Boolean.valueOf(z17), Boolean.valueOf(zP), Boolean.valueOf(zQ), Boolean.valueOf(zBooleanValue), Boolean.valueOf(zBooleanValue2), Boolean.valueOf((boolean) r76));
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[8];
        objArr[0] = Integer.valueOf(zP ? 1 : 0);
        objArr[1] = Integer.valueOf(zQ ? 1 : 0);
        objArr[2] = Integer.valueOf((int) r76);
        objArr[3] = 0;
        objArr[4] = Integer.valueOf(z16 ? zP ? 2 : 1 : 0);
        if (!z17) {
            i16 = 0;
        } else if (zQ) {
            i16 = 2;
        }
        objArr[5] = Integer.valueOf(i16);
        objArr[6] = 0;
        objArr[7] = 0;
        g0Var.c(14852, objArr);
    }

    public static String c(int i16) {
        if (i16 <= 10) {
            return "0" + i16;
        }
        return i16 + "";
    }
}
