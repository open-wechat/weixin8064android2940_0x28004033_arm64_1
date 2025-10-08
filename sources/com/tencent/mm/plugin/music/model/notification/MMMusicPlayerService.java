package com.tencent.mm.plugin.music.model.notification;

import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import ca3.t;
import ca3.z;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.music.player.base.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tav.core.AssetExtension;
import da3.b1;
import da3.c1;
import da3.e1;

/* loaded from: classes9.dex */
public class MMMusicPlayerService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public e f141814d;

    /* renamed from: e, reason: collision with root package name */
    public final Runnable f141815e = new h(this);

    public void a(ia3.a aVar) {
        m2.j("MicroMsg.Music.MMMusicPlayerService", "pause", null);
        if (aVar == null) {
            m2.e("MicroMsg.Music.MMMusicPlayerService", "music is null, return", null);
            return;
        }
        x3.l(this.f141815e);
        e eVar = this.f141814d;
        if (!eVar.f141822a) {
            m2.e("MicroMsg.Music.MMMusicNotification", "MMMusicNotification not init, pause err", null);
        } else {
            if (eVar.f141824c == null) {
                m2.e("MicroMsg.Music.MMMusicNotification", "mmMusicPlayerService is null, return", null);
                return;
            }
            m2.j("MicroMsg.Music.MMMusicNotification", "pause", null);
            x3.l(eVar.f141827f);
            eVar.f141825d.notify(291, eVar.a(eVar.f141824c, aVar, false));
        }
    }

    public void b(ia3.a aVar) {
        m2.j("MicroMsg.Music.MMMusicPlayerService", AssetExtension.SCENE_PLAY, null);
        if (aVar == null) {
            m2.e("MicroMsg.Music.MMMusicPlayerService", "music is null, return", null);
            return;
        }
        x3.l(this.f141815e);
        e eVar = this.f141814d;
        if (!eVar.f141822a) {
            m2.e("MicroMsg.Music.MMMusicNotification", "MMMusicNotification not init, play err", null);
            return;
        }
        if (eVar.f141824c == null) {
            m2.e("MicroMsg.Music.MMMusicNotification", "mmMusicPlayerService is null, return", null);
            return;
        }
        m2.j("MicroMsg.Music.MMMusicNotification", AssetExtension.SCENE_PLAY, null);
        x3.l(eVar.f141827f);
        try {
            MMMusicPlayerService mMMusicPlayerService = eVar.f141824c;
            mMMusicPlayerService.startForeground(291, eVar.a(mMMusicPlayerService, aVar, true));
        } catch (Exception e16) {
            m2.n("MicroMsg.Music.MMMusicNotification", e16, "", new Object[0]);
        }
    }

    public void c() {
        m2.j("MicroMsg.Music.MMMusicPlayerService", "initNotification", null);
        ca3.i iVar = (ca3.i) ka3.b.c(ca3.i.class);
        if (iVar == null) {
            m2.e("MicroMsg.Music.MMMusicPlayerService", "initNotification logic music is null, return", null);
            return;
        }
        ia3.a aVarZ = ((z) iVar).z();
        if (aVarZ == null) {
            m2.e("MicroMsg.Music.MMMusicPlayerService", "initNotification music is null, return", null);
            return;
        }
        if (!x8.K0(aVarZ.field_protocol)) {
            m2.e("MicroMsg.Music.MMMusicPlayerService", "exoplayer play audio, ingore", null);
            return;
        }
        l lVarA = t.g().a();
        if (lVarA == null) {
            m2.e("MicroMsg.Music.MMMusicPlayerService", "musicPlayer is null, return", null);
        } else if (lVarA.i()) {
            b(aVarZ);
        } else if (lVarA.h()) {
            a(aVarZ);
        }
    }

    public void d() {
        m2.j("MicroMsg.Music.MMMusicPlayerService", "stop", null);
        e eVar = this.f141814d;
        if (!eVar.f141822a) {
            m2.e("MicroMsg.Music.MMMusicNotification", "MMMusicNotification not init, close err", null);
        } else if (eVar.f141824c == null) {
            m2.e("MicroMsg.Music.MMMusicNotification", "mmMusicPlayerService is null, return", null);
        } else {
            m2.j("MicroMsg.Music.MMMusicNotification", "close", null);
            Runnable runnable = eVar.f141827f;
            x3.l(runnable);
            x3.i(runnable, 1000L);
        }
        Runnable runnable2 = this.f141815e;
        x3.l(runnable2);
        x3.i(runnable2, 60000L);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new i(this);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m2.j("MicroMsg.Music.MMMusicPlayerService", "onCreate", null);
        m2.j("MicroMsg.Music.MMMusicPlayerService", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        e eVar = new e();
        this.f141814d = eVar;
        m2.j("MicroMsg.Music.MMMusicNotification", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
        eVar.f141824c = this;
        eVar.f141825d = (NotificationManager) getSystemService("notification");
        eVar.f141828g = new b(eVar);
        c cVar = new c(eVar);
        eVar.f141826e = cVar;
        b1.f209430b.f209440o.add(cVar);
        IntentFilter intentFilter = new IntentFilter("com.tencent.mm.Intent.ACTION_MMMUSIC_NOTIFICATION_CLICK");
        if (eo.h.a(33)) {
            registerReceiver(eVar.f141828g, intentFilter);
        } else {
            registerReceiver(eVar.f141828g, intentFilter, 2);
        }
        eVar.f141822a = true;
        c();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.Music.MMMusicPlayerService", "onDestroy", null);
        e eVar = this.f141814d;
        eVar.getClass();
        m2.j("MicroMsg.Music.MMMusicNotification", "uninit", null);
        eVar.f141824c.unregisterReceiver(eVar.f141828g);
        e1 e1Var = b1.f209430b;
        c1 c1Var = eVar.f141826e;
        if (c1Var != null) {
            e1Var.f209440o.remove(c1Var);
        } else {
            e1Var.getClass();
        }
        eVar.f141828g = null;
        eVar.f141824c = null;
        eVar.f141825d = null;
        eVar.f141822a = false;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        return 2;
    }
}
