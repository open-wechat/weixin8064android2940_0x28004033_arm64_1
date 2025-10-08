package com.tencent.mm.booter.notification;

import android.database.Cursor;
import android.os.SystemClock;
import bu0.x2;
import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.y2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public static final v f60607a = new v();

    public final void a() {
        if (j1.a()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("BizServiceMuteWhitelist");
            kotlin.jvm.internal.o.f(strD, "getValue(...)");
            mh0.g.f304931a.h("MXM_DynaCfg_BizServiceMuteWhitelist", strD);
            String strU = j1.u().d().u(2, "");
            kotlin.jvm.internal.o.f(strU, "getString(...)");
            mh0.g.f304931a.h("USERINFO_USERNAME", strU);
            mh0.g.f304931a.g("USERINFO_EXT_STATUS2_LONG_SYNC", j1.u().d().t(y2.USERINFO_EXT_STATUS2_LONG_SYNC, 0L));
            mh0.g.f304931a.i("USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC", j1.u().d().o(y2.USERINFO_SERVICE_NOTIFY_MESSAGE_NOTICE_BOOLEAN_SYNC, true));
            mh0.g.f304931a.i("USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC", j1.u().d().o(y2.USERINFO_WXA_CUSTOM_SESSION_MESSAGE_NOTICE_BOOLEAN_SYNC, true));
            mh0.g.f304931a.g("USERINFO_SETTING_NOTIFICATION_BANNER_TYPE_NEW_INT_SYNC", j1.u().d().t(y2.USERINFO_SETTING_NOTIFICATION_BANNER_TYPE_NEW_INT_SYNC, 0L));
            m2.j("MicroMsg.LightPushNotificationSync", "refreshConfigData duration = " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
        }
    }

    public final void b() {
        String str;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        o3 o3VarFa = ((u1) ((i3) j1.s(i3.class))).fa();
        o3VarFa.getClass();
        ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
        int i16 = 0;
        Cursor cursorA = ((xu4.a0) o3VarFa.f183662d).a("select username,verifyFlag,type,lvbuff from rcontact where (type & 1 != 0) or (type & 2 != 0)", null, 0);
        cursorA.moveToFirst();
        while (cursorA.moveToNext()) {
            d3 d3Var = new d3();
            d3Var.convertFrom(cursorA);
            if (!d3Var.o2() || (str = x2.Ka().g1(d3Var.h1()).field_enterpriseFather) == null) {
                str = "";
            }
            String str2 = str;
            mh0.g gVar = mh0.g.f304931a;
            String strH1 = d3Var.h1();
            kotlin.jvm.internal.o.f(strH1, "getUsername(...)");
            gVar.j(strH1, new mh0.a(d3Var.l1(), d3Var.getType(), d3Var.f248408q1, d3Var.T, str2));
            i16++;
        }
        cursorA.close();
        m2.j("MicroMsg.LightPushNotificationSync", "refreshContactData count = " + i16 + ", duration = " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }

    public final void c() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ArrayList<yr2.j> arrayListFa = ((xr2.l0) n0.c(xr2.l0.class)).fa();
        for (yr2.j jVar : arrayListFa) {
            mh0.g gVar = mh0.g.f304931a;
            String field_ForcePushId = jVar.field_ForcePushId;
            kotlin.jvm.internal.o.f(field_ForcePushId, "field_ForcePushId");
            String field_ForcePushId2 = jVar.field_ForcePushId;
            kotlin.jvm.internal.o.f(field_ForcePushId2, "field_ForcePushId");
            gVar.k(field_ForcePushId, new mh0.b(field_ForcePushId2, jVar.field_CreateTime, jVar.field_ExpiredTime, jVar.field_Status, jVar.field_Type));
        }
        m2.j("MicroMsg.LightPushNotificationSync", "refreshForceNotifyData count = " + arrayListFa.size() + ", duration = " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }
}
