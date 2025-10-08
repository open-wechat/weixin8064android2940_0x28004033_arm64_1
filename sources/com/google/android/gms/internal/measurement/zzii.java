package com.google.android.gms.internal.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes14.dex */
public final class zzii extends zzhh {
    private final zziw zzaox;
    private zzey zzaoy;
    private volatile Boolean zzaoz;
    private final zzem zzapa;
    private final zzjm zzapb;
    private final List<Runnable> zzapc;
    private final zzem zzapd;

    public zzii(zzgl zzglVar) {
        super(zzglVar);
        this.zzapc = new ArrayList();
        this.zzapb = new zzjm(zzglVar.zzbt());
        this.zzaox = new zziw(this);
        this.zzapa = new zzij(this, zzglVar);
        this.zzapd = new zzio(this, zzglVar);
    }

    public final void onServiceDisconnected(ComponentName componentName) {
        zzab();
        if (this.zzaoy != null) {
            this.zzaoy = null;
            zzge().zzit().zzg("Disconnected from device MeasurementService", componentName);
            zzab();
            zzdf();
        }
    }

    public static /* synthetic */ zzey zza(zzii zziiVar, zzey zzeyVar) {
        zziiVar.zzaoy = null;
        return null;
    }

    public final void zzcu() {
        zzab();
        this.zzapb.start();
        this.zzapa.zzh(zzew.zzaho.get().longValue());
    }

    public final void zzcv() {
        zzab();
        if (isConnected()) {
            zzge().zzit().log("Inactivity, disconnecting from the service");
            disconnect();
        }
    }

    /*  JADX ERROR: NullPointerException in pass: FixAccessModifiers
        java.lang.NullPointerException
        */
    /* JADX WARN: Failed to check method usage
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.MethodNode.getTopParentClass()" because "m" is null
    	at jadx.core.codegen.ClassGen.lambda$skipMethod$4(ClassGen.java:364)
    	at java.base/java.util.stream.ReferencePipeline$2$1.accept(ReferencePipeline.java:178)
    	at java.base/java.util.ArrayList$ArrayListSpliterator.forEachRemaining(ArrayList.java:1708)
    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:509)
    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:499)
    	at java.base/java.util.stream.ReduceOps$ReduceOp.evaluateSequential(ReduceOps.java:921)
    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:234)
    	at java.base/java.util.stream.ReferencePipeline.collect(ReferencePipeline.java:682)
    	at jadx.core.codegen.ClassGen.skipMethod(ClassGen.java:365)
    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:327)
    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
     */
    public static /* synthetic */ void zze(com.google.android.gms.internal.measurement.zzii r0) {
        /*
            r0.zzcu()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzii.zze(com.google.android.gms.internal.measurement.zzii):void");
    }

    private final void zzf(Runnable runnable) {
        zzab();
        if (isConnected()) {
            runnable.run();
        } else {
            if (this.zzapc.size() >= 1000) {
                zzge().zzim().log("Discarding data. Max runnable queue size reached");
                return;
            }
            this.zzapc.add(runnable);
            this.zzapd.zzh(60000L);
            zzdf();
        }
    }

    private final zzdz zzk(boolean z16) {
        return zzfv().zzbi(z16 ? zzge().zziv() : null);
    }

    public final void zzkg() {
        zzab();
        zzge().zzit().zzg("Processing queued up service tasks", Integer.valueOf(this.zzapc.size()));
        Iterator<Runnable> it = this.zzapc.iterator();
        while (it.hasNext()) {
            try {
                it.next().run();
            } catch (Exception e16) {
                zzge().zzim().zzg("Task exception while flushing queue", e16);
            }
        }
        this.zzapc.clear();
        this.zzapd.cancel();
    }

    public final void disconnect() {
        zzab();
        zzch();
        try {
            ConnectionTracker.getInstance().unbindService(getContext(), this.zzaox);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.zzaoy = null;
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    public final boolean isConnected() {
        zzab();
        zzch();
        return this.zzaoy != null;
    }

    public final void resetAnalyticsData() {
        zzab();
        zzch();
        zzdz zzdzVarZzk = zzk(false);
        zzfz().resetAnalyticsData();
        zzf(new zzik(this, zzdzVarZzk));
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzab() {
        super.zzab();
    }

    public final void zzb(zzeu zzeuVar, String str) {
        Preconditions.checkNotNull(zzeuVar);
        zzab();
        zzch();
        zzf(new zziq(this, true, zzfz().zza(zzeuVar), zzeuVar, zzk(true), str));
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ Clock zzbt() {
        return super.zzbt();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zzdf() {
        /*
            Method dump skipped, instructions count: 350
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzii.zzdf():void");
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfr() {
        super.zzfr();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ void zzfs() {
        super.zzfs();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzdu zzft() {
        return super.zzft();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzhk zzfu() {
        return super.zzfu();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfb zzfv() {
        return super.zzfv();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzeo zzfw() {
        return super.zzfw();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzii zzfx() {
        return super.zzfx();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzif zzfy() {
        return super.zzfy();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfc zzfz() {
        return super.zzfz();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfe zzga() {
        return super.zzga();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzka zzgb() {
        return super.zzgb();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzjh zzgc() {
        return super.zzgc();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzgg zzgd() {
        return super.zzgd();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg, com.google.android.gms.internal.measurement.zzec
    public final /* bridge */ /* synthetic */ zzfg zzge() {
        return super.zzge();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzfr zzgf() {
        return super.zzgf();
    }

    @Override // com.google.android.gms.internal.measurement.zzhg
    public final /* bridge */ /* synthetic */ zzef zzgg() {
        return super.zzgg();
    }

    @Override // com.google.android.gms.internal.measurement.zzhh
    public final boolean zzhf() {
        return false;
    }

    public final void zzkb() {
        zzab();
        zzch();
        zzf(new zzim(this, zzk(true)));
    }

    public final void zzke() {
        zzab();
        zzch();
        zzf(new zzip(this, zzk(true)));
    }

    public final Boolean zzkf() {
        return this.zzaoz;
    }

    public final void zzb(zzie zzieVar) {
        zzab();
        zzch();
        zzf(new zzin(this, zzieVar));
    }

    public final void zzd(zzed zzedVar) {
        Preconditions.checkNotNull(zzedVar);
        zzab();
        zzch();
        zzf(new zzir(this, true, zzfz().zzc(zzedVar), new zzed(zzedVar), zzk(true), zzedVar));
    }

    public final void zza(zzey zzeyVar) {
        zzab();
        Preconditions.checkNotNull(zzeyVar);
        this.zzaoy = zzeyVar;
        zzcu();
        zzkg();
    }

    public final void zza(zzey zzeyVar, AbstractSafeParcelable abstractSafeParcelable, zzdz zzdzVar) throws Throwable {
        int size;
        zzfi zzfiVarZzim;
        String str;
        zzab();
        zzch();
        int i16 = 100;
        int i17 = 0;
        while (i17 < 1001 && i16 == 100) {
            ArrayList arrayList = new ArrayList();
            List<AbstractSafeParcelable> listZzp = zzfz().zzp(100);
            if (listZzp != null) {
                arrayList.addAll(listZzp);
                size = listZzp.size();
            } else {
                size = 0;
            }
            if (abstractSafeParcelable != null && size < 100) {
                arrayList.add(abstractSafeParcelable);
            }
            int size2 = arrayList.size();
            int i18 = 0;
            while (i18 < size2) {
                Object obj = arrayList.get(i18);
                i18++;
                AbstractSafeParcelable abstractSafeParcelable2 = (AbstractSafeParcelable) obj;
                if (abstractSafeParcelable2 instanceof zzeu) {
                    try {
                        zzeyVar.zza((zzeu) abstractSafeParcelable2, zzdzVar);
                    } catch (RemoteException e16) {
                        e = e16;
                        zzfiVarZzim = zzge().zzim();
                        str = "Failed to send event to the service";
                        zzfiVarZzim.zzg(str, e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzjx) {
                    try {
                        zzeyVar.zza((zzjx) abstractSafeParcelable2, zzdzVar);
                    } catch (RemoteException e17) {
                        e = e17;
                        zzfiVarZzim = zzge().zzim();
                        str = "Failed to send attribute to the service";
                        zzfiVarZzim.zzg(str, e);
                    }
                } else if (abstractSafeParcelable2 instanceof zzed) {
                    try {
                        zzeyVar.zza((zzed) abstractSafeParcelable2, zzdzVar);
                    } catch (RemoteException e18) {
                        e = e18;
                        zzfiVarZzim = zzge().zzim();
                        str = "Failed to send conditional property to the service";
                        zzfiVarZzim.zzg(str, e);
                    }
                } else {
                    zzge().zzim().log("Discarding data. Unrecognized parcel type.");
                }
            }
            i17++;
            i16 = size;
        }
    }

    public final void zzb(zzjx zzjxVar) {
        zzab();
        zzch();
        zzf(new zziu(this, zzfz().zza(zzjxVar), zzjxVar, zzk(true)));
    }

    public final void zza(AtomicReference<String> atomicReference) {
        zzab();
        zzch();
        zzf(new zzil(this, atomicReference, zzk(false)));
    }

    public final void zza(AtomicReference<List<zzed>> atomicReference, String str, String str2, String str3) {
        zzab();
        zzch();
        zzf(new zzis(this, atomicReference, str, str2, str3, zzk(false)));
    }

    public final void zza(AtomicReference<List<zzjx>> atomicReference, String str, String str2, String str3, boolean z16) {
        zzab();
        zzch();
        zzf(new zzit(this, atomicReference, str, str2, str3, z16, zzk(false)));
    }

    public final void zza(AtomicReference<List<zzjx>> atomicReference, boolean z16) {
        zzab();
        zzch();
        zzf(new zziv(this, atomicReference, zzk(false), z16));
    }
}
