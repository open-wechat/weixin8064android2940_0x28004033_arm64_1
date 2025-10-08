package com.google.android.gms.internal.measurement;

import com.google.protobuf.m4;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class zzzi {
    private static volatile boolean zzbrm;
    private static final Class<?> zzbrn = zztd();
    static final zzzi zzbro = new zzzi(true);
    private final Map<Object, Object> zzbrp;

    public zzzi() {
        this.zzbrp = new HashMap();
    }

    private static Class<?> zztd() {
        return m4.class;
    }

    public static zzzi zzte() {
        return zzzh.zztc();
    }

    private zzzi(boolean z16) {
        this.zzbrp = Collections.emptyMap();
    }
}
