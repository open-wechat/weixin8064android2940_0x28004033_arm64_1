package com.google.android.gms.internal.measurement;

import com.google.protobuf.q4;

/* loaded from: classes11.dex */
final class zzzh {
    private static final Class<?> zzbrl = zztb();

    private static final zzzi zzfj(String str) {
        return (zzzi) zzbrl.getDeclaredMethod(str, new Class[0]).invoke(null, new Object[0]);
    }

    private static Class<?> zztb() {
        try {
            q4 q4Var = q4.f27062e;
            return q4.class;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static zzzi zztc() {
        if (zzbrl != null) {
            try {
                return zzfj("getEmptyRegistry");
            } catch (Exception unused) {
            }
        }
        return zzzi.zzbro;
    }
}
