package com.tencent.liteav.audio2;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Process;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import com.tencent.liteav.audio2.c;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.util.l;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public final class e extends PhoneStateListener implements c.a {

    /* renamed from: c, reason: collision with root package name */
    static c f27786c;

    /* renamed from: d, reason: collision with root package name */
    Class<?> f27789d;

    /* renamed from: e, reason: collision with root package name */
    Object f27790e;

    /* renamed from: g, reason: collision with root package name */
    private b f27792g;

    /* renamed from: f, reason: collision with root package name */
    int f27791f = 0;

    /* renamed from: i, reason: collision with root package name */
    private boolean f27794i = false;

    /* renamed from: a, reason: collision with root package name */
    TelephonyManager f27787a = (TelephonyManager) ContextUtils.getApplicationContext().getSystemService("phone");

    /* renamed from: b, reason: collision with root package name */
    AudioManager f27788b = (AudioManager) ContextUtils.getApplicationContext().getSystemService("audio");

    /* renamed from: h, reason: collision with root package name */
    private l f27793h = new l("PhoneStateManager");

    public static class a implements InvocationHandler {

        /* renamed from: a, reason: collision with root package name */
        private final WeakReference<e> f27795a;

        public a(e eVar) {
            this.f27795a = new WeakReference<>(eVar);
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            b bVar;
            try {
                if ("onModeChanged".equals(method.getName())) {
                    int iIntValue = ((Integer) objArr[0]).intValue();
                    e eVar = this.f27795a.get();
                    if (eVar != null && (bVar = eVar.f27792g) != null) {
                        if (iIntValue == 2) {
                            eVar.f27794i = true;
                            bVar.onInterruptedByPhoneCall();
                        } else if (eVar.f27794i) {
                            eVar.f27794i = false;
                            bVar.onResumedByPhoneCall();
                        }
                    }
                }
            } catch (Throwable th6) {
                Log.e("PhoneStateManager", "notify mode changed failed, " + th6.getMessage(), new Object[0]);
            }
            return obj;
        }
    }

    public interface b {
        void onInterruptedByPhoneCall();

        void onResumedByPhoneCall();
    }

    static {
        if (Build.VERSION.SDK_INT >= 26) {
            f27786c = new c();
        }
    }

    public e(b bVar) {
        this.f27792g = bVar;
    }

    @Override // android.telephony.PhoneStateListener
    public final void onCallStateChanged(int i16, String str) {
        b bVar = this.f27792g;
        if (bVar == null || this.f27791f == i16) {
            return;
        }
        this.f27791f = i16;
        if (i16 == 2) {
            bVar.onInterruptedByPhoneCall();
        } else if (i16 == 0) {
            bVar.onResumedByPhoneCall();
        }
    }

    public static boolean b() {
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null) {
            return false;
        }
        try {
            return applicationContext.checkPermission("android.permission.READ_PHONE_STATE", Process.myPid(), Process.myUid()) == 0;
        } catch (Throwable th6) {
            Log.e("PhoneStateManager", "check permission exception, " + th6.getMessage(), new Object[0]);
            return true;
        }
    }

    public static void c() {
        if (Build.VERSION.SDK_INT >= 26 && f27786c != null) {
            Log.i("PhoneStateManager", "unregister audio playback callback.", new Object[0]);
            f27786c.f27784a = null;
        }
    }

    @Override // com.tencent.liteav.audio2.c.a
    public final void a() {
        this.f27793h.a(f.a(this), 500L);
    }

    public static /* synthetic */ void a(e eVar) {
        b bVar = eVar.f27792g;
        if (bVar == null) {
            return;
        }
        try {
            if (eVar.f27788b.getMode() == 2) {
                eVar.f27794i = true;
                bVar.onInterruptedByPhoneCall();
            } else if (eVar.f27794i) {
                eVar.f27794i = false;
                bVar.onResumedByPhoneCall();
            }
        } catch (Throwable th6) {
            Log.e("PhoneStateManager", "get Mode exception, " + th6.getMessage(), new Object[0]);
        }
    }
}
