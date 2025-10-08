package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class k6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t6 f189679d;

    public k6(t6 t6Var) {
        this.f189679d = t6Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        t6 t6Var = this.f189679d;
        int iOrdinal = t6Var.f190185i.ordinal();
        if (iOrdinal == 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11288, 6);
            Context context = t6Var.f190178b;
            if (!com.tencent.mm.sdk.platformtools.w4.s(context)) {
                tw4.e1.x(context, is4.a.r(context, R.string.azn), "", is4.a.r(context, R.string.azi), null);
            } else if (com.tencent.mm.sdk.platformtools.w4.y(context)) {
                tw4.e1.j(t6Var.f190178b, R.string.azl, 0, R.string.azg, R.string.azf, new m6(t6Var), null);
            } else {
                tw4.e1.j(t6Var.f190178b, R.string.azk, 0, R.string.azg, R.string.azf, new l6(t6Var), null);
            }
        } else if (iOrdinal == 2) {
            t6Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQMailFooterHandler", "dz[cancelDownload]", null);
            ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
            com.tencent.mm.plugin.downloader.model.r0.i().t(t6Var.f190192p);
            t6Var.b();
        } else if (iOrdinal == 3) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11288, 7);
            t6Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQMailFooterHandler", "dz[installQQMail]", null);
            String str = t6Var.f190191o;
            ((m70.c) ((n70.y) bv4.n0.c(n70.y.class))).getClass();
            com.tencent.mm.pluginsdk.model.app.o1.d(t6Var.f190178b, str, null, false);
        } else if (iOrdinal == 4) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11288, 5);
            t6Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQMailFooterHandler", "dz[openQQMail]", null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQMailFooterHandler", "mQQMailScheme = %s", t6Var.f190193q);
            boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(t6Var.f190193q);
            Context context2 = t6Var.f190178b;
            if (zK0) {
                intent = context2.getPackageManager().getLaunchIntentForPackage("com.tencent.androidqqmail");
            } else {
                intent = new Intent();
                intent.setData(Uri.parse(t6Var.f190193q));
                intent.addFlags(268435456);
                intent.addFlags(32768);
                if (!com.tencent.mm.sdk.platformtools.x8.I0(context2, intent, false, false)) {
                    intent = context2.getPackageManager().getLaunchIntentForPackage("com.tencent.androidqqmail");
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQMailFooterHandler", "intent = %s", intent);
            iv4.a.a(new n6(t6Var, intent));
        } else if (iOrdinal == 5 && t6Var.f190187k) {
            t6.a(t6Var);
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/ChattingQQMailFooterHandler$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
