package com.google.android.gms.internal.measurement;

import com.google.protobuf.b9;

/* loaded from: classes11.dex */
final class zzaas {
    private static final zzaaq zzbto = zzuc();
    private static final zzaaq zzbtp = new zzaar();

    public static zzaaq zzua() {
        return zzbto;
    }

    public static zzaaq zzub() {
        return zzbtp;
    }

    private static zzaaq zzuc() {
        try {
            return (zzaaq) b9.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }
}
