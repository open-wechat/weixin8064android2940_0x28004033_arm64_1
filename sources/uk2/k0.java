package uk2;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes3.dex */
public final class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f373770d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f373771e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f373772f;

    public k0(h1 h1Var, Object obj, long j16) {
        this.f373770d = h1Var;
        this.f373771e = obj;
        this.f373772f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zIsDestroyed;
        h1 h1Var = this.f373770d;
        Context context = h1Var.f373696d.getContext();
        if (context == null || !(context instanceof Activity)) {
            zIsDestroyed = false;
        } else {
            Activity activity = (Activity) context;
            zIsDestroyed = activity.isDestroyed() | activity.isFinishing();
        }
        if (zIsDestroyed) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveShoppingListPlugin", "openHalfScreenMiniprogramImpl delayMs:" + this.f373772f + ",isFinished!", null);
            return;
        }
        Object obj = this.f373771e;
        if ((obj instanceof j11.w0 ? (j11.w0) obj : null) != null) {
            h1Var.E((j11.w0) obj);
        }
    }
}
