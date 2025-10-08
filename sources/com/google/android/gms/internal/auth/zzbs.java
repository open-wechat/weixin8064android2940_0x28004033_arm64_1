package com.google.android.gms.internal.auth;

import com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse;
import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;

/* loaded from: classes11.dex */
public abstract class zzbs extends FastSafeParcelableJsonResponse {
    private static String zzhq = "AUTH";

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse
    public byte[] toByteArray() {
        try {
            return toString().getBytes(rv.f32703b);
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }
}
