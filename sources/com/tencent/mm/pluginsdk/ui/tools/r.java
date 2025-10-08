package com.tencent.mm.pluginsdk.ui.tools;

import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181403d;

    public r(AppChooserUI appChooserUI) {
        this.f181403d = appChooserUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserUI", "mDownloadOnClickListener", null);
        AppChooserUI appChooserUI = this.f181403d;
        if (appChooserUI.f180899f != null) {
            e0 e0Var = appChooserUI.Q6() ? appChooserUI.P : appChooserUI.f180899f.f181058e;
            if (e0Var == e0.UNINSTALL) {
                d0 d0Var = appChooserUI.Q;
                if (d0Var != null && d0Var.f181116b.isShowing()) {
                    appChooserUI.Q.f181116b.dismiss();
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(appChooserUI.f180915x.f())) {
                    Intent intent = new Intent();
                    intent.setClassName(appChooserUI.getContext(), "com.tencent.mm.plugin.webview.ui.tools.WebViewDownloadUI");
                    intent.putExtra("task_name", appChooserUI.f180915x.c());
                    intent.putExtra("task_download_type", 1);
                    bs.u uVarB = appChooserUI.f180915x.b();
                    String strC = appChooserUI.f180915x.c();
                    if (uVarB.f17570d > 0) {
                        strC = appChooserUI.getResources().getString(uVarB.f17570d);
                    } else if (!com.tencent.mm.sdk.platformtools.x8.K0(uVarB.f17571e)) {
                        strC = uVarB.f17571e;
                    }
                    intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strC);
                    intent.putExtra("icon_res_id", uVarB.f17567a);
                    if (appChooserUI.f180918z == 1) {
                        intent.putExtra("task_url", "http://appchannel.html5.qq.com/directdown?app=qqbrowser&channel=10375");
                    } else {
                        intent.putExtra("task_url", appChooserUI.f180915x.d());
                    }
                    intent.putExtra("fileType", 1);
                    intent.putExtra("package_name", appChooserUI.f180915x.e());
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(intent);
                    Collections.reverse(arrayList2);
                    ie0.a.d(appChooserUI, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI", "tryDownloadQB", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    appChooserUI.startActivity((Intent) arrayList2.get(0));
                    ie0.a.f(appChooserUI, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI", "tryDownloadQB", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } else {
                    Intent intent2 = new Intent();
                    intent2.putExtra("rawUrl", appChooserUI.f180915x.f());
                    oq4.l.j(appChooserUI.getContext(), "webview", ".ui.tools.WebViewUI", intent2, null);
                }
                com.tencent.mm.pluginsdk.model.l3 l3VarA = com.tencent.mm.pluginsdk.model.l3.a();
                int i16 = appChooserUI.f180912u;
                l3VarA.getClass();
                if (i16 == 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10998, 2);
                } else if (i16 == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11091, 2);
                }
                if (appChooserUI.f180912u == 0) {
                    if (appChooserUI.L) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11168, 4, Integer.valueOf(appChooserUI.f180918z));
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11168, 3, Integer.valueOf(appChooserUI.f180918z));
                    }
                }
                if (appChooserUI.f180912u == 1) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 5, "");
                }
            } else if (e0Var == e0.DOWNLOADED) {
                long j16 = appChooserUI.N;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppChooserUI", "installRecommendApp", null);
                ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
                String str = com.tencent.mm.plugin.downloader.model.r0.i().p(j16).f91603g;
                n70.y yVar = (n70.y) bv4.n0.c(n70.y.class);
                AppCompatActivity context = appChooserUI.getContext();
                l lVar = new l(appChooserUI);
                ((m70.c) yVar).getClass();
                com.tencent.mm.pluginsdk.model.app.o1.d(context, str, lVar, false);
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/AppChooserUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
