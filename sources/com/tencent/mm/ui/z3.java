package com.tencent.mm.ui;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader.model.FileDownloadTaskInfo;

/* loaded from: classes7.dex */
public abstract class z3 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f199305a = "https://" + com.tencent.mm.sdk.platformtools.w9.a(R.string.fyv) + "/wework_admin/commdownload?from=conv%s";

    public static int a(Context context, String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return 0;
        }
        bu0.m mVarX0 = bu0.x2.Ia().x0(str);
        if ((mVarX0 == null || (mVarX0.field_userFlag & 2) == 0) ? false : true) {
            return (mVarX0.field_wwExposeTimes < mVarX0.field_wwMaxExposeTimes || com.tencent.mm.pluginsdk.model.app.k1.f(context, "com.tencent.wework")) ? 2 : 1;
        }
        return 0;
    }

    public static void b(Context context, String str, int i16) {
        Intent launchIntentForPackage;
        f(str, 1, i16);
        e(str, 2, i16);
        bu0.m mVarR0 = bu0.x2.Ia().R0(str);
        String str2 = null;
        if (4 == i16 || 3 == i16) {
            bu0.x2.Ia().getClass();
            if (bu0.q.f17916g == null) {
                bu0.q.f17916g = new wq4.wc();
            }
            String str3 = bu0.q.f17916g.f413283h;
            if (str3 != null && str3.length() > 0 && str3.toLowerCase().startsWith("http")) {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str3);
                oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
                return;
            }
            str2 = str3;
        }
        if (com.tencent.mm.pluginsdk.model.app.k1.f(context, "com.tencent.wework")) {
            f(str, 2, i16);
            PackageInfo packageInfoA = zc1.b.a(context, "com.tencent.wework");
            if (com.tencent.mm.sdk.platformtools.x8.K0(packageInfoA.versionName) || packageInfoA.versionName.compareTo("1.3.3") < 0) {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.tencent.wework");
            } else {
                launchIntentForPackage = new Intent();
                launchIntentForPackage.setAction("android.intent.action.VIEW");
                if ((i16 == 4 || 3 == i16) && str2 != null && str2.length() > 0) {
                    launchIntentForPackage.setData(Uri.parse(str2));
                } else {
                    launchIntentForPackage.setData(Uri.parse((i16 == 2 || i16 == 4 || i16 == 6) ? "wxwork://createconversation" : "wxwork://conversationlist"));
                }
            }
            iv4.a.a(new y3(context, launchIntentForPackage));
            return;
        }
        if (mVarR0.field_use_preset_banner_tips) {
            tw4.e1.j(context, R.string.c1q, 0, R.string.c1p, R.string.f46319sg, new v3(context, str, i16), null);
            return;
        }
        if (!mVarR0.field_show_confirm) {
            c(context, str, i16);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
        r1Var.j(context.getString(R.string.f46319sg));
        r1Var.m(R.string.c1p);
        bu0.q qVarIa = bu0.x2.Ia();
        bu0.x2.Ia();
        String strG0 = qVarIa.G0(1);
        if (strG0 == null) {
            r1Var.g(context.getString(R.string.c1q));
        } else {
            r1Var.g(strG0);
        }
        r1Var.c(new w3(), new x3(context, str, i16));
        r1Var.o();
    }

    public static void c(Context context, String str, int i16) {
        f(str, 3, i16);
        e(str, 3, i16);
        Object[] objArr = new Object[1];
        objArr[0] = com.tencent.mm.sdk.platformtools.x8.K0(bu0.x2.Ka().m1(str)) ? "off" : "on";
        String str2 = String.format(f199305a, objArr);
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        FileDownloadTaskInfo fileDownloadTaskInfoR = com.tencent.mm.plugin.downloader.model.r0.i().r(str2);
        if (fileDownloadTaskInfoR != null && fileDownloadTaskInfoR.f91602f == 3 && com.tencent.mm.vfs.w6.k(fileDownloadTaskInfoR.f91603g)) {
            com.tencent.mm.vfs.w6.h(fileDownloadTaskInfoR.f91603g);
        }
        zi4.f fVar = new zi4.f(context);
        fVar.f445103b = "mmdownloadapp_P1JsSxoAvEuC7tny5Q";
        ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
    }

    public static void d(Context context, String str) {
        bu0.q qVarIa;
        bu0.m mVarR0;
        int i16;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.pluginsdk.model.app.k1.f(context, "com.tencent.wework") || (i16 = (mVarR0 = (qVarIa = bu0.x2.Ia()).R0(str)).field_wwExposeTimes) >= mVarR0.field_wwMaxExposeTimes) {
            return;
        }
        mVarR0.field_wwExposeTimes = i16 + 1;
        qVarIa.d1(mVarR0);
    }

    public static void e(String str, int i16, int i17) {
        vj.o oVarG1 = bu0.x2.Ka().g1(str);
        if (i17 == 3) {
            i17 = 2;
        }
        int i18 = i17 != 4 ? i17 : 3;
        if (oVarG1.O0()) {
            str = oVarG1.G0();
        }
        bu0.m mVarX0 = bu0.x2.Ia().x0(str);
        rg0.j1.n().f345592b.g(new bu0.o2(mVarX0, 1, i16, i18, 0, new Object()));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15162, Long.valueOf(mVarX0.field_wwCorpId), Long.valueOf(mVarX0.field_wwUserVid), Integer.valueOf(mVarX0.field_chatOpen ? 1 : 0), Integer.valueOf(mVarX0.field_wwUnreadCnt), Integer.valueOf(mVarX0.field_show_confirm ? 1 : 0), Integer.valueOf(mVarX0.field_userType), Integer.valueOf(i16), Integer.valueOf(i18));
    }

    public static int f(String str, int i16, int i17) {
        vj.o oVarG1 = bu0.x2.Ka().g1(str);
        if (oVarG1.O0()) {
            str = oVarG1.G0();
        }
        bu0.m mVarX0 = bu0.x2.Ia().x0(str);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13656, Integer.valueOf(mVarX0 != null ? mVarX0.field_qyUin : 0), Integer.valueOf(mVarX0 != null ? mVarX0.field_userUin : 0), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(mVarX0 != null ? mVarX0.field_wwCorpId : 0L), Long.valueOf(mVarX0 != null ? mVarX0.field_wwUserVid : 0L));
        return i17;
    }
}
