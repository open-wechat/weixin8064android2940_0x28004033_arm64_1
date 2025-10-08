package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* loaded from: classes8.dex */
public final class AppBrandAudioOfVideoBackgroundPlayNotificationLogic extends CustomBackgroundRunningNotificationLogic {

    /* renamed from: q, reason: collision with root package name */
    public static final int f72492q = is4.a.b(a3.f181960a, R.dimen.notification_large_icon_width);

    /* renamed from: r, reason: collision with root package name */
    public static final int f72493r = is4.a.b(a3.f181960a, R.dimen.notification_large_icon_height);

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f72494d;

    /* renamed from: e, reason: collision with root package name */
    public final h81.f f72495e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f72496f;

    /* renamed from: g, reason: collision with root package name */
    public final NotificationManager f72497g;

    /* renamed from: h, reason: collision with root package name */
    public int f72498h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f72499i;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f72500m;

    /* renamed from: n, reason: collision with root package name */
    public volatile String f72501n;

    /* renamed from: o, reason: collision with root package name */
    public volatile Bitmap f72502o;

    /* renamed from: p, reason: collision with root package name */
    public final BroadcastReceiver f72503p;

    public AppBrandAudioOfVideoBackgroundPlayNotificationLogic(String str) {
        super(str);
        this.f72498h = 292;
        this.f72499i = true;
        this.f72500m = false;
        this.f72501n = null;
        this.f72502o = null;
        this.f72503p = new a(this);
        k6 k6VarB = com.tencent.mm.plugin.appbrand.l.b(str);
        if (k6VarB == null) {
            throw new IllegalStateException("find AppBrandRuntime fail");
        }
        this.f72494d = k6VarB;
        h81.f fVar = (h81.f) k6VarB.Y(h81.f.class);
        if (fVar == null) {
            throw new IllegalStateException("find AppBrandRuntimeAudioOfVideoBackgroundPlayManager fail");
        }
        this.f72495e = fVar;
        fVar.f259785h = new b(this, fVar);
        Context context = k6VarB.f70463d;
        this.f72496f = context;
        this.f72497g = (NotificationManager) context.getSystemService("notification");
    }

    public static void f(View view, List list) {
        if (!(view instanceof ViewGroup)) {
            if (view instanceof TextView) {
                list.add((TextView) view);
            }
        } else {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i16 = 0; i16 < viewGroup.getChildCount(); i16++) {
                f(viewGroup.getChildAt(i16), list);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.CustomBackgroundRunningNotificationLogic
    public Notification a() {
        return d(this.f72496f, this.f72500m, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.CustomBackgroundRunningNotificationLogic
    public int b() {
        if (292 == this.f72498h) {
            this.f72498h = com.tencent.mm.app.z.f51272c.hashCode() + 292;
        }
        return this.f72498h;
    }

    @Override // com.tencent.mm.plugin.appbrand.backgroundrunning.CustomBackgroundRunningNotificationLogic
    public void c() {
        m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "startNotify", null);
        if (this.f72499i) {
            this.f72499i = false;
            ((rd5.t0) rd5.t0.f344539d).B(new d(this));
            return;
        }
        m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "startNotify, already start", null);
        ((rd5.t0) rd5.t0.f344539d).B(new c(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.app.Notification d(android.content.Context r17, boolean r18, android.graphics.Bitmap r19) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandAudioOfVideoBackgroundPlayNotificationLogic.d(android.content.Context, boolean, android.graphics.Bitmap):android.app.Notification");
    }

    public void e() {
        m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "cancelNotify", null);
        if (this.f72499i) {
            m2.j("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "cancelNotify, already cancel", null);
            return;
        }
        this.f72499i = true;
        ((rd5.t0) rd5.t0.f344539d).B(new e(this));
    }

    public final Bitmap g(Bitmap bitmap) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (bitmap != null) {
            return com.tencent.mm.sdk.platformtools.x.p0(bitmap, false, 12.0f, false, null);
        }
        m2.s("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "getRoundedCornerBitmap, bitmap is null", null);
        return null;
    }

    public final Bitmap h() {
        com.tencent.mm.plugin.appbrand.widget.h0 h0Var = (com.tencent.mm.plugin.appbrand.widget.h0) this.f72494d.i1(com.tencent.mm.plugin.appbrand.widget.h0.class);
        if (h0Var == null) {
            m2.s("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "loadDefaultAlbum, iconProvider is null", null);
            return null;
        }
        Drawable drawableT5 = h0Var.T5();
        if (drawableT5 != null) {
            return com.tencent.mm.sdk.platformtools.x.G0(drawableT5);
        }
        m2.s("AppBrand.MicroMsg.AppBrandAudioOfVideoBackgroundPlayNotificationLogic", "loadDefaultAlbum, albumDrawable is null", null);
        return null;
    }
}
