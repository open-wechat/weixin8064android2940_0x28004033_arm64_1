package com.tencent.mm.plugin.voip.widget;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.VoipErrorReportStruct;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import eo.g0;
import java.util.concurrent.atomic.AtomicReference;
import nd4.b0;
import nd4.p0;
import nt0.x1;
import p53.u0;
import rg0.j1;
import s3.j0;
import s3.w1;
import ti1.q0;
import vd4.n1;
import vd4.p1;
import vr.v1;

/* loaded from: classes13.dex */
public class VoipForegroundService extends Service {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f167066g = 0;

    /* renamed from: d, reason: collision with root package name */
    public boolean f167067d = false;

    /* renamed from: e, reason: collision with root package name */
    public boolean f167068e = false;

    /* renamed from: f, reason: collision with root package name */
    public e4 f167069f;

    public VoipForegroundService() {
        e4 e4Var = new e4("check-voip-alive", new d4() { // from class: com.tencent.mm.plugin.voip.widget.VoipForegroundService$$a
            @Override // com.tencent.mm.sdk.platformtools.d4
            public final boolean onTimerExpired() {
                int i16 = VoipForegroundService.f167066g;
                VoipForegroundService voipForegroundService = this.f167070d;
                voipForegroundService.getClass();
                if (!yc4.v.fa().f166578e && !voipForegroundService.f167067d) {
                    ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(40);
                    VoipErrorReportStruct voipErrorReportStruct = new VoipErrorReportStruct();
                    voipErrorReportStruct.f58832d = 1;
                    voipErrorReportStruct.o();
                    voipErrorReportStruct.k();
                    voipForegroundService.stopSelf();
                }
                return true;
            }
        }, true);
        this.f167069f = e4Var;
        e4Var.c(10000L, 10000L);
        this.f167069f.setLogging(false);
    }

    public final void a(Context context, Intent intent, String str, String str2, boolean z16) {
        PendingIntent activity = PendingIntent.getActivity(a3.f181960a, 40, intent, g0.a(134217728));
        j0 j0Var = new j0(a3.f181960a, "reminder_channel_id");
        j0Var.m(str);
        j0Var.B.when = System.currentTimeMillis();
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        j0Var.g(x1.c(str2));
        j0Var.f(str);
        j0Var.B.icon = R.drawable.c7v;
        j0Var.f351597g = activity;
        j0Var.h(2, true);
        Notification notificationB = p0.b(j0Var);
        ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).m(40, notificationB, false);
        if (z16) {
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            if (!pp4.u.h(a3.f181960a, "android.permission.CAMERA", "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        if (!z16) {
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            if (!pp4.u.h(a3.f181960a, "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        if (a3.p()) {
            m2.j("MicroMsg.VoipForegroundService", "current mmprocess is exits", null);
        }
        try {
            try {
                if (eo.h.c(30)) {
                    w1.a(this, 40, notificationB, z16 ? 192 : 128);
                } else {
                    w1.a(this, 40, notificationB, 0);
                }
            } catch (SecurityException e16) {
                m2.e("MicroMsg.VoipForegroundService", "startForeground denied: %s", e16.toString());
                if (n0.c(s95.m.class) != null) {
                    ((s95.m) n0.c(s95.m.class)).Wb();
                }
                if (n0.c(s95.o.class) != null) {
                    ((s95.o) n0.c(s95.o.class)).zd(false);
                }
            }
        } finally {
            if (n0.c(s95.m.class) != null) {
                ((s95.m) n0.c(s95.m.class)).Wb();
            }
            if (n0.c(s95.o.class) != null) {
                ((s95.o) n0.c(s95.o.class)).zd(true);
            }
            ((s95.o) n0.c(s95.o.class)).u2(2093L, 30L, 1L);
        }
    }

    public final void b(Context context, Intent intent, String str, String str2, boolean z16) {
        PendingIntent activity = PendingIntent.getActivity(context, 40, intent, g0.a(134217728));
        j0 j0Var = new j0(context, "reminder_channel_id");
        j0Var.m(str);
        j0Var.B.when = System.currentTimeMillis();
        ((o53.a) ((u0) n0.c(u0.class))).getClass();
        j0Var.g(x1.c(str2));
        j0Var.f(str);
        j0Var.B.icon = R.drawable.c7v;
        j0Var.f351597g = activity;
        j0Var.h(2, true);
        Notification notificationB = p0.b(j0Var);
        ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).m(40, notificationB, false);
        if (z16) {
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            if (!pp4.u.h(a3.f181960a, "android.permission.CAMERA", "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        if (!z16) {
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            if (!pp4.u.h(a3.f181960a, "android.permission.RECORD_AUDIO")) {
                return;
            }
        }
        if (a3.p()) {
            m2.j("MicroMsg.VoipForegroundService", "current mmprocess is exits", null);
        }
        try {
            if (eo.h.c(30)) {
                w1.a(this, 40, notificationB, z16 ? 192 : 128);
            } else {
                w1.a(this, 40, notificationB, 0);
            }
        } catch (SecurityException e16) {
            m2.e("MicroMsg.VoipForegroundService", "startForeground denied: %s", e16.toString());
            yc4.v.fa().f166591r = false;
            if (n0.c(s95.m.class) != null) {
                ((s95.m) n0.c(s95.m.class)).Wb();
            }
            ((s95.o) n0.c(s95.o.class)).u2(2093L, 30L, 1L);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        m2.j("MicroMsg.VoipForegroundService", "onBind", null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e1  */
    @Override // android.app.Service
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 252
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.widget.VoipForegroundService.onCreate():void");
    }

    @Override // android.app.Service
    public void onDestroy() {
        this.f167068e = true;
        ((x) ((ed3.h) ((gd3.j) n0.c(gd3.j.class))).f220517d).f(40);
        m2.j("MicroMsg.VoipForegroundService", "VoipForegroundService onDestroy", null);
        try {
            stopForeground(true);
        } catch (Exception e16) {
            m2.e("MicroMsg.VoipForegroundService", "onDestroy happened error %s", e16);
        }
        super.onDestroy();
        this.f167069f.d();
        this.f167069f.quitSafely();
        this.f167069f = null;
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m2.j("MicroMsg.VoipForegroundService", "onRebind", null);
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        String str;
        boolean z16;
        if (intent == null) {
            m2.s("MicroMsg.VoipForegroundService", "null intent", null);
            return 2;
        }
        this.f167067d = intent.getBooleanExtra("is_ilink_voip", false);
        j1.i();
        if (!j1.b().m()) {
            m2.e("MicroMsg.VoipForegroundService", "error called voip foreground service in onStartCommand process", null);
            stopSelf();
            return 2;
        }
        if (!eo.h.c(26)) {
            return 3;
        }
        m2.j("MicroMsg.VoipForegroundService", "foreground service is on bind ", null);
        if (this.f167067d) {
            m2.j("MicroMsg.VoipForegroundService", "setILinkNotificationBind: ", null);
            j1.i();
            if (!j1.b().m()) {
                m2.e("MicroMsg.VoipForegroundService", "error called voip foreground service in setNotification process cause not account init", null);
                stopSelf();
                return 3;
            }
            if (n0.c(s95.o.class) == null || !((s95.o) n0.c(s95.o.class)).E8()) {
                if (n0.c(s95.m.class) == null || !((s95.m) n0.c(s95.m.class)).a1()) {
                    m2.e("MicroMsg.VoipForegroundService", "error called voip foreground service in setNotification process cause not in ilink talking", null);
                    stopSelf();
                    return 3;
                }
            } else if (n0.c(s95.o.class) == null && !((s95.o) n0.c(s95.o.class)).Kc()) {
                m2.e("MicroMsg.VoipForegroundService", "error called voip foreground service in setNotification process cause not in ilink talking", null);
                stopSelf();
                return 3;
            }
            final String string = !intent.getBooleanExtra("Voip_VideoCall", false) ? intent.getStringExtra("mTickerText") == null ? a3.f181960a.getString(R.string.kdm) : intent.getStringExtra("mTickerText") : a3.f181960a.getString(R.string.kdf);
            final String stringExtra = intent.getStringExtra("Voip_User");
            final boolean booleanExtra = intent.getBooleanExtra("Voip_VideoCall", false);
            boolean booleanExtra2 = intent.getBooleanExtra("Voip_CallInMulti", false);
            if (n0.c(s95.o.class) == null || !((s95.o) n0.c(s95.o.class)).E8()) {
                ((s95.m) n0.c(s95.m.class)).cg(getApplicationContext(), stringExtra, booleanExtra, booleanExtra2, new di5.l() { // from class: com.tencent.mm.plugin.voip.widget.VoipForegroundService$$d
                    @Override // di5.l
                    public final Object invoke(Object obj) {
                        VoipForegroundService voipForegroundService = this.f167080d;
                        String str2 = string;
                        String str3 = stringExtra;
                        boolean z17 = booleanExtra;
                        Intent intent2 = (Intent) obj;
                        int i18 = VoipForegroundService.f167066g;
                        if (intent2 != null) {
                            voipForegroundService.a(a3.f181960a, intent2, str2, str3, z17);
                        } else {
                            voipForegroundService.getClass();
                            m2.e("MicroMsg.VoipForegroundService", "flutter engine is not alive ", null);
                        }
                        return null;
                    }
                });
                return 3;
            }
            ((s95.o) n0.c(s95.o.class)).d2(getApplicationContext(), new di5.l() { // from class: com.tencent.mm.plugin.voip.widget.VoipForegroundService$$c
                @Override // di5.l
                public final Object invoke(Object obj) {
                    VoipForegroundService voipForegroundService = this.f167076d;
                    String str2 = string;
                    String str3 = stringExtra;
                    boolean z17 = booleanExtra;
                    Intent intent2 = (Intent) obj;
                    int i18 = VoipForegroundService.f167066g;
                    if (intent2 != null) {
                        voipForegroundService.a(a3.f181960a, intent2, str2, str3, z17);
                    } else {
                        voipForegroundService.getClass();
                        m2.e("MicroMsg.VoipForegroundService", "flutter engine is not alive ", null);
                    }
                    return null;
                }
            });
            return 3;
        }
        m2.j("MicroMsg.VoipForegroundService", "setNotificationBind", null);
        m2.j("MicroMsg.VoipForegroundService", "voip notification type is 40", null);
        j1.i();
        if (j1.b().m()) {
            if (intent.getBooleanExtra("Voip_Call_From_Push", false)) {
                long longExtra = intent.getLongExtra("Voip_CallRoomKey", 0L);
                if (longExtra > 0) {
                    q0 q0Var = (q0) ((co4.q) n0.c(co4.q.class));
                    q0Var.getClass();
                    str = "Voip_Call_From_Push";
                    long j16 = q0Var.fa().getLong("voip-handle-" + longExtra, 0L);
                    if (j16 > 0) {
                        m2.e("MicroMsg.VoipForegroundService", "skip: " + longExtra + ", handled at " + j16, null);
                        z16 = true;
                    }
                } else {
                    str = "Voip_Call_From_Push";
                }
                z16 = false;
            } else {
                str = "Voip_Call_From_Push";
                if (n0.c(or2.e.class) == null || !b0.f310387d) {
                    m2.e("MicroMsg.VoipForegroundService", "error called voip foreground service in setNotification process", null);
                    z16 = true;
                }
                z16 = false;
            }
            if (z16) {
                stopSelf();
            } else {
                final Context applicationContext = getApplicationContext();
                intent.setFlags(268435456);
                intent.putExtra("Voip_Call_From", 2);
                final String stringExtra2 = intent.getStringExtra("Voip_User");
                final boolean booleanExtra3 = intent.getBooleanExtra("Voip_VideoCall", false);
                final AtomicReference atomicReference = new AtomicReference(applicationContext.getString(booleanExtra3 ? R.string.kdf : R.string.kdm));
                if (intent.getBooleanExtra(str, false)) {
                    try {
                        b(applicationContext, ((ur.d) ((v1) n0.c(v1.class))).f375172d.b(this), (String) atomicReference.get(), stringExtra2, booleanExtra3);
                    } catch (Throwable th6) {
                        m2.e("MicroMsg.VoipForegroundService", "showNotification with launching intent err: " + th6.getMessage(), null);
                    }
                } else {
                    if (b0.f310392i ? yc4.v.fa().f166576c : true) {
                        ((or2.e) n0.c(or2.e.class)).b4(applicationContext, stringExtra2, booleanExtra3, new di5.l() { // from class: com.tencent.mm.plugin.voip.widget.VoipForegroundService$$b
                            @Override // di5.l
                            public final Object invoke(Object obj) {
                                Context context = applicationContext;
                                String str2 = stringExtra2;
                                boolean z17 = booleanExtra3;
                                Intent intent2 = (Intent) obj;
                                int i18 = VoipForegroundService.f167066g;
                                VoipForegroundService voipForegroundService = this.f167071d;
                                voipForegroundService.getClass();
                                String stringExtra3 = intent2.getStringExtra("mTickerText");
                                AtomicReference atomicReference2 = atomicReference;
                                if (stringExtra3 != null) {
                                    atomicReference2.set(intent2.getStringExtra("mTickerText"));
                                }
                                if (voipForegroundService.f167068e) {
                                    m2.j("MicroMsg.VoipForegroundService", "current service not exist,break create notification", null);
                                } else {
                                    voipForegroundService.b(context, intent2, (String) atomicReference2.get(), str2, z17);
                                    if (!b0.f310395l && b0.f310386c && z17 && yc4.v.fa().E != null) {
                                        p1 p1Var = yc4.v.fa().E;
                                        p1Var.getClass();
                                        hd4.c cVarL = yc4.v.fa().l("CAMERA");
                                        if (cVarL != null) {
                                            cVarL.b(new n1(p1Var));
                                        }
                                    }
                                }
                                return null;
                            }
                        });
                    } else {
                        b(applicationContext, intent, (String) atomicReference.get(), stringExtra2, booleanExtra3);
                    }
                }
            }
        } else {
            m2.e("MicroMsg.VoipForegroundService", "error called voip foreground service in setNotification process", null);
            stopSelf();
        }
        ((kb0.p) ((lb0.m) n0.c(lb0.m.class))).aa();
        return 3;
    }
}
