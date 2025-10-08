package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes6.dex */
public final class m7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f182348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WeakReference f182349e;

    public m7(Context context, WeakReference weakReference) {
        this.f182348d = context;
        this.f182349e = weakReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        final Context context = this.f182348d;
        androidx.lifecycle.o lifecycle = ((androidx.lifecycle.y) context).getLifecycle();
        final WeakReference weakReference = this.f182349e;
        lifecycle.a(new androidx.lifecycle.f() { // from class: com.tencent.mm.sdk.platformtools.ScreenShotUtil$register$runnable$1$1
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(androidx.lifecycle.y owner) {
                kotlin.jvm.internal.o.g(owner, "owner");
                CopyOnWriteArrayList copyOnWriteArrayList = o7.f182410c;
                copyOnWriteArrayList.remove(weakReference);
                if (copyOnWriteArrayList.isEmpty()) {
                    context.getContentResolver().unregisterContentObserver(o7.f182413f);
                    m2.j("MicroMsg.ScreenShotUtil", "unregisterContentObserver", null);
                }
                owner.getLifecycle().c(this);
                m2.j("MicroMsg.ScreenShotUtil", "removeLifecycleObserver, owner: " + owner, null);
            }
        });
        m2.j("MicroMsg.ScreenShotUtil", "addLifecycleObserver, owner: " + context, null);
    }
}
