package com.tencent.mm.feature.performance;

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Process;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import nt0.w7;

/* loaded from: classes11.dex */
public final class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f63644d;

    public i4(Context context) {
        this.f63644d = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gl0.w1 w1Var = gl0.a3.f254075d;
        boolean zO = w1Var.a().o();
        Context context = this.f63644d;
        if (zO) {
            int i16 = hl0.f0.a().getInt("acc_proc_life_pull_up_num", -1);
            com.tencent.mm.sdk.platformtools.r4 r4VarA = hl0.f0.a();
            int i17 = i16 + 1;
            if (1 >= i17) {
                i17 = 1;
            }
            r4VarA.putInt("acc_proc_life_pull_up_num", i17);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.FeatureService", "pullUpNum: " + i16 + " + 1", null);
            if (((Boolean) w1Var.a().f254082c.getValue()).booleanValue()) {
                long accDeadCount = gl0.t0.f254212k.i().getAccDeadCount();
                int iH = w1Var.a().h();
                gl0.p1 p1VarA = gl0.p1.f254161d.a();
                String PROCESS_MAIN = z9.f182649a;
                kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
                ApplicationExitInfo applicationExitInfoB = p1VarA.b(PROCESS_MAIN, iH);
                long jCurrentTimeMillis = (applicationExitInfoB == null || Build.VERSION.SDK_INT < 30) ? -1L : System.currentTimeMillis() - applicationExitInfoB.getTimestamp();
                StringBuilder sb6 = new StringBuilder("(");
                sb6.append(iH);
                sb6.append(">>");
                sb6.append(Process.myPid());
                sb6.append("): No.");
                sb6.append(i16);
                sb6.append("+1, @");
                sb6.append(accDeadCount);
                sb6.append(", ");
                sb6.append(jCurrentTimeMillis > 0 ? String.valueOf(jCurrentTimeMillis / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) : "N/A");
                sb6.append(" \u5206\u949f");
                String string = sb6.toString();
                w1Var.a().q("\u8fdb\u7a0b\u542f\u52a8" + string);
                s3.j0 j0Var = new s3.j0(context, "reminder_channel_id");
                j0Var.B.icon = R.drawable.c7v;
                j0Var.g("\u8fdb\u7a0b\u542f\u52a8");
                j0Var.f(string);
                j0Var.h(16, true);
                w7 w7Var = ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d;
                if (w7Var != null) {
                    ((com.tencent.mm.booter.notification.x) w7Var).l(j0Var.c(), true);
                }
            }
        }
        if (Build.VERSION.SDK_INT >= 25) {
            try {
                Object systemService = context.getSystemService("shortcut");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.pm.ShortcutManager");
                ShortcutManager shortcutManager = (ShortcutManager) systemService;
                shortcutManager.removeDynamicShortcuts(ph5.b0.c("MicroMsg.proc.FeatureService.ManualRecycleId"));
                w1Var.a().getClass();
                com.tencent.mm.booter.s sVar = ((vg0.c) rg0.j1.p().a()).f381494g;
                if (sVar != null ? x8.m1(sVar.a(".com.tencent.mm.debug.manual_recycle_enable"), false) : false) {
                    ShortcutInfo.Builder icon = new ShortcutInfo.Builder(context, "MicroMsg.proc.FeatureService.ManualRecycleId").setShortLabel("\u5173\u95ed\u5fae\u4fe1").setRank(10).setLongLabel("\u5173\u95ed\u5fae\u4fe1").setIcon(Icon.createWithResource(com.tencent.mm.sdk.platformtools.a3.f181960a, R.drawable.f38855cw1));
                    Intent intent = new Intent("com.tencent.mm.ui.ShortCutDispatchAction");
                    intent.putExtra("LauncherUI.Shortcut.LaunchType", "launch_type_manual_recycle");
                    ShortcutInfo shortcutInfoBuild = icon.setIntent(intent).build();
                    kotlin.jvm.internal.o.f(shortcutInfoBuild, "build(...)");
                    shortcutManager.removeDynamicShortcuts(ph5.b0.c("MicroMsg.proc.FeatureService.ManualRecycleId"));
                    shortcutManager.addDynamicShortcuts(ph5.b0.c(shortcutInfoBuild));
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.FeatureService", "addShortcut failed: " + e16.getMessage(), null);
            }
        }
    }
}
