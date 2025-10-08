package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import androidx.loader.content.b;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class zzf extends b implements SignInConnectionListener {
    private Semaphore zzet;
    private Set<GoogleApiClient> zzeu;

    public zzf(Context context, Set<GoogleApiClient> set) {
        super(context);
        this.zzet = new Semaphore(0);
        this.zzeu = set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // androidx.loader.content.b
    /* renamed from: zzm, reason: merged with bridge method [inline-methods] */
    public final Void loadInBackground() throws InterruptedException {
        Iterator<GoogleApiClient> it = this.zzeu.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            if (it.next().maybeSignIn(this)) {
                i16++;
            }
        }
        try {
            this.zzet.tryAcquire(i16, 5L, TimeUnit.SECONDS);
            return null;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return null;
        }
    }

    @Override // com.google.android.gms.common.api.internal.SignInConnectionListener
    public final void onComplete() {
        this.zzet.release();
    }

    @Override // androidx.loader.content.e
    public final void onStartLoading() {
        this.zzet.drainPermits();
        forceLoad();
    }
}
