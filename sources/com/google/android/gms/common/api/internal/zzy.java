package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AvailabilityException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import t0.b;

/* loaded from: classes11.dex */
final class zzy implements OnCompleteListener<Map<zzh<?>, String>> {
    private final /* synthetic */ zzw zzgu;

    /* JADX INFO: Access modifiers changed from: private */
    zzy(zzw zzwVar) {
        this.zzgu = zzwVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<Map<zzh<?>, String>> task) {
        zzw zzwVar;
        ConnectionResult connectionResult;
        Map map;
        this.zzgu.zzga.lock();
        try {
            if (this.zzgu.zzgp) {
                if (task.isSuccessful()) {
                    zzw zzwVar2 = this.zzgu;
                    zzwVar2.zzgq = new b(zzwVar2.zzgg.size());
                    Iterator it = this.zzgu.zzgg.values().iterator();
                    while (it.hasNext()) {
                        this.zzgu.zzgq.put(((zzv) it.next()).zzm(), ConnectionResult.RESULT_SUCCESS);
                    }
                } else {
                    if (task.getException() instanceof AvailabilityException) {
                        AvailabilityException availabilityException = (AvailabilityException) task.getException();
                        if (this.zzgu.zzgn) {
                            zzw zzwVar3 = this.zzgu;
                            zzwVar3.zzgq = new b(zzwVar3.zzgg.size());
                            for (zzv zzvVar : this.zzgu.zzgg.values()) {
                                Object objZzm = zzvVar.zzm();
                                ConnectionResult connectionResult2 = availabilityException.getConnectionResult(zzvVar);
                                if (this.zzgu.zza((zzv<?>) zzvVar, connectionResult2)) {
                                    map = this.zzgu.zzgq;
                                    connectionResult2 = new ConnectionResult(16);
                                } else {
                                    map = this.zzgu.zzgq;
                                }
                                map.put(objZzm, connectionResult2);
                            }
                        } else {
                            this.zzgu.zzgq = availabilityException.zzl();
                        }
                        zzwVar = this.zzgu;
                        connectionResult = zzwVar.zzai();
                    } else {
                        task.getException();
                        this.zzgu.zzgq = Collections.emptyMap();
                        zzwVar = this.zzgu;
                        connectionResult = new ConnectionResult(8);
                    }
                    zzwVar.zzgt = connectionResult;
                }
                if (this.zzgu.zzgr != null) {
                    this.zzgu.zzgq.putAll(this.zzgu.zzgr);
                    zzw zzwVar4 = this.zzgu;
                    zzwVar4.zzgt = zzwVar4.zzai();
                }
                if (this.zzgu.zzgt == null) {
                    this.zzgu.zzag();
                    this.zzgu.zzah();
                } else {
                    zzw.zza(this.zzgu, false);
                    this.zzgu.zzgj.zzc(this.zzgu.zzgt);
                }
                this.zzgu.zzgl.signalAll();
            }
        } finally {
            this.zzgu.zzga.unlock();
        }
    }

    public /* synthetic */ zzy(zzw zzwVar, zzx zzxVar) {
        this(zzwVar);
    }
}
