package com.google.android.gms.internal.wearable;

import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
final class zzq implements Cloneable {
    private Object value;
    private zzo<?, ?> zzhi;
    private List<zzv> zzhj = new ArrayList();

    private final byte[] toByteArray() throws zzm {
        byte[] bArr = new byte[zzg()];
        zza(zzl.zzb(bArr));
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzt, reason: merged with bridge method [inline-methods] */
    public final zzq clone() throws CloneNotSupportedException {
        Object objClone;
        zzq zzqVar = new zzq();
        try {
            zzqVar.zzhi = this.zzhi;
            List<zzv> list = this.zzhj;
            if (list == null) {
                zzqVar.zzhj = null;
            } else {
                zzqVar.zzhj.addAll(list);
            }
            Object obj = this.value;
            if (obj != null) {
                if (obj instanceof zzt) {
                    objClone = (zzt) ((zzt) obj).clone();
                } else if (obj instanceof byte[]) {
                    objClone = ((byte[]) obj).clone();
                } else {
                    int i16 = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        zzqVar.value = bArr2;
                        while (i16 < bArr.length) {
                            bArr2[i16] = (byte[]) bArr[i16].clone();
                            i16++;
                        }
                    } else if (obj instanceof boolean[]) {
                        objClone = ((boolean[]) obj).clone();
                    } else if (obj instanceof int[]) {
                        objClone = ((int[]) obj).clone();
                    } else if (obj instanceof long[]) {
                        objClone = ((long[]) obj).clone();
                    } else if (obj instanceof float[]) {
                        objClone = ((float[]) obj).clone();
                    } else if (obj instanceof double[]) {
                        objClone = ((double[]) obj).clone();
                    } else if (obj instanceof zzt[]) {
                        zzt[] zztVarArr = (zzt[]) obj;
                        zzt[] zztVarArr2 = new zzt[zztVarArr.length];
                        zzqVar.value = zztVarArr2;
                        while (i16 < zztVarArr.length) {
                            zztVarArr2[i16] = (zzt) zztVarArr[i16].clone();
                            i16++;
                        }
                    }
                }
                zzqVar.value = objClone;
            }
            return zzqVar;
        } catch (CloneNotSupportedException e16) {
            throw new AssertionError(e16);
        }
    }

    public final boolean equals(Object obj) {
        List<zzv> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzq)) {
            return false;
        }
        zzq zzqVar = (zzq) obj;
        if (this.value == null || zzqVar.value == null) {
            List<zzv> list2 = this.zzhj;
            if (list2 != null && (list = zzqVar.zzhj) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(toByteArray(), zzqVar.toByteArray());
            } catch (IOException e16) {
                throw new IllegalStateException(e16);
            }
        }
        zzo<?, ?> zzoVar = this.zzhi;
        if (zzoVar != zzqVar.zzhi) {
            return false;
        }
        if (!zzoVar.zzhd.isArray()) {
            return this.value.equals(zzqVar.value);
        }
        Object obj2 = this.value;
        return obj2 instanceof byte[] ? Arrays.equals((byte[]) obj2, (byte[]) zzqVar.value) : obj2 instanceof int[] ? Arrays.equals((int[]) obj2, (int[]) zzqVar.value) : obj2 instanceof long[] ? Arrays.equals((long[]) obj2, (long[]) zzqVar.value) : obj2 instanceof float[] ? Arrays.equals((float[]) obj2, (float[]) zzqVar.value) : obj2 instanceof double[] ? Arrays.equals((double[]) obj2, (double[]) zzqVar.value) : obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) zzqVar.value) : Arrays.deepEquals((Object[]) obj2, (Object[]) zzqVar.value);
    }

    public final int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + u5.CTRL_INDEX;
        } catch (IOException e16) {
            throw new IllegalStateException(e16);
        }
    }

    public final void zza(zzl zzlVar) throws zzm {
        if (this.value != null) {
            throw new NoSuchMethodError();
        }
        for (zzv zzvVar : this.zzhj) {
            zzlVar.zzl(zzvVar.tag);
            zzlVar.zzc(zzvVar.zzhm);
        }
    }

    public final int zzg() {
        if (this.value != null) {
            throw new NoSuchMethodError();
        }
        int iZzm = 0;
        for (zzv zzvVar : this.zzhj) {
            iZzm += zzl.zzm(zzvVar.tag) + 0 + zzvVar.zzhm.length;
        }
        return iZzm;
    }

    public final void zza(zzv zzvVar) throws zzs {
        List<zzv> list = this.zzhj;
        if (list != null) {
            list.add(zzvVar);
            return;
        }
        Object obj = this.value;
        if (!(obj instanceof zzt)) {
            boolean z16 = obj instanceof zzt[];
            Collections.singletonList(zzvVar);
            if (!z16) {
                throw new NoSuchMethodError();
            }
            throw new NoSuchMethodError();
        }
        byte[] bArr = zzvVar.zzhm;
        zzk zzkVarZza = zzk.zza(bArr, 0, bArr.length);
        int iZzk = zzkVarZza.zzk();
        if (iZzk != bArr.length - zzl.zzi(iZzk)) {
            throw zzs.zzu();
        }
        zzt zztVarZza = ((zzt) this.value).zza(zzkVarZza);
        this.zzhi = this.zzhi;
        this.value = zztVarZza;
        this.zzhj = null;
    }
}
