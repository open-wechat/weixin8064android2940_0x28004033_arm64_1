package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzzo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
final class zzzm<FieldDescriptorType extends zzzo<FieldDescriptorType>> {
    private static final zzzm zzbru = new zzzm(true);
    private boolean zzbls;
    private final zzaay<FieldDescriptorType, Object> zzbrs;
    private boolean zzbrt;

    private zzzm() {
        this.zzbrt = false;
        this.zzbrs = zzaay.zzag(16);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:35:0x0011. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:42:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void zza(com.google.android.gms.internal.measurement.zzabp r2, java.lang.Object r3) {
        /*
            com.google.android.gms.internal.measurement.zzzr.checkNotNull(r3)
            int[] r0 = com.google.android.gms.internal.measurement.zzzn.zzbrv
            com.google.android.gms.internal.measurement.zzabu r2 = r2.zzuv()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L41;
                case 2: goto L3e;
                case 3: goto L3b;
                case 4: goto L38;
                case 5: goto L35;
                case 6: goto L32;
                case 7: goto L29;
                case 8: goto L20;
                case 9: goto L15;
                default: goto L14;
            }
        L14:
            goto L44
        L15:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzaal
            if (r2 != 0) goto L43
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzzu
            if (r2 == 0) goto L1e
            goto L43
        L1e:
            r0 = r1
            goto L43
        L20:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L43
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzzs
            if (r2 == 0) goto L1e
            goto L43
        L29:
            boolean r2 = r3 instanceof com.google.android.gms.internal.measurement.zzyw
            if (r2 != 0) goto L43
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L1e
            goto L43
        L32:
            boolean r0 = r3 instanceof java.lang.String
            goto L43
        L35:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L43
        L38:
            boolean r0 = r3 instanceof java.lang.Double
            goto L43
        L3b:
            boolean r0 = r3 instanceof java.lang.Float
            goto L43
        L3e:
            boolean r0 = r3 instanceof java.lang.Long
            goto L43
        L41:
            boolean r0 = r3 instanceof java.lang.Integer
        L43:
            r1 = r0
        L44:
            if (r1 == 0) goto L47
            return
        L47:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzzm.zza(com.google.android.gms.internal.measurement.zzabp, java.lang.Object):void");
    }

    public static <T extends zzzo<T>> zzzm<T> zzti() {
        return zzbru;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() {
        zzzm zzzmVar = new zzzm();
        for (int i16 = 0; i16 < this.zzbrs.zzuj(); i16++) {
            Map.Entry<K, Object> entryZzah = this.zzbrs.zzah(i16);
            zzzmVar.zza((zzzm) entryZzah.getKey(), entryZzah.getValue());
        }
        Iterator it = this.zzbrs.zzuk().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzzmVar.zza((zzzm) entry.getKey(), entry.getValue());
        }
        zzzmVar.zzbrt = this.zzbrt;
        return zzzmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzzm) {
            return this.zzbrs.equals(((zzzm) obj).zzbrs);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzbrs.hashCode();
    }

    public final Iterator<Map.Entry<FieldDescriptorType, Object>> iterator() {
        return this.zzbrt ? new zzzx(this.zzbrs.entrySet().iterator()) : this.zzbrs.entrySet().iterator();
    }

    private zzzm(boolean z16) {
        this.zzbrt = false;
        zzaay<FieldDescriptorType, Object> zzaayVarZzag = zzaay.zzag(0);
        this.zzbrs = zzaayVarZzag;
        if (this.zzbls) {
            return;
        }
        zzaayVarZzag.zzrg();
        this.zzbls = true;
    }

    private final void zza(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.zztk()) {
            zza(fielddescriptortype.zztj(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i16 = 0;
            while (i16 < size) {
                Object obj2 = arrayList.get(i16);
                i16++;
                zza(fielddescriptortype.zztj(), obj2);
            }
            obj = arrayList;
        }
        if (obj instanceof zzzu) {
            this.zzbrt = true;
        }
        this.zzbrs.zza((zzaay<FieldDescriptorType, Object>) fielddescriptortype, (FieldDescriptorType) obj);
    }
}
