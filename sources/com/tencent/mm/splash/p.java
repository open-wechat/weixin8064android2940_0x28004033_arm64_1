package com.tencent.mm.splash;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class p implements Handler.Callback {

    /* renamed from: h, reason: collision with root package name */
    public static final Set f183183h = new HashSet(Arrays.asList("com.tencent.mm.plugin.wear.model.service.WearDataLayerService", "com.tencent.mm.plugin.account.model.AccountAuthenticatorService", "com.tencent.mm.plugin.account.model.ContactsSyncService", "com.tencent.mm.plugin.hld.WxHldService", "com.tencent.mm.plugin.fcm.WCFirebaseMessagingService", "com.tencent.mm.plugin.fcm.FCMInstanceIDListenerService", "com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService", "com.tencent.smtt.sandbox.SandboxedProcessService0", "com.tencent.smtt.sandbox.SandboxedProcessService1", "com.google.firebase.iid.FirebaseInstanceIdService", "com.google.firebase.messaging.FirebaseMessagingService", "com.google.android.gms.auth.api.signin.RevocationBoundService"));

    /* renamed from: i, reason: collision with root package name */
    public static boolean f183184i = false;

    /* renamed from: d, reason: collision with root package name */
    public final Context f183185d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f183186e;

    /* renamed from: f, reason: collision with root package name */
    public Handler.Callback f183187f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f183188g = false;

    public p(Context context, Object obj, Handler.Callback callback) {
        this.f183185d = context;
        this.f183186e = obj;
        this.f183187f = callback;
    }

    public final void a(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Object obj2 = this.f183186e;
        if (eo.h.b(25)) {
            try {
                if (q.f183195g == null) {
                    Field declaredField = Class.forName("android.app.ActivityThread$ActivityClientRecord").getDeclaredField("mPreserveWindow");
                    declaredField.setAccessible(true);
                    q.f183195g = declaredField;
                }
                if (obj instanceof IBinder) {
                    if (q.f183196h == null) {
                        Field declaredField2 = obj2.getClass().getDeclaredField("mActivities");
                        declaredField2.setAccessible(true);
                        q.f183196h = (Map) declaredField2.get(obj2);
                    }
                    obj = q.f183196h.get(obj);
                }
                j.d("WxSplash.SplashHackHandlerCallback", "preserveWindow is %s, will set false", Boolean.valueOf(((Boolean) q.f183195g.get(obj)).booleanValue()));
                q.f183195g.set(obj, Boolean.FALSE);
            } catch (Exception e16) {
                j.e(e16, "");
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int iIndexOf;
        p pVar;
        if (this.f183188g) {
            j.d("WxSplash.SplashHackHandlerCallback", "found a infinite call loop", new Object[0]);
            return false;
        }
        f183184i = false;
        j.d("WxSplash.SplashHackHandlerCallback", "before handleMessage %s, splash %s, pending early %s, obj %s", Integer.valueOf(message.what), Boolean.valueOf(j.f183165i), Boolean.valueOf(j.f183166j), message.obj);
        if (message.what == 987654321 && (pVar = q.f183193e) != null && message.obj == pVar) {
            message.arg2 = 1;
            return true;
        }
        if (j.f183165i && !j.f183166j) {
            j.d("WxSplash.SplashHackHandlerCallback", "handleMessage %s, splash %s", Integer.valueOf(message.what), Boolean.valueOf(j.f183165i));
            int i16 = message.what;
            if (i16 == 113 || i16 == 114 || i16 == 115 || i16 == 116 || i16 == 121 || i16 == 122 || i16 == 145) {
                Message messageObtain = Message.obtain();
                messageObtain.copyFrom(message);
                j.f183158b.add(messageObtain);
                if (j.f183163g != null) {
                    ol.a.a(512);
                }
                return true;
            }
        }
        int i17 = message.what;
        if (i17 == 126 || (Build.VERSION.SDK_INT >= 28 && i17 == 160)) {
            HashSet hashSet = (HashSet) j.f183164h;
            if (hashSet.size() > 0) {
                f183184i = true;
            }
            j.d("WxSplash.SplashHackHandlerCallback", "received a RELAUNCH_ACTIVITY message, with %s splash activity", Integer.valueOf(hashSet.size()));
            a(message.obj);
        }
        if (message.what == 134) {
            Object obj = message.obj;
            if (obj instanceof String) {
                String str = (String) obj;
                j.d("WxSplash.SplashHackHandlerCallback", "DOS_PROOF: remote crash msg: %s", str);
                if (str.contains("did not then call Service.startForeground()") && (iIndexOf = str.indexOf("ServiceRecord{")) >= 0) {
                    String[] strArrSplit = str.substring(iIndexOf).split(" +");
                    if (strArrSplit.length >= 3) {
                        String strSubstring = strArrSplit[2];
                        if (strSubstring.endsWith("}")) {
                            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                        }
                        ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(strSubstring.trim());
                        if (((HashSet) f183183h).contains(componentNameUnflattenFromString.getClassName())) {
                            j.d("WxSplash.SplashHackHandlerCallback", "DOS_PROOF: DOS related to '%s' was avoided.", componentNameUnflattenFromString.getClassName());
                            return true;
                        }
                    }
                }
            }
        }
        Handler.Callback callback = this.f183187f;
        if (callback == null) {
            return false;
        }
        this.f183188g = true;
        boolean zHandleMessage = callback.handleMessage(message);
        this.f183188g = false;
        return zHandleMessage;
    }
}
