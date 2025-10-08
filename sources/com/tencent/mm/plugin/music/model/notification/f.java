package com.tencent.mm.plugin.music.model.notification;

import android.content.ComponentName;
import android.content.Intent;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import gu4.q;

/* loaded from: classes9.dex */
public class f extends q {

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f141829f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Intent intent) {
        super(intent);
        this.f141829f = gVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        m2.j("MicroMsg.Music.MMMusicNotificationHelper", "onServiceConnected", null);
        if (!(iBinder instanceof i)) {
            m2.e("MicroMsg.Music.MMMusicNotificationHelper", "service %s isn't MMMusicPlayerService, err, return", iBinder.getClass().getName());
            nh5.a.g(null, false);
        } else {
            this.f141829f.f141831b = false;
            this.f141829f.f141830a = ((i) iBinder).f141834d;
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        m2.j("MicroMsg.Music.MMMusicNotificationHelper", "onServiceDisconnected", null);
        this.f141829f.f141831b = false;
        this.f141829f.f141830a = null;
    }
}
