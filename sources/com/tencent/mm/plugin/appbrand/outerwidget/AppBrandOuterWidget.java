package com.tencent.mm.plugin.appbrand.outerwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.widget.RemoteViews;
import bb1.a;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.AppBrandWidgetReportStruct;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.app.k0;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.w2;
import com.tencent.mm.plugin.appbrand.appusage.x5;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.outerwidget.entry.WidgetEntryActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo.g0;
import ht4.o0;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;
import wt0.d0;
import ya1.b;
import ya1.c;
import ya1.d;
import ya1.l;
import ya1.m;
import ya1.o;

/* loaded from: classes8.dex */
public class AppBrandOuterWidget extends AppWidgetProvider {

    /* renamed from: a */
    public static final o0 f81251a = new b();

    public static void a(RemoteViews remoteViews, int i16, String str, int i17) {
        Context context = a3.f181960a;
        Intent intent = new Intent(context, (Class<?>) WidgetEntryActivity.class);
        intent.putExtra("extra_action", str);
        intent.addFlags(67108864);
        remoteViews.setOnClickPendingIntent(i16, PendingIntent.getActivity(context, i17, intent, g0.a(134217728)));
    }

    public static void b() {
        m2.j("MicroMsg.AppBrandOuterWidget", "onLogout", null);
        Context context = a3.f181960a;
        AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.hq);
        remoteViews.setTextViewText(R.id.pm7, a3.j(R.string.a3a));
        remoteViews.setTextViewText(R.id.pm6, a3.j(R.string.a3_));
        a(remoteViews, R.id.pm6, "action_go_to_login", 4);
        appWidgetManager.updateAppWidget(appWidgetManager.getAppWidgetIds(new ComponentName(context, (Class<?>) AppBrandOuterWidget.class)), remoteViews);
        w2 w2Var = (w2) h9.Ma(w2.class);
        if (w2Var != null) {
            w2Var.remove(f81251a);
        }
    }

    public static void c(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        for (int i16 : iArr) {
            if (!j1.a()) {
                m2.j("MicroMsg.AppBrandOuterWidget", "refreshLayout, login", null);
                RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.hq);
                remoteViews.setTextViewText(R.id.pm7, a3.j(R.string.a3a));
                remoteViews.setTextViewText(R.id.pm6, a3.j(R.string.a3_));
                a(remoteViews, R.id.pm6, "action_go_to_login", 1);
                appWidgetManager.updateAppWidget(i16, remoteViews);
            } else if (k0.f70805a.a().getBoolean("check_authorization_key", false)) {
                m2.j("MicroMsg.AppBrandOuterWidget", "refreshLayout, items", null);
                d(new c());
            } else {
                m2.j("MicroMsg.AppBrandOuterWidget", "refreshLayout, authorize", null);
                RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), R.layout.hq);
                remoteViews2.setTextViewText(R.id.pm7, a3.j(R.string.a39));
                remoteViews2.setTextViewText(R.id.pm6, a3.j(R.string.a38));
                a(remoteViews2, R.id.pm6, "action_authorize", 2);
                appWidgetManager.updateAppWidget(i16, remoteViews2);
            }
        }
    }

    public static void d(l lVar) throws NoSuchAlgorithmException {
        String str;
        o oVar = o.f433386c;
        y5 y5Var = (y5) n0.c(y5.class);
        if (y5Var != null) {
            List listNg = y5Var.Ng(Integer.MAX_VALUE, x5.DESC);
            bb1.b bVar = (bb1.b) h9.Ma(bb1.b.class);
            if (listNg == null || bVar == null) {
                oVar.f433387a = null;
            } else {
                ArrayList arrayList = new ArrayList();
                bVar.x0();
                for (int i16 = 0; i16 < listNg.size() && i16 < 4; i16++) {
                    LocalUsageInfo localUsageInfo = (LocalUsageInfo) listNg.get(i16);
                    byte[] bytes = (localUsageInfo.f71954d + "," + j1.b().h() + "," + localUsageInfo.f71955e).getBytes();
                    try {
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        messageDigest.update(bytes);
                        str = String.format("%064x", new BigInteger(1, messageDigest.digest()));
                    } catch (NoSuchAlgorithmException unused) {
                        str = "";
                    }
                    String str2 = str;
                    String str3 = localUsageInfo.f71954d;
                    String str4 = localUsageInfo.f71955e;
                    int i17 = localUsageInfo.f71956f;
                    int i18 = localUsageInfo.f71957g;
                    String str5 = localUsageInfo.f71958h;
                    String str6 = localUsageInfo.f71961n;
                    m mVar = new m(str2, str3, str4, i17, i18, str5, str6);
                    bb1.b bVar2 = (bb1.b) h9.Ma(bb1.b.class);
                    if (bVar2 != null && !x8.K0(str2)) {
                        a aVar = new a();
                        aVar.field_token = str2;
                        boolean z16 = bVar2.get(aVar, new String[0]);
                        aVar.field_username = str3;
                        aVar.field_appid = str4;
                        aVar.field_appVersion = i18;
                        aVar.field_versionType = i17;
                        aVar.field_iconUrl = str6;
                        aVar.field_nickname = str5;
                        if (z16) {
                            bVar2.update(aVar, new String[0]);
                        } else {
                            bVar2.insert(aVar);
                        }
                    }
                    arrayList.add(mVar);
                }
                oVar.f433387a = arrayList;
            }
        }
        List list = oVar.f433387a;
        if (list == null || list.size() == 0) {
            lVar.a();
            return;
        }
        m2.j("MicroMsg.AppBrandOuterWidget", "updateAppInfo, size:%d", Integer.valueOf(oVar.f433387a.size()));
        int size = oVar.f433387a.size();
        Bitmap[] bitmapArr = new Bitmap[size];
        for (int i19 = 0; i19 < size; i19++) {
            d0.f417016a.m(new d(bitmapArr, i19, lVar), ((m) oVar.f433387a.get(i19)).f433384c, ki1.a.f289686d);
        }
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onDisabled(Context context) {
        List listNg;
        super.onDisabled(context);
        m2.j("MicroMsg.AppBrandOuterWidget", "onDisabled", null);
        w2 w2Var = (w2) h9.Ma(w2.class);
        if (w2Var != null) {
            w2Var.remove(f81251a);
        }
        y5 y5Var = (y5) n0.c(y5.class);
        int size = (y5Var == null || (listNg = y5Var.Ng(Integer.MAX_VALUE, x5.DESC)) == null) ? -1 : listNg.size();
        AppBrandWidgetReportStruct appBrandWidgetReportStruct = new AppBrandWidgetReportStruct();
        appBrandWidgetReportStruct.f52569d = 1001L;
        appBrandWidgetReportStruct.f52570e = 3;
        appBrandWidgetReportStruct.f52571f = size;
        appBrandWidgetReportStruct.k();
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onEnabled(Context context) {
        List listNg;
        super.onEnabled(context);
        m2.j("MicroMsg.AppBrandOuterWidget", "onEnabled", null);
        w2 w2Var = (w2) h9.Ma(w2.class);
        if (w2Var != null) {
            w2Var.add(ee5.b.a("AppBrandWidgetUpdateCollectionList"), f81251a);
        }
        y5 y5Var = (y5) n0.c(y5.class);
        int size = (y5Var == null || (listNg = y5Var.Ng(Integer.MAX_VALUE, x5.DESC)) == null) ? -1 : listNg.size();
        AppBrandWidgetReportStruct appBrandWidgetReportStruct = new AppBrandWidgetReportStruct();
        appBrandWidgetReportStruct.f52569d = 1001L;
        appBrandWidgetReportStruct.f52570e = 1;
        appBrandWidgetReportStruct.f52571f = size;
        appBrandWidgetReportStruct.k();
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        m2.j("MicroMsg.AppBrandOuterWidget", "onReceive action: %s", intent.getAction());
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onRestored(Context context, int[] iArr, int[] iArr2) {
        super.onRestored(context, iArr, iArr2);
        m2.j("MicroMsg.AppBrandOuterWidget", "onRestored", null);
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] iArr) {
        super.onUpdate(context, appWidgetManager, iArr);
        m2.j("MicroMsg.AppBrandOuterWidget", "onUpdate", null);
        c(context, appWidgetManager, iArr);
    }
}
