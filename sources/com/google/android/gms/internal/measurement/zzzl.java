package com.google.android.gms.internal.measurement;

import com.google.protobuf.v4;

/* loaded from: classes11.dex */
final class zzzl {
    private static final zzzj<?> zzbrq = new zzzk();
    private static final zzzj<?> zzbrr = zztf();

    private static zzzj<?> zztf() {
        try {
            int i16 = v4.f27227b;
            return (zzzj) v4.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static zzzj<?> zztg() {
        return zzbrq;
    }

    public static zzzj<?> zzth() {
        zzzj<?> zzzjVar = zzbrr;
        if (zzzjVar != null) {
            return zzzjVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
