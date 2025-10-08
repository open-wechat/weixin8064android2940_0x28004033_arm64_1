package rs4;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.sandbox.SubCoreSandBox;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;
import com.tencent.mm.sandbox.updater.Updater;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import javax.xml.parsers.ParserConfigurationException;
import nt0.y9;
import org.xml.sax.SAXException;
import qp4.o1;
import rg0.j1;
import wq4.fg3;

/* loaded from: classes9.dex */
public class s0 implements y9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qs4.a f349326a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Updater f349327b;

    public s0(Updater updater, qs4.a aVar) {
        this.f349327b = updater;
        this.f349326a = aVar;
    }

    @Override // nt0.y9
    public void a(com.tencent.mm.network.s sVar) throws ParserConfigurationException, SAXException, IOException {
        if (sVar == null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 52L, 1L, true);
            nh5.a.g("updater invalid assert", false);
        }
        ((com.tencent.mm.booter.notification.x) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).f(34);
        Updater updater = this.f349327b;
        m2.j("MicroMsg.Updater", "go to update, isSilenceDownload:%s", Boolean.valueOf(updater.f181845h));
        if (!eo.m.c().equals("mounted")) {
            m2.e("MicroMsg.Updater", "no sdcard.", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 53L, 1L, true);
            updater.f181845h = false;
        }
        qs4.a aVar = this.f349326a;
        com.tencent.mm.protobuf.f fVar = aVar.f339599d.f66621b.f66604a;
        int i16 = ((fg3) fVar).f399050f;
        String str = ((fg3) fVar).f399054m;
        boolean z16 = x8.f182599a;
        yj.m mVarA = yj.m.a(str);
        yj.l lVar = mVarA != null ? (yj.l) ((HashMap) mVarA.f437150b).get(o1.a(updater.getContext())) : null;
        if (lVar != null) {
            i16 += lVar.f437148e;
        }
        if (!eo.i.c(i16)) {
            m2.e("MicroMsg.Updater", "no enough space.", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 54L, 1L, true);
            updater.f181845h = false;
        }
        if ((com.tencent.mm.sdk.platformtools.a0.f181946a & 1) != 0) {
            m2.j("MicroMsg.Updater", "channel pack, not silence download.", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 55L, 1L, true);
            updater.f181845h = false;
        }
        int i17 = updater.f181841d;
        com.tencent.mm.modelbase.o oVar = aVar.f339599d;
        if (i17 == 2 && !updater.f181846i) {
            String strB = o0.b();
            if (com.tencent.mm.sandbox.monitor.l.c(((fg3) oVar.f66621b.f66604a).f399049e, false) != null && !x8.K0(strB) && strB.equals(((fg3) oVar.f66621b.f66604a).f399049e)) {
                m2.j("MicroMsg.Updater", "we already have this pack %s being to install, just ignore this update request", strB);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 56L, 1L, true);
                return;
            }
        }
        if (SubCoreSandBox.f149274d) {
            fg3 fg3Var = (fg3) oVar.f66621b.f66604a;
            fg3Var.f399055n = 1;
            fg3Var.f399056o = "http://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=page/android_exp__index";
            fg3Var.f399057p = SubCoreSandBox.f149275e ? 1 : 0;
        }
        fg3 fg3Var2 = (fg3) oVar.f66621b.f66604a;
        if (fg3Var2 != null && fg3Var2.f399055n != 0 && !x8.K0(fg3Var2.f399056o)) {
            String str2 = fg3Var2.f399056o;
            Context context = updater.getContext();
            String string = context.getString(R.string.f46506xu);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setClassName(a3.f181961b, "com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
            intent.putExtra("rawUrl", str2);
            intent.putExtra("showShare", false);
            intent.putExtra("show_bottom", false);
            intent.setFlags(872415232);
            PendingIntent activity = PendingIntent.getActivity(updater.getContext(), 0, intent, eo.g0.a(268435456));
            s3.j0 j0Var = new s3.j0(updater.getContext(), "reminder_channel_id");
            j0Var.m(null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Notification notification = j0Var.B;
            notification.when = jCurrentTimeMillis;
            j0Var.g(string);
            j0Var.f("");
            j0Var.f351597g = activity;
            notification.icon = R.drawable.c7v;
            Notification notificationC = j0Var.c();
            notificationC.flags |= 16;
            ((NotificationManager) context.getSystemService("notification")).notify(99, notificationC);
            o0.f();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 57L, 1L, true);
            return;
        }
        if (updater.f181845h) {
            m2.j("MicroMsg.Updater", "summerupdate gonna start UpdaterService checkcontrol", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 58L, 1L, true);
            s1 s1Var = j1.n().f345592b;
            r0 r0Var = new r0(this, sVar);
            updater.f181847m = r0Var;
            s1Var.a(725, r0Var);
            j1.n().f345592b.g(new com.tencent.mm.modelsimple.q0(0));
        } else {
            m2.j("MicroMsg.Updater", "gonna start AppUpdaterUI", null);
            Intent intent2 = new Intent(updater.getContext(), (Class<?>) AppUpdaterUI.class);
            Updater.a(updater, intent2, sVar, aVar);
            m2.j("MicroMsg.Updater", "current updateType : %s", Integer.valueOf(updater.f181841d));
            if (updater.f181841d == 1) {
                intent2.putExtra("intent_extra_download_mode", 0);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 60L, 1L, true);
            } else {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(405L, 61L, 1L, true);
                intent2.putExtra("intent_extra_download_mode", 1);
            }
            Context context2 = updater.getContext();
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/sandbox/updater/Updater$3", "onSceneEnd", "(Lcom/tencent/mm/network/IDispatcher;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/sandbox/updater/Updater$3", "onSceneEnd", "(Lcom/tencent/mm/network/IDispatcher;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        if (updater.f181841d != 3) {
            ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
            ke0.a.g().r(262145, true);
        }
        com.tencent.mm.pluginsdk.model.app.b.a();
    }
}
