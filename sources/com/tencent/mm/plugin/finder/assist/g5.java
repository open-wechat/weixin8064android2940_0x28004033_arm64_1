package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class g5 {

    /* renamed from: a, reason: collision with root package name */
    public static final g5 f96697a = new g5();

    /* renamed from: b, reason: collision with root package name */
    public static com.tencent.mm.ui.widget.dialog.r3 f96698b;

    public void a(Context context, String appid, String feedId, String nonceId, String str) {
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOpenSdkApi", "openFeed context null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOpenSdkApi", "openFeed appid:" + appid + ", feedId:" + feedId + ", nonceId:" + nonceId + ", notGetRelatedList:" + str, null);
        boolean zB = kotlin.jvm.internal.o.b(str, "0");
        Intent intent = new Intent();
        intent.putExtra("from_user", nt0.w1.s());
        intent.putExtra("feed_encrypted_object_id", feedId);
        intent.putExtra("feed_object_nonceId", nonceId);
        intent.putExtra("key_need_related_list", zB);
        intent.putExtra("key_comment_scene", 39);
        intent.putExtra("key_reuqest_scene", 0);
        intent.putExtra("key_session_id", "");
        intent.putExtra("key_extra_info", "");
        String strRb = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(11, 8, 39, intent);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(appid)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21140, strRb, appid, feedId, "");
        }
        intent.putExtra("report_scene", 0);
        intent.putExtra("tab_type", 9);
        if (xp2.d.f425846a.b("entrance") != 0) {
            ((j0) bv4.n0.c(j0.class)).qh(context);
        } else {
            ((j0) bv4.n0.c(j0.class)).Je(context, intent, false);
            yo3.l.INSTANCE.b(540999685);
        }
    }

    public void b(Context context, String appid, String feedId, String nonceId) {
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOpenSdkApi", "openLive context null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOpenSdkApi", "openLive appid:" + appid + ", feedId:" + feedId + ", nonceId:" + nonceId, null);
        String strLc = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).lc(11, 8, 65);
        if (!com.tencent.mm.sdk.platformtools.x8.N0(new String[0])) {
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            Object[] objArr = new Object[4];
            objArr[0] = strLc == null ? "" : strLc;
            objArr[1] = appid;
            objArr[2] = "";
            objArr[3] = "";
            g0Var.c(21140, objArr);
        }
        yc2.p0 p0Var = (yc2.p0) ((y00.w0) bv4.n0.c(y00.w0.class));
        p0Var.getClass();
        p0Var.f434238z1 = appid;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).da(strLc);
        v52.p3.f378610a.j(null, "", feedId, b5.f96539a, nonceId, 0L, c5.f96582a, strLc, (12032 & 256) != 0 ? "" : appid, (12032 & 512) != 0 ? null : null, (12032 & 1024) != 0 ? 0L : 0L, (12032 & 2048) != 0 ? null : null, (12032 & 4096) != 0 ? null : null, (12032 & 8192) != 0 ? null : null);
    }

    public void c(Context context, String appid, String username) {
        kotlin.jvm.internal.o.g(appid, "appid");
        kotlin.jvm.internal.o.g(username, "username");
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOpenSdkApi", "openProfile context null", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderOpenSdkApi", "openProfile appid:" + appid + ", username:" + username, null);
        Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = f96698b;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        f96698b = null;
        if (context2 != null) {
            f96698b = tw4.e1.P(context2, context2.getString(R.string.ggc), context2.getString(R.string.f46576zq), true, true, f5.f96677d);
        }
        new g32.p3(username, 17, appid, 0, 0L, 24, null).j().K(new d5(appid, context));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(android.content.Context r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.assist.g5.d(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
