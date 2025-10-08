package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.provider.MediaStore;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class a5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f181972d;

    /* renamed from: e */
    public final /* synthetic */ i7 f181973e;

    public a5(Context context, i7 i7Var) {
        this.f181972d = context;
        this.f181973e = i7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = x8.f182599a;
        c4 c4Var = new c4();
        Context context = this.f181972d;
        i7 i7Var = this.f181973e;
        m2.j("MicroMsg.ScreenShotUtil", "summerscreenshot setScreenShotCallback context[%s] callback[%s], stack[%s]", context, i7Var, c4Var);
        if (context == null) {
            return;
        }
        try {
            if (i7Var != null) {
                e5.f182054f = new WeakReference(i7Var);
                if (e5.f182053e == null) {
                    e5.f182053e = new d5(context, e5.f182050b);
                    context.getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, e5.f182053e);
                    return;
                }
                return;
            }
            if (e5.f182053e != null) {
                context.getContentResolver().unregisterContentObserver(e5.f182053e);
                e5.f182053e = null;
            }
            WeakReference weakReference = e5.f182054f;
            if (weakReference != null) {
                weakReference.clear();
                e5.f182054f = null;
            }
        } catch (Throwable th6) {
            m2.s("MicroMsg.ScreenShotUtil", "summerscreenshot fail e:" + th6.getMessage(), null);
        }
    }
}
