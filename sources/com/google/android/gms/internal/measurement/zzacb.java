package com.google.android.gms.internal.measurement;

import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
final class zzacb implements Cloneable {
    private Object value;
    private zzabz<?, ?> zzbxe;
    private List<zzacg> zzbxf = new ArrayList();

    private final byte[] toByteArray() throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        byte[] bArr = new byte[zza()];
        zza(zzabw.zzj(bArr));
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzvg, reason: merged with bridge method [inline-methods] */
    public final zzacb clone() throws CloneNotSupportedException {
        Object objClone;
        zzacb zzacbVar = new zzacb();
        try {
            zzacbVar.zzbxe = this.zzbxe;
            List<zzacg> list = this.zzbxf;
            if (list == null) {
                zzacbVar.zzbxf = null;
            } else {
                zzacbVar.zzbxf.addAll(list);
            }
            Object obj = this.value;
            if (obj != null) {
                if (obj instanceof zzace) {
                    objClone = (zzace) ((zzace) obj).clone();
                } else if (obj instanceof byte[]) {
                    objClone = ((byte[]) obj).clone();
                } else {
                    int i16 = 0;
                    if (obj instanceof byte[][]) {
                        byte[][] bArr = (byte[][]) obj;
                        byte[][] bArr2 = new byte[bArr.length][];
                        zzacbVar.value = bArr2;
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
                    } else if (obj instanceof zzace[]) {
                        zzace[] zzaceVarArr = (zzace[]) obj;
                        zzace[] zzaceVarArr2 = new zzace[zzaceVarArr.length];
                        zzacbVar.value = zzaceVarArr2;
                        while (i16 < zzaceVarArr.length) {
                            zzaceVarArr2[i16] = (zzace) zzaceVarArr[i16].clone();
                            i16++;
                        }
                    }
                }
                zzacbVar.value = objClone;
            }
            return zzacbVar;
        } catch (CloneNotSupportedException e16) {
            throw new AssertionError(e16);
        }
    }

    public final boolean equals(Object obj) {
        List<zzacg> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzacb)) {
            return false;
        }
        zzacb zzacbVar = (zzacb) obj;
        if (this.value == null || zzacbVar.value == null) {
            List<zzacg> list2 = this.zzbxf;
            if (list2 != null && (list = zzacbVar.zzbxf) != null) {
                return list2.equals(list);
            }
            try {
                return Arrays.equals(toByteArray(), zzacbVar.toByteArray());
            } catch (IOException e16) {
                throw new IllegalStateException(e16);
            }
        }
        zzabz<?, ?> zzabzVar = this.zzbxe;
        if (zzabzVar != zzacbVar.zzbxe) {
            return false;
        }
        if (!zzabzVar.zzbwx.isArray()) {
            return this.value.equals(zzacbVar.value);
        }
        Object obj2 = this.value;
        return obj2 instanceof byte[] ? Arrays.equals((byte[]) obj2, (byte[]) zzacbVar.value) : obj2 instanceof int[] ? Arrays.equals((int[]) obj2, (int[]) zzacbVar.value) : obj2 instanceof long[] ? Arrays.equals((long[]) obj2, (long[]) zzacbVar.value) : obj2 instanceof float[] ? Arrays.equals((float[]) obj2, (float[]) zzacbVar.value) : obj2 instanceof double[] ? Arrays.equals((double[]) obj2, (double[]) zzacbVar.value) : obj2 instanceof boolean[] ? Arrays.equals((boolean[]) obj2, (boolean[]) zzacbVar.value) : Arrays.deepEquals((Object[]) obj2, (Object[]) zzacbVar.value);
    }

    public final int hashCode() {
        try {
            return Arrays.hashCode(toByteArray()) + u5.CTRL_INDEX;
        } catch (IOException e16) {
            throw new IllegalStateException(e16);
        }
    }

    public final int zza() {
        Object obj = this.value;
        if (obj == null) {
            int iZzas = 0;
            for (zzacg zzacgVar : this.zzbxf) {
                iZzas += zzabw.zzas(zzacgVar.tag) + 0 + zzacgVar.zzbrc.length;
            }
            return iZzas;
        }
        zzabz<?, ?> zzabzVar = this.zzbxe;
        if (!zzabzVar.zzbwy) {
            return zzabzVar.zzv(obj);
        }
        int length = Array.getLength(obj);
        int iZzv = 0;
        for (int i16 = 0; i16 < length; i16++) {
            if (Array.get(obj, i16) != null) {
                iZzv += zzabzVar.zzv(Array.get(obj, i16));
            }
        }
        return iZzv;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T zzb(zzabz<?, T> zzabzVar) {
        if (this.value == null) {
            this.zzbxe = zzabzVar;
            this.value = zzabzVar.zzi(this.zzbxf);
            this.zzbxf = null;
        } else if (!this.zzbxe.equals(zzabzVar)) {
            throw new IllegalStateException("Tried to getExtension with a different Extension.");
        }
        return (T) this.value;
    }

    public final void zza(zzabw zzabwVar) throws zzabx, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Object obj = this.value;
        if (obj == null) {
            for (zzacg zzacgVar : this.zzbxf) {
                zzabwVar.zzar(zzacgVar.tag);
                zzabwVar.zzk(zzacgVar.zzbrc);
            }
            return;
        }
        zzabz<?, ?> zzabzVar = this.zzbxe;
        if (!zzabzVar.zzbwy) {
            zzabzVar.zza(obj, zzabwVar);
            return;
        }
        int length = Array.getLength(obj);
        for (int i16 = 0; i16 < length; i16++) {
            Object obj2 = Array.get(obj, i16);
            if (obj2 != null) {
                zzabzVar.zza(obj2, zzabwVar);
            }
        }
    }

    public final void zza(zzacg zzacgVar) throws zzacd, ArrayIndexOutOfBoundsException, IllegalArgumentException {
        Object objZzi;
        List<zzacg> list = this.zzbxf;
        if (list != null) {
            list.add(zzacgVar);
            return;
        }
        Object obj = this.value;
        if (obj instanceof zzace) {
            byte[] bArr = zzacgVar.zzbrc;
            zzabv zzabvVarZza = zzabv.zza(bArr, 0, bArr.length);
            int iZzuy = zzabvVarZza.zzuy();
            if (iZzuy != bArr.length - zzabw.zzao(iZzuy)) {
                throw zzacd.zzvh();
            }
            objZzi = ((zzace) this.value).zzb(zzabvVarZza);
        } else if (obj instanceof zzace[]) {
            zzace[] zzaceVarArr = (zzace[]) this.zzbxe.zzi(Collections.singletonList(zzacgVar));
            zzace[] zzaceVarArr2 = (zzace[]) this.value;
            zzace[] zzaceVarArr3 = (zzace[]) Arrays.copyOf(zzaceVarArr2, zzaceVarArr2.length + zzaceVarArr.length);
            System.arraycopy(zzaceVarArr, 0, zzaceVarArr3, zzaceVarArr2.length, zzaceVarArr.length);
            objZzi = zzaceVarArr3;
        } else {
            objZzi = this.zzbxe.zzi(Collections.singletonList(zzacgVar));
        }
        this.zzbxe = this.zzbxe;
        this.value = objZzi;
        this.zzbxf = null;
    }
}
