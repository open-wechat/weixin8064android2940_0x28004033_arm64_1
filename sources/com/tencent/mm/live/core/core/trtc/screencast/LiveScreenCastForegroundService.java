package com.tencent.mm.live.core.core.trtc.screencast;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.IBinder;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import di5.a;
import di5.l;
import fi0.c;
import fi0.d;
import fi0.e;
import fi0.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.y0;
import oh5.n;
import s3.j0;
import th0.q;
import zp2.v0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/live/core/core/trtc/screencast/LiveScreenCastForegroundService;", "Landroid/app/Service;", "<init>", "()V", "fi0/c", "plugin-core_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LiveScreenCastForegroundService extends Service {

    /* renamed from: g, reason: collision with root package name */
    public static final c f64562g = new c(null);

    /* renamed from: d, reason: collision with root package name */
    public h f64563d;

    /* renamed from: e, reason: collision with root package name */
    public q2 f64564e;

    /* renamed from: f, reason: collision with root package name */
    public final a f64565f = new d(this);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("FinderLiveScreenCastForegroundService", "#onCreate", null);
    }

    @Override // android.app.Service
    public void onDestroy() {
        l lVar;
        List list;
        super.onDestroy();
        m2.j("FinderLiveScreenCastForegroundService", "#onDestroy", null);
        q2 q2Var = this.f64564e;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        h hVar = this.f64563d;
        if (hVar != null && (list = hVar.f229453l) != null) {
            list.remove(this.f64565f);
        }
        h hVar2 = this.f64563d;
        if (hVar2 == null || (lVar = hVar2.f229455n) == null) {
            return;
        }
        lVar.invoke("LiveScreenCastForegroundService-onDestroy");
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) throws Resources.NotFoundException {
        Class<MMFragmentActivity> cls;
        Notification notificationC;
        o.g(intent, "intent");
        int intExtra = intent.getIntExtra("START_SERVICE_FROM_KEY", 0);
        int intExtra2 = intent.getIntExtra("NOTICE_LAUNCH_KEY", 0);
        m2.j("FinderLiveScreenCastForegroundService", "#onStartCommand Service onStartCommand() startFrom=" + intExtra + " launchTo=" + intExtra2, null);
        if (intExtra2 == 1) {
            v0 v0Var = v0.f446720a;
            cls = (Class) ((n) v0.f446724e).getValue();
        } else if (intExtra2 != 2) {
            cls = MMFragmentActivity.class;
        } else {
            v0 v0Var2 = v0.f446720a;
            cls = (Class) ((n) v0.f446725f).getValue();
        }
        Intent intent2 = new Intent(this, cls);
        intent2.setFlags(603979776);
        String string = getResources().getString(R.string.mtb);
        o.f(string, "getString(...)");
        String string2 = getResources().getString(R.string.mtc);
        o.f(string2, "getString(...)");
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 47, intent2, 201326592);
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        j0Var.f(string2);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Notification notification = j0Var.B;
        notification.when = jCurrentTimeMillis;
        j0Var.g(string);
        j0Var.f351597g = activity;
        notification.icon = R.drawable.c7v;
        j0Var.h(2, true);
        if (eo.h.a(16)) {
            notificationC = j0Var.c();
            o.f(notificationC, "build(...)");
        } else {
            notificationC = j0Var.c();
            o.f(notificationC, "build(...)");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(47, notificationC, 32);
        } else {
            startForeground(47, notificationC);
        }
        if (intExtra != 1) {
            return 2;
        }
        if (q.Q1 == null) {
            q.Q1 = new q(ci0.a.f23895a.a());
        }
        q qVar = q.Q1;
        o.d(qVar);
        h hVar = qVar.f221508v1;
        if (hVar == null) {
            m2.j("FinderLiveScreenCastForegroundService", "#onStartCommand communication is null", null);
            return 2;
        }
        this.f64564e = kotlinx.coroutines.l.d(y0.b(), null, null, new e(hVar, this, null), 3, null);
        return 2;
    }
}
