package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzaby;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class zzabz<M extends zzaby<M>, T> {
    public final int tag;
    private final int type;
    protected final Class<T> zzbwx;
    protected final boolean zzbwy;
    private final zzzq<?, ?> zzbwz;

    private zzabz(int i16, Class<T> cls, int i17, boolean z16) {
        this(11, cls, null, 810, false);
    }

    public static <M extends zzaby<M>, T extends zzace> zzabz<M, T> zza(int i16, Class<T> cls, long j16) {
        return new zzabz<>(11, cls, 810, false);
    }

    private final Object zzf(zzabv zzabvVar) {
        Class componentType = this.zzbwy ? this.zzbwx.getComponentType() : this.zzbwx;
        try {
            int i16 = this.type;
            if (i16 == 10) {
                zzace zzaceVar = (zzace) componentType.newInstance();
                zzabvVar.zza(zzaceVar, this.tag >>> 3);
                return zzaceVar;
            }
            if (i16 == 11) {
                zzace zzaceVar2 = (zzace) componentType.newInstance();
                zzabvVar.zza(zzaceVar2);
                return zzaceVar2;
            }
            int i17 = this.type;
            StringBuilder sb6 = new StringBuilder(24);
            sb6.append("Unknown type ");
            sb6.append(i17);
            throw new IllegalArgumentException(sb6.toString());
        } catch (IOException e16) {
            throw new IllegalArgumentException("Error reading extension field", e16);
        } catch (IllegalAccessException e17) {
            String strValueOf = String.valueOf(componentType);
            StringBuilder sb7 = new StringBuilder(strValueOf.length() + 33);
            sb7.append("Error creating instance of class ");
            sb7.append(strValueOf);
            throw new IllegalArgumentException(sb7.toString(), e17);
        } catch (InstantiationException e18) {
            String strValueOf2 = String.valueOf(componentType);
            StringBuilder sb8 = new StringBuilder(strValueOf2.length() + 33);
            sb8.append("Error creating instance of class ");
            sb8.append(strValueOf2);
            throw new IllegalArgumentException(sb8.toString(), e18);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzabz)) {
            return false;
        }
        zzabz zzabzVar = (zzabz) obj;
        return this.type == zzabzVar.type && this.zzbwx == zzabzVar.zzbwx && this.tag == zzabzVar.tag && this.zzbwy == zzabzVar.zzbwy;
    }

    public final int hashCode() {
        return ((((((this.type + 1147) * 31) + this.zzbwx.hashCode()) * 31) + this.tag) * 31) + (this.zzbwy ? 1 : 0);
    }

    public final T zzi(List<zzacg> list) throws ArrayIndexOutOfBoundsException, IllegalArgumentException {
        if (list == null) {
            return null;
        }
        if (!this.zzbwy) {
            if (list.isEmpty()) {
                return null;
            }
            return this.zzbwx.cast(zzf(zzabv.zzi(list.get(list.size() - 1).zzbrc)));
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < list.size(); i16++) {
            byte[] bArr = list.get(i16).zzbrc;
            if (bArr.length != 0) {
                arrayList.add(zzf(zzabv.zzi(bArr)));
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return null;
        }
        Class<T> cls = this.zzbwx;
        T tCast = cls.cast(Array.newInstance(cls.getComponentType(), size));
        for (int i17 = 0; i17 < size; i17++) {
            Array.set(tCast, i17, arrayList.get(i17));
        }
        return tCast;
    }

    public final int zzv(Object obj) {
        int i16 = this.tag >>> 3;
        int i17 = this.type;
        if (i17 == 10) {
            return (zzabw.zzaq(i16) << 1) + ((zzace) obj).zzvm();
        }
        if (i17 == 11) {
            return zzabw.zzb(i16, (zzace) obj);
        }
        int i18 = this.type;
        StringBuilder sb6 = new StringBuilder(24);
        sb6.append("Unknown type ");
        sb6.append(i18);
        throw new IllegalArgumentException(sb6.toString());
    }

    private zzabz(int i16, Class<T> cls, zzzq<?, ?> zzzqVar, int i17, boolean z16) {
        this.type = i16;
        this.zzbwx = cls;
        this.tag = i17;
        this.zzbwy = false;
        this.zzbwz = null;
    }

    public final void zza(Object obj, zzabw zzabwVar) {
        try {
            zzabwVar.zzar(this.tag);
            int i16 = this.type;
            if (i16 == 10) {
                int i17 = this.tag >>> 3;
                ((zzace) obj).zza(zzabwVar);
                zzabwVar.zzg(i17, 4);
            } else {
                if (i16 == 11) {
                    zzabwVar.zzb((zzace) obj);
                    return;
                }
                int i18 = this.type;
                StringBuilder sb6 = new StringBuilder(24);
                sb6.append("Unknown type ");
                sb6.append(i18);
                throw new IllegalArgumentException(sb6.toString());
            }
        } catch (IOException e16) {
            throw new IllegalStateException(e16);
        }
    }
}
