package com.tencent.mm.xwebutil;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.z2;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class s0 implements MessageQueue.IdleHandler {

    /* renamed from: d */
    public final /* synthetic */ WeakReference f201510d;

    public s0(WeakReference weakReference) {
        this.f201510d = weakReference;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        m2.j("MicroMsg.XWeb.MM.XWebUpdateHelper", "checkUpdate, queueIdle", null);
        Looper.myQueue().removeIdleHandler(this);
        Context context = (Context) this.f201510d.get();
        if (context != null) {
            boolean z16 = rg0.m.i() != 0;
            boolean z17 = context instanceof Activity;
            m2.j("MicroMsg.XWeb.MM.XWebUpdateHelper", "checkUserLogin: %b, context is Activity: %b", Boolean.valueOf(z16), Boolean.valueOf(z17));
            if (z16 || z17) {
                if (z2.p(true)) {
                    t0.a(context, 4);
                } else {
                    m2.j("MicroMsg.XWeb.MM.XWebUpdateHelper", "checkUpdateIfNeed, no need check update", null);
                }
            }
        } else {
            m2.e("MicroMsg.XWeb.MM.XWebUpdateHelper", "checkUpdate, context has been destructured.", null);
        }
        return false;
    }
}
