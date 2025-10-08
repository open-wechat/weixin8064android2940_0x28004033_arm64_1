package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public class g implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a */
    public final /* synthetic */ AppBrandAudioOfVideoBackgroundPlayNotificationLogic f72555a;

    public g(AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic) {
        this.f72555a = appBrandAudioOfVideoBackgroundPlayNotificationLogic;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "loadAlbum, localPath: " + str, null);
        Bitmap bitmapG = this.f72555a.g(com.tencent.mm.sdk.platformtools.x.e0(str, AppBrandAudioOfVideoBackgroundPlayNotificationLogic.f72492q, AppBrandAudioOfVideoBackgroundPlayNotificationLogic.f72493r, 0.0f));
        if (bitmapG == null) {
            m2.s("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "loadAlbum, albumBitmap is null", null);
            return;
        }
        this.f72555a.f72502o = bitmapG;
        AppBrandAudioOfVideoBackgroundPlayNotificationLogic appBrandAudioOfVideoBackgroundPlayNotificationLogic = this.f72555a;
        if (appBrandAudioOfVideoBackgroundPlayNotificationLogic.f72499i) {
            m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "refreshNotification, isCanceled", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new f(appBrandAudioOfVideoBackgroundPlayNotificationLogic, bitmapG));
    }
}
