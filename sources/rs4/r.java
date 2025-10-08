package rs4;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;
import com.tencent.mm.sandbox.updater.UpdaterService;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.y2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppUpdaterUI f349321d;

    public r(AppUpdaterUI appUpdaterUI) {
        this.f349321d = appUpdaterUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        yj.l lVar;
        AppUpdaterUI appUpdaterUI = this.f349321d;
        if (appUpdaterUI.f181837h.f349356r == 1) {
            o0.h(appUpdaterUI, 6, 0);
        }
        if (!eo.m.c().equals("mounted")) {
            m2.e("MicroMsg.AppUpdaterUI", "no sdcard.", null);
            appUpdaterUI.f181835f.dismiss();
            AppUpdaterUI.G6(appUpdaterUI);
            return;
        }
        x0 x0Var = appUpdaterUI.f181837h;
        if ((x0Var.f349360v & 1) != 0) {
            m2.e("MicroMsg.AppUpdaterUI", "package has set external update mode", null);
            Uri uri = Uri.parse(appUpdaterUI.f181837h.f349361w);
            Intent intentAddFlags = new Intent("android.intent.action.VIEW", uri).addFlags(268435456);
            if (uri == null || intentAddFlags == null || !x8.I0(appUpdaterUI, intentAddFlags, false, false)) {
                m2.e("MicroMsg.AppUpdaterUI", "parse market uri failed, jump to weixin.qq.com", null);
                Intent intentAddFlags2 = new Intent("android.intent.action.VIEW", Uri.parse(y2.f199205a)).addFlags(268435456);
                try {
                    AppUpdaterUI appUpdaterUI2 = this.f349321d;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intentAddFlags2);
                    Collections.reverse(arrayList);
                    ie0.a.d(appUpdaterUI2, arrayList.toArray(), "com/tencent/mm/sandbox/updater/AppUpdaterUI$5", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    appUpdaterUI2.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(appUpdaterUI2, "com/tencent/mm/sandbox/updater/AppUpdaterUI$5", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Exception e16) {
                    m2.n("MicroMsg.AppUpdaterUI", e16, "", new Object[0]);
                }
            } else {
                m2.j("MicroMsg.AppUpdaterUI", "parse market uri ok", null);
                try {
                    AppUpdaterUI appUpdaterUI3 = this.f349321d;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intentAddFlags);
                    Collections.reverse(arrayList2);
                    ie0.a.d(appUpdaterUI3, arrayList2.toArray(), "com/tencent/mm/sandbox/updater/AppUpdaterUI$5", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    appUpdaterUI3.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(appUpdaterUI3, "com/tencent/mm/sandbox/updater/AppUpdaterUI$5", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (Exception e17) {
                    m2.n("MicroMsg.AppUpdaterUI", e17, "", new Object[0]);
                }
            }
            appUpdaterUI.I6();
            return;
        }
        String strC = com.tencent.mm.sandbox.monitor.l.c(x0Var.f349348j, x0Var.f349359u);
        if (x8.K0(strC) && (lVar = appUpdaterUI.f181837h.f349353o) != null) {
            strC = com.tencent.mm.sandbox.monitor.l.f181814f + lVar.f437145b + ".apk";
            if (!com.tencent.mm.sandbox.monitor.o.c(strC) || !yj.b.a(strC)) {
                strC = null;
            }
        }
        if (strC != null) {
            m2.j("MicroMsg.AppUpdaterUI", "update package already exist.", null);
            AppUpdaterUI.H6(appUpdaterUI, 8);
            if (appUpdaterUI.f181837h.f349354p) {
                AppUpdaterUI.H6(appUpdaterUI, 0);
            } else {
                AppUpdaterUI.H6(appUpdaterUI, 9);
            }
            appUpdaterUI.f181837h.l(1, true);
            ((m) appUpdaterUI.f181838i).b(strC);
            return;
        }
        int i17 = appUpdaterUI.f181837h.f349356r;
        int i18 = appUpdaterUI.f181837h.f349342d;
        x0 x0Var2 = appUpdaterUI.f181837h;
        int i19 = x0Var2.f349356r;
        if (i19 == 0) {
            x0Var2.m(false);
            return;
        }
        if (i19 != 1) {
            m2.e("MicroMsg.AppUpdaterUI", "silence download never go here!", null);
            return;
        }
        appUpdaterUI.I6();
        Intent intent = new Intent(appUpdaterUI.getIntent());
        intent.setClass(appUpdaterUI, UpdaterService.class);
        intent.putExtra("intent_extra_run_in_foreground", true);
        gu4.f0.e(intent, "sandbox", true, oq4.l.e("sandbox"));
        if (appUpdaterUI.f181837h.f349359u) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(614L, 56L, 1L, false);
        }
    }
}
