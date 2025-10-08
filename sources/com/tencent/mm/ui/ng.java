package com.tencent.mm.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class ng implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ og f196256d;

    public ng(og ogVar) {
        this.f196256d = ogVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws Throwable {
        com.tencent.mm.plugin.multitalk.model.c3 c3Var = (com.tencent.mm.plugin.multitalk.model.c3) obj;
        StringBuilder sb6 = new StringBuilder("value is ");
        sb6.append(c3Var);
        sb6.append(" and ");
        sb6.append(c3Var != null ? Long.valueOf(c3Var.f141102c) : null);
        sb6.append(" and ");
        sb6.append(c3Var != null ? c3Var.f141101b : null);
        sb6.append(" and ");
        sb6.append(c3Var != null ? c3Var.f141100a : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProfileReadyPluginUI", sb6.toString(), null);
        boolean z16 = com.tencent.mm.plugin.multitalk.model.e3.sa().z();
        og ogVar = this.f196256d;
        if (!z16) {
            Context context = ogVar.f196285a;
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = context.getString(R.string.ibg);
            b4Var.b(R.raw.icons_filled_info);
            ogVar.f196295k = b4Var.c();
            return;
        }
        if (c3Var == null) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = ogVar.f196296l;
            if (r3Var != null) {
                r3Var.dismiss();
                return;
            }
            return;
        }
        boolean zB = kotlin.jvm.internal.o.b(c3Var.f141100a, com.tencent.mm.vfs.w6.q(ogVar.f196286b));
        String str = ogVar.f196286b;
        Context context2 = ogVar.f196285a;
        if (!zB) {
            k83.n3 n3Var = k83.o3.f287539e;
            String strQ = com.tencent.mm.vfs.w6.q(str);
            kotlin.jvm.internal.o.f(strQ, "getFileMD5String(...)");
            n3Var.b(strQ, null);
            ogVar.f196296l = com.tencent.mm.ui.widget.dialog.r3.g(context2, context2.getString(R.string.f46867b73), false, 3, null);
            return;
        }
        if (kotlin.jvm.internal.o.b(c3Var.f141101b, Boolean.TRUE) || (System.currentTimeMillis() - c3Var.f141102c >= 3000 && c3Var.f141101b == null)) {
            com.tencent.mm.ui.widget.dialog.c4 c4Var = ogVar.f196295k;
            if (c4Var != null) {
                c4Var.cancel();
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var2 = ogVar.f196296l;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            androidx.lifecycle.j0 j0Var = com.tencent.mm.plugin.multitalk.model.e3.sa().f141365q1;
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            j0Var.removeObservers((MMActivity) context2);
            Intent intent = new Intent(context2, (Class<?>) MultiTalkMainUI.class);
            intent.setFlags(603979776);
            intent.putExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str);
            intent.putExtra("fileExt", ogVar.f196287c);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProjectReportHelper", "markStartProjectDuringProfileUI", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1538L, 3L, 1L);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/ui/ScreenProfileReadyPluginUI", "goToScreenCastShow", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/ui/ScreenProfileReadyPluginUI", "goToScreenCastShow", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (!kotlin.jvm.internal.o.b(c3Var.f141101b, Boolean.FALSE)) {
            if (System.currentTimeMillis() - c3Var.f141102c < 3000) {
                com.tencent.mm.ui.widget.dialog.c4 c4Var2 = ogVar.f196295k;
                if (c4Var2 != null) {
                    c4Var2.cancel();
                }
                com.tencent.mm.ui.widget.dialog.r3 r3Var3 = ogVar.f196296l;
                if (r3Var3 != null) {
                    r3Var3.dismiss();
                }
                ogVar.f196296l = com.tencent.mm.ui.widget.dialog.r3.g(context2, context2.getString(R.string.f46867b73), false, 3, null);
                return;
            }
            com.tencent.mm.ui.widget.dialog.c4 c4Var3 = ogVar.f196295k;
            if (c4Var3 != null) {
                c4Var3.cancel();
            }
            com.tencent.mm.ui.widget.dialog.r3 r3Var4 = ogVar.f196296l;
            if (r3Var4 != null) {
                r3Var4.dismiss();
                return;
            }
            return;
        }
        com.tencent.mm.ui.widget.dialog.c4 c4Var4 = ogVar.f196295k;
        if (c4Var4 != null) {
            c4Var4.cancel();
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var5 = ogVar.f196296l;
        if (r3Var5 != null) {
            r3Var5.dismiss();
        }
        int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var2 = new com.tencent.mm.ui.widget.dialog.b4(context2);
        b4Var2.f198353c = context2.getString(R.string.cf6);
        b4Var2.b(R.raw.icons_filled_info);
        ogVar.f196295k = b4Var2.c();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context2).setRequestedOrientation(1);
        androidx.lifecycle.j0 j0Var2 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141365q1;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        j0Var2.removeObservers((MMActivity) context2);
        Intent intent2 = new Intent(context2, (Class<?>) MultiTalkMainUI.class);
        intent2.setFlags(603979776);
        Context context3 = ogVar.f196285a;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.d(context3, arrayList2.toArray(), "com/tencent/mm/ui/ScreenProfileReadyPluginUI$mSecurityObserver$1", "onChanged", "(Lcom/tencent/mm/plugin/multitalk/model/SecurityParamsData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context3.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context3, "com/tencent/mm/ui/ScreenProfileReadyPluginUI$mSecurityObserver$1", "onChanged", "(Lcom/tencent/mm/plugin/multitalk/model/SecurityParamsData;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
