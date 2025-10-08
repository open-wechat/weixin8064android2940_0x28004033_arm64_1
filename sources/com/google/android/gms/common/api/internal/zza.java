package com.google.android.gms.common.api.internal;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public final class zza extends ActivityLifecycleObserver {
    private final WeakReference<C0001zza> zzds;

    /* renamed from: com.google.android.gms.common.api.internal.zza$zza, reason: collision with other inner class name */
    public static class C0001zza extends LifecycleCallback {
        private List<Runnable> zzdt;

        private C0001zza(LifecycleFragment lifecycleFragment) {
            super(lifecycleFragment);
            this.zzdt = new ArrayList();
            this.mLifecycleFragment.addCallback("LifecycleObserverOnStop", this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static C0001zza zza(Activity activity) {
            C0001zza c0001zza;
            synchronized (activity) {
                LifecycleFragment fragment = LifecycleCallback.getFragment(activity);
                c0001zza = (C0001zza) fragment.getCallbackOrNull("LifecycleObserverOnStop", C0001zza.class);
                if (c0001zza == null) {
                    c0001zza = new C0001zza(fragment);
                }
            }
            return c0001zza;
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        public void onStop() {
            List<Runnable> list;
            synchronized (this) {
                list = this.zzdt;
                this.zzdt = new ArrayList();
            }
            Iterator<Runnable> it = list.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized void zza(Runnable runnable) {
            this.zzdt.add(runnable);
        }
    }

    public zza(Activity activity) {
        this(C0001zza.zza(activity));
    }

    @Override // com.google.android.gms.common.api.internal.ActivityLifecycleObserver
    public final ActivityLifecycleObserver onStopCallOnce(Runnable runnable) {
        C0001zza c0001zza = this.zzds.get();
        if (c0001zza == null) {
            throw new IllegalStateException("The target activity has already been GC'd");
        }
        c0001zza.zza(runnable);
        return this;
    }

    private zza(C0001zza c0001zza) {
        this.zzds = new WeakReference<>(c0001zza);
    }
}
