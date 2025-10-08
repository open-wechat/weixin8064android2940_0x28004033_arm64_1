package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes11.dex */
final class zzaat {
    private static final zzaat zzbtq = new zzaat();
    private final zzaaw zzbtr;
    private final ConcurrentMap<Class<?>, zzaav<?>> zzbts = new ConcurrentHashMap();

    private zzaat() {
        String[] strArr = {"com.google.protobuf.AndroidProto3SchemaFactory"};
        zzaaw zzaawVarZzfl = null;
        for (int i16 = 0; i16 <= 0; i16++) {
            zzaawVarZzfl = zzfl(strArr[0]);
            if (zzaawVarZzfl != null) {
                break;
            }
        }
        this.zzbtr = zzaawVarZzfl == null ? new zzaad() : zzaawVarZzfl;
    }

    private static zzaaw zzfl(String str) {
        try {
            return (zzaaw) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static zzaat zzud() {
        return zzbtq;
    }

    public final <T> zzaav<T> zzt(T t16) {
        Class<?> cls = t16.getClass();
        zzzr.zza(cls, "messageType");
        zzaav<T> zzaavVar = (zzaav) this.zzbts.get(cls);
        if (zzaavVar != null) {
            return zzaavVar;
        }
        zzaav<T> zzaavVarZzg = this.zzbtr.zzg(cls);
        zzzr.zza(cls, "messageType");
        zzzr.zza(zzaavVarZzg, "schema");
        zzaav<T> zzaavVar2 = (zzaav) this.zzbts.putIfAbsent(cls, zzaavVarZzg);
        return zzaavVar2 != null ? zzaavVar2 : zzaavVarZzg;
    }
}
