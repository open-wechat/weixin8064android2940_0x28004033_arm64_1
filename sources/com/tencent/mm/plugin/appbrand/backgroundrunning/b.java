package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.app.NotificationManager;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b implements h81.e {

    /* renamed from: a */
    public final /* synthetic */ h81.f f72534a;

    /* renamed from: b */
    public final /* synthetic */ AppBrandAudioOfVideoBackgroundPlayNotificationLogic f72535b;

    public b(AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic, h81.f fVar) {
        this.f72535b = appBrandAudioOfVideoBackgroundPlayNotificationLogic;
        this.f72534a = fVar;
    }

    @Override // h81.e
    public void a() {
        if (this.f72535b.f72499i) {
            m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "onBackgroundAudioStart, isCanceled", null);
            return;
        }
        this.f72535b.f72500m = true;
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic = this.f72535b;
        NotificationManager notificationManager = appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72497g;
        int iB = appBrandAudioOfVideoBackgroundPlayNotificationLogic.b();
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic2 = this.f72535b;
        notificationManager.notify(iB, appBrandAudioOfVideoBackgroundPlayNotificationLogic2.d(appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72496f, true, null));
    }

    @Override // h81.e
    public void b() {
        if (this.f72535b.f72499i) {
            m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "onBackgroundAudioPause, isCanceled", null);
            return;
        }
        boolean zL = this.f72534a.l();
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic = this.f72535b;
        NotificationManager notificationManager = appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72497g;
        int iB = appBrandAudioOfVideoBackgroundPlayNotificationLogic.b();
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic2 = this.f72535b;
        notificationManager.notify(iB, appBrandAudioOfVideoBackgroundPlayNotificationLogic2.d(appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72496f, zL, null));
    }

    @Override // h81.e
    public void c(Bitmap bitmap) {
    }

    @Override // h81.e
    public void d() {
        if (this.f72535b.f72499i) {
            m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "onExitBackground, isCanceled", null);
        } else {
            this.f72535b.e();
        }
    }

    @Override // h81.e
    public void e() {
        if (this.f72535b.f72499i) {
            m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "onBackgroundAudioPause, isCanceled", null);
            return;
        }
        this.f72535b.f72500m = false;
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic = this.f72535b;
        NotificationManager notificationManager = appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72497g;
        int iB = appBrandAudioOfVideoBackgroundPlayNotificationLogic.b();
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic2 = this.f72535b;
        notificationManager.notify(iB, appBrandAudioOfVideoBackgroundPlayNotificationLogic2.d(appBrandAudioOfVideoBackgroundPlayNotificationLogic2.f72496f, false, null));
    }
}
