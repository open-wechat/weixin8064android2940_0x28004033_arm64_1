package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class a extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ AppBrandAudioOfVideoBackgroundPlayNotificationLogic f72531a;

    public a(AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic) {
        this.f72531a = appBrandAudioOfVideoBackgroundPlayNotificationLogic;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || x8.K0(intent.getAction())) {
            return;
        }
        String stringExtra = intent.getStringExtra("background_audio_notification_action_key");
        if (x8.K0(stringExtra)) {
            m2.e("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "action is null, err, return", null);
            return;
        }
        m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "action:%s", stringExtra);
        if (stringExtra.equals("background_audio_notification_action_play")) {
            this.f72531a.f72495e.x(null);
            this.f72531a.f72500m = true;
            AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic = this.f72531a;
            NotificationManager notificationManager = appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72497g;
            int iB = appBrandAudioOfVideoBackgroundPlayNotificationLogic.b();
            AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic2 = this.f72531a;
            notificationManager.notify(iB, appBrandAudioOfVideoBackgroundPlayNotificationLogic2.d(appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72496f, true, null));
            return;
        }
        if (stringExtra.equals("background_audio_notification_action_pause")) {
            this.f72531a.f72495e.v(null);
            this.f72531a.f72495e.f259783f.a();
            this.f72531a.f72500m = false;
            AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic3 = this.f72531a;
            NotificationManager notificationManager2 = appBrandAudioOfVideoBackgroundPlayNotificationLogic3.f72497g;
            int iB2 = appBrandAudioOfVideoBackgroundPlayNotificationLogic3.b();
            AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic4 = this.f72531a;
            notificationManager2.notify(iB2, appBrandAudioOfVideoBackgroundPlayNotificationLogic4.d(appBrandAudioOfVideoBackgroundPlayNotificationLogic4.f72496f, false, null));
            return;
        }
        if (stringExtra.equals("background_audio_notification_action_close")) {
            this.f72531a.f72495e.y();
            this.f72531a.f72500m = false;
            this.f72531a.e();
            this.f72531a.f72495e.b();
            if (h81.f.f259780z) {
                this.f72531a.f72495e.f();
            }
        }
    }
}
