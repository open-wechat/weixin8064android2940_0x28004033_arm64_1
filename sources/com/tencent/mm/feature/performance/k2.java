package com.tencent.mm.feature.performance;

import android.content.IntentFilter;
import com.tencent.mm.plugin.performance.elf.MainProcessChecker;

/* loaded from: classes6.dex */
public class k2 implements Runnable {
    public k2(c2 c2Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        MainProcessChecker mainProcessChecker = (MainProcessChecker) oe3.i.a(MainProcessChecker.class);
        StringBuilder sb6 = mainProcessChecker.C;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("ACTION_ELF_CHECK");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        if (eo.h.a(33)) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(mainProcessChecker, intentFilter);
        } else {
            com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(mainProcessChecker, intentFilter, 4);
        }
        try {
            if (bv4.n0.c(iw1.e0.class) == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MainProcessChecker", "IExptService is null!", null);
                return;
            }
            mainProcessChecker.D = vn.w0.q();
            mainProcessChecker.f144178n = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_android_process_native, mainProcessChecker.f144177m);
            mainProcessChecker.f144180p = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_process_vm, mainProcessChecker.f144179o) * 0.01f;
            mainProcessChecker.f144182r = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_process_java, mainProcessChecker.f144181q) * 0.01f;
            long[] jArr = MainProcessChecker.F;
            jArr[0] = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_process_work_begin, 0);
            jArr[1] = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_android_process_work_end, 86400000L);
            mainProcessChecker.f144175k = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_android_process_traffic_per_min, 1048576L);
            mainProcessChecker.f144176l = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_android_process_jiffy_per_min, 6000L);
            mainProcessChecker.f144184t = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_process_is_hard_mode, true);
            mainProcessChecker.f144185u = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_process_is_check_launcher_ui, false);
            mainProcessChecker.B = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_android_process_check_time, 1200000L);
            sb6.append(" \n");
            sb6.append("***************ProcessElf Config****************");
            sb6.append("\n");
            sb6.append("| ");
            sb6.append("is64BitRuntime:");
            sb6.append(mainProcessChecker.D);
            sb6.append("\n");
            sb6.append("| ");
            sb6.append("isHardMode:");
            sb6.append(mainProcessChecker.f144184t);
            sb6.append("\n");
            sb6.append("| ");
            sb6.append("workTime:");
            sb6.append(jArr[0]);
            sb6.append("-");
            sb6.append(jArr[1]);
            sb6.append("ms");
            sb6.append("\n");
            sb6.append("| ");
            sb6.append("NATIVE_SIZE:");
            sb6.append(mainProcessChecker.f144178n);
            sb6.append("B");
            sb6.append("\n");
            sb6.append("| ");
            sb6.append("MEMORY_VM_TOP:");
            sb6.append(mainProcessChecker.f144180p);
            sb6.append("%");
            sb6.append("\n");
            sb6.append("| ");
            sb6.append("MEMORY_JAVA_TOP:");
            sb6.append(mainProcessChecker.f144182r);
            sb6.append("%");
            sb6.append("\n");
            sb6.append("| ");
            sb6.append("TRAFFIC_PER_MIN:");
            sb6.append(mainProcessChecker.f144175k);
            sb6.append("B");
            sb6.append("\n");
            sb6.append("| ");
            sb6.append("JIFFIES_PER_MIN:");
            sb6.append(mainProcessChecker.f144176l);
            sb6.append("jiffy");
            sb6.append("\n");
            sb6.append("| ");
            sb6.append("CHECK_TIME:");
            sb6.append(mainProcessChecker.B);
            sb6.append("ms");
            sb6.append("\n");
            sb6.append("************************************************");
            sb6.append("\n");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MainProcessChecker", sb6.toString(), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MainProcessChecker", "[resetConfig] ERROR!!! %s", e16);
        }
    }
}
