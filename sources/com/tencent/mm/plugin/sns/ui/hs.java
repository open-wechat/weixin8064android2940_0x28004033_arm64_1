package com.tencent.mm.plugin.sns.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.SightParams;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class hs implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ts f158721d;

    /* renamed from: e */
    public final /* synthetic */ SnsTimeLineUI f158722e;

    public hs(SnsTimeLineUI snsTimeLineUI, ts tsVar) {
        this.f158722e = snsTimeLineUI;
        this.f158721d = tsVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$69");
        SnsTimeLineUI snsTimeLineUI = this.f158722e;
        SnsTimeLineUI.k7(snsTimeLineUI).b(1);
        SnsTimeLineUI.l7(snsTimeLineUI, SnsTimeLineUI.k7(snsTimeLineUI));
        int i17 = this.f158721d.f160664b;
        if (i17 == 0) {
            SnsMethodCalculate.markStartTimeMs("access$6800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markStartTimeMs("doDownloadWeishi", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            Intent intent = new Intent();
            intent.putExtra("rawUrl", "https://mobile.qzone.qq.com/l?g=4991");
            oq4.l.j(snsTimeLineUI, "webview", ".ui.tools.WebViewUI", intent, null);
            SnsMethodCalculate.markEndTimeMs("doDownloadWeishi", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markEndTimeMs("access$6800", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        } else if (i17 == 2) {
            SnsMethodCalculate.markStartTimeMs("access$6700", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            SnsMethodCalculate.markStartTimeMs("doCpatureWeiShiSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            if (gp.b.v(snsTimeLineUI) || gp.b.e(snsTimeLineUI)) {
                SnsMethodCalculate.markEndTimeMs("doCpatureWeiShiSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            } else {
                long jC = nt0.kc.c();
                String strL = pw3.x0.l();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsTimeLineUI", "doCpatureMMSight sessionID:%s", strL);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13822, 1, 2, strL, Long.valueOf(jC));
                Intent intent2 = new Intent();
                AppCompatActivity context = snsTimeLineUI.getContext();
                SightParams sightParams = (SightParams) intent2.getParcelableExtra("KEY_SIGHT_PARAMS");
                if (sightParams == null) {
                    sightParams = new SightParams(2, 0);
                }
                sightParams.f140024q = strL;
                if (com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
                    strL = System.currentTimeMillis() + "_" + com.tencent.mm.sdk.platformtools.x8.X(5);
                }
                intent2.setAction("android.intent.action.VIEW");
                intent2.setData(Uri.parse("weishi://camera?forceNoShowLogin=1"));
                intent2.setPackage("com.tencent.weishi");
                intent2.setFlags(268435456);
                context.getSharedPreferences("opensdk_shareTicket", 0).edit().putString(intent2.getPackage(), strL).apply();
                try {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intent2);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/TakePhotoUtil", "takeWeiShiSight", "(Landroid/content/Context;ILandroid/content/Intent;ILjava/lang/String;ILjava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "com/tencent/mm/pluginsdk/ui/tools/TakePhotoUtil", "takeWeiShiSight", "(Landroid/content/Context;ILandroid/content/Intent;ILjava/lang/String;ILjava/lang/String;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.overridePendingTransition(R.anim.e0, -1);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TakePhotoUtil", "takeWeishiSight Exception: %s", e16.getMessage());
                }
                SnsMethodCalculate.markEndTimeMs("doCpatureWeiShiSight", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            }
            SnsMethodCalculate.markEndTimeMs("access$6700", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$69");
    }
}
