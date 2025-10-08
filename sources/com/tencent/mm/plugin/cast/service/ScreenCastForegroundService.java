package com.tencent.mm.plugin.cast.service;

import android.app.Service;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.IBinder;
import bv4.n0;
import cn1.m;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.plugin.cast.ui.ScreenCastActivity;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import eo.h;
import gd3.j;
import kn1.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import rd5.t0;
import rg0.j1;
import s3.w1;
import wm1.n;
import ym1.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/cast/service/ScreenCastForegroundService;", "Landroid/app/Service;", "<init>", "()V", "plugin-cast_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class ScreenCastForegroundService extends Service {
    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        if (!j1.b().m()) {
            stopSelf();
            return;
        }
        if (h.c(26)) {
            Intent intent = new Intent(this, (Class<?>) ScreenCastActivity.class);
            intent.setFlags(603979776);
            String string = getResources().getString(R.string.ibe);
            o.f(string, "getString(...)");
            w1.a(this, 47, c.a(intent, string, "", ""), Build.VERSION.SDK_INT >= 29 ? 32 : 0);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.ScreenCastForegroundService", "Service onDestroy", null);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) throws Resources.NotFoundException {
        o.g(intent, "intent");
        m2.j("MicroMsg.ScreenCastForegroundService", "Service onStartCommand() is called", null);
        if (!j1.b().m()) {
            m2.e("MicroMsg.ScreenCastForegroundService", "error called foreground service in startNotification process", null);
            stopSelf();
            return 2;
        }
        if (!j1.b().m()) {
            m2.e("MicroMsg.ScreenCastForegroundService", "error called screen cast foreground service in setNotification process", null);
            stopSelf();
            return 2;
        }
        Intent intent2 = new Intent(this, (Class<?>) ScreenCastActivity.class);
        intent2.setFlags(603979776);
        String string = getResources().getString(R.string.ibe);
        o.f(string, "getString(...)");
        ((x) ((ed3.h) ((j) n0.c(j.class))).f220517d).m(47, c.a(intent2, string, "", ""), false);
        if (n.f393561e == null) {
            n.f393561e = new cn1.o();
        }
        cn1.o oVar = n.f393561e;
        if (oVar != null) {
            oVar.f25405e = (Intent) intent.getParcelableExtra("data");
        }
        if (n.f393561e == null) {
            n.f393561e = new cn1.o();
        }
        cn1.o oVar2 = n.f393561e;
        if (oVar2 != null) {
            oVar2.f25404d = intent.getIntExtra("code", -1);
        }
        if (n.f393561e == null) {
            n.f393561e = new cn1.o();
        }
        cn1.o oVar3 = n.f393561e;
        if (oVar3 != null) {
            try {
                b bVar = oVar3.f25401a;
                if (bVar != null) {
                    oVar3.a(this, bVar);
                }
                m2.j("MicroMsg.CastReportHelper", "markStartScreenCastReport", null);
                g0.INSTANCE.B(1634L, 7L, 1L);
                ((t0) t0.f344539d).B(m.f25399d);
                oVar3.f25411k = true;
            } catch (Exception e16) {
                m2.o("MicroMsg.ScreenCastManager", "start foregound service failed cause " + e16 + " and stack is %s", e16.getStackTrace());
                l lVar = oVar3.f25419s;
                if (lVar != null) {
                    lVar.invoke(gn1.c.f254669i);
                }
            }
        }
        return 2;
    }
}
