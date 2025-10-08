package com.google.android.gms.common.server.response;

import com.google.android.gms.common.server.response.FastParser;
import java.io.BufferedReader;

/* loaded from: classes11.dex */
final class zzc implements FastParser.zza<Float> {
    @Override // com.google.android.gms.common.server.response.FastParser.zza
    public final /* synthetic */ Float zzh(FastParser fastParser, BufferedReader bufferedReader) {
        return Float.valueOf(fastParser.zzg(bufferedReader));
    }
}
