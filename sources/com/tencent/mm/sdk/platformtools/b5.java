package com.tencent.mm.sdk.platformtools;

import android.net.Uri;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class b5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Uri f181987d;

    /* renamed from: e */
    public final /* synthetic */ d5 f181988e;

    public b5(d5 d5Var, boolean z16, Uri uri) {
        this.f181988e = d5Var;
        this.f181987d = uri;
    }

    @Override // java.lang.Runnable
    public void run() {
        Uri uri = this.f181987d;
        uri.toString();
        try {
            WeakReference weakReference = e5.f182054f;
            d5 d5Var = this.f181988e;
            if (weakReference != null && weakReference.get() != null) {
                String string = uri.toString();
                String str = e5.f182051c;
                if (string.matches(str) || uri.toString().contains(str)) {
                    d5.a(d5Var, d5Var.f182031d, uri);
                    return;
                }
                return;
            }
            m2.j("MicroMsg.ScreenShotUtil", "summerscreenshot unregisterContentObserver callback is null 1 mCallbackWeakRef[%s]", e5.f182054f);
            if (e5.f182053e != null) {
                d5Var.f182031d.getContentResolver().unregisterContentObserver(e5.f182053e);
                e5.f182053e = null;
            }
            WeakReference weakReference2 = e5.f182054f;
            if (weakReference2 != null) {
                weakReference2.clear();
                e5.f182054f = null;
            }
        } catch (Throwable th6) {
            m2.s("MicroMsg.ScreenShotUtil", "summerscreenshot fail e:" + th6.getMessage(), null);
        }
    }
}
