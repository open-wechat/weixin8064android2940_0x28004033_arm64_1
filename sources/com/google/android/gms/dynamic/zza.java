package com.google.android.gms.dynamic;

import android.os.Bundle;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import java.util.Iterator;

/* loaded from: classes15.dex */
final class zza implements OnDelegateCreatedListener {
    private final /* synthetic */ DeferredLifecycleHelper zzabg;

    public zza(DeferredLifecycleHelper deferredLifecycleHelper) {
        this.zzabg = deferredLifecycleHelper;
    }

    @Override // com.google.android.gms.dynamic.OnDelegateCreatedListener
    public final void onDelegateCreated(LifecycleDelegate lifecycleDelegate) {
        this.zzabg.zzabc = lifecycleDelegate;
        Iterator it = this.zzabg.zzabe.iterator();
        while (it.hasNext()) {
            ((DeferredLifecycleHelper.zza) it.next()).zza(this.zzabg.zzabc);
        }
        this.zzabg.zzabe.clear();
        DeferredLifecycleHelper.zza(this.zzabg, (Bundle) null);
    }
}
