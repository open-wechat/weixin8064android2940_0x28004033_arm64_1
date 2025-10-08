package bh3;

import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class h4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReadMailUI f16019d;

    public h4(ReadMailUI readMailUI) {
        this.f16019d = readMailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/ReadMailUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ReadMailUI readMailUI = this.f16019d;
        int i16 = readMailUI.f145710J;
        if (i16 == 0) {
            ReadMailUI.K6(readMailUI, 11288, 2);
            if (x8.K0(this.f16019d.D) || x8.K0(this.f16019d.E)) {
                ReadMailUI readMailUI2 = this.f16019d;
                readMailUI2.getClass();
                ((rd5.t0) rd5.t0.f344539d).h(new y3(readMailUI2), "initQQMailDownloadUrlAndMD5");
            } else {
                ReadMailUI.L6(this.f16019d);
            }
        } else if (i16 == 1) {
            ReadMailUI.K6(readMailUI, 11288, 1);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ReadMailUI", "cancel_download_task:fail_apilevel_too_low downloadId = %d", Long.valueOf(this.f16019d.F));
        } else if (i16 == 2) {
            ReadMailUI.K6(readMailUI, 11288, 3);
            ReadMailUI readMailUI3 = this.f16019d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReadMailUI", "try to install %s", readMailUI3.H);
            if (!x8.K0(readMailUI3.H)) {
                n70.y yVar = (n70.y) bv4.n0.c(n70.y.class);
                String str = readMailUI3.H;
                ((m70.c) yVar).getClass();
                com.tencent.mm.pluginsdk.model.app.o1.d(readMailUI3, str, null, false);
            }
        } else if (i16 == 3) {
            ReadMailUI.K6(readMailUI, 11288, 4);
            ReadMailUI readMailUI4 = this.f16019d;
            readMailUI4.getClass();
            Intent intent = new Intent();
            if (x8.K0(readMailUI4.L)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ReadMailUI", "mQQMailSchemeForUnread is null", null);
                Intent launchIntentForPackage = readMailUI4.getPackageManager().getLaunchIntentForPackage("com.tencent.androidqqmail");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(launchIntentForPackage);
                Collections.reverse(arrayList2);
                ie0.a.d(readMailUI4, arrayList2.toArray(), "com/tencent/mm/plugin/qqmail/ui/ReadMailUI", "openQQMail", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                readMailUI4.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(readMailUI4, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI", "openQQMail", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } else {
                intent.setData(Uri.parse(readMailUI4.L));
                intent.addFlags(268435456);
                intent.addFlags(32768);
                if (x8.I0(readMailUI4, intent, false, false)) {
                    iv4.a.a(new c4(readMailUI4, intent));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ReadMailUI", "schema failed", null);
                    iv4.a.a(new f4(readMailUI4));
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/ReadMailUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
