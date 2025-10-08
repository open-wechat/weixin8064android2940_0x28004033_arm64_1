package wr;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.KickOfflineEvent;
import com.tencent.mm.autogen.events.LogoutEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.wb;
import com.tencent.mm.ui.xb;
import dl.ci;
import dl.ij;

/* loaded from: classes7.dex */
public class z3 extends com.tencent.mm.sdk.event.n {
    public z3() {
        super(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ?? r76;
        n7 n7Var = n7.f50963f;
        ci ciVar = ((KickOfflineEvent) iEvent).f51799g;
        String str = ciVar.f212497a;
        String str2 = ciVar.f212498b;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WorkerProfile", "summertoken KickOffline callback wording[%s], url[%s]", str, str2);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(322L, 21L, 1L, true);
        LauncherUI launcherUI = LauncherUI.getInstance();
        Object[] objArr = new Object[2];
        objArr[0] = 4021;
        Object[] objArr2 = new Object[3];
        objArr2[0] = str;
        objArr2[1] = str2;
        objArr2[2] = Boolean.valueOf(launcherUI == null || launcherUI.isFinishing());
        objArr[1] = String.format("%s|%s|%b", objArr2);
        g0Var.c(11098, objArr);
        if (launcherUI == null || launcherUI.isFinishing()) {
            g0Var.idkeyStat(322L, 22L, 1L, true);
            Object[] objArr3 = new Object[2];
            objArr3[0] = 4022;
            Object[] objArr4 = new Object[3];
            objArr4[0] = str;
            r76 = 1;
            objArr4[1] = str2;
            objArr4[2] = Boolean.valueOf(launcherUI == null);
            objArr3[1] = String.format("%s|%s|%b", objArr4);
            g0Var.c(11098, objArr3);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.WorkerProfile", "summertoken KickOffline error LauncherUI is null launcherisFirst[%b], launcheruiOnTop[%b] return", Boolean.valueOf(n7.f50964g), Boolean.valueOf(n7.f50965h));
        } else {
            r76 = 1;
        }
        Intent intentAddFlags = new Intent().setClass(launcherUI, LauncherUI.class).putExtra("Intro_Switch", (boolean) r76).putExtra("animation_pop_in", (boolean) r76).addFlags(67108864);
        LogoutEvent logoutEvent = new LogoutEvent();
        ij ijVar = logoutEvent.f51831g;
        ijVar.getClass();
        ijVar.f213154a = r76;
        logoutEvent.e();
        tw4.e1.L(launcherUI, str, launcherUI.getString(R.string.f46545yv), new wb(str2, launcherUI, intentAddFlags), new xb(str2, launcherUI, intentAddFlags));
        return false;
    }
}
