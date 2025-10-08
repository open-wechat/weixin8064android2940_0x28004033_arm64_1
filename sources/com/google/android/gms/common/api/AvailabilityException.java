package com.google.android.gms.common.api;

import android.text.TextUtils;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.zzh;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import t0.b;
import t0.j;

/* loaded from: classes11.dex */
public class AvailabilityException extends Exception {
    private final b zzcc;

    public AvailabilityException(b bVar) {
        this.zzcc = bVar;
    }

    public ConnectionResult getConnectionResult(GoogleApi<? extends Api.ApiOptions> googleApi) {
        Object objZzm = googleApi.zzm();
        Preconditions.checkArgument(this.zzcc.getOrDefault(objZzm, null) != null, "The given API was not part of the availability request.");
        return (ConnectionResult) this.zzcc.getOrDefault(objZzm, null);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((j) this.zzcc.keySet()).iterator();
        boolean z16 = true;
        while (it.hasNext()) {
            zzh zzhVar = (zzh) it.next();
            ConnectionResult connectionResult = (ConnectionResult) this.zzcc.getOrDefault(zzhVar, null);
            if (connectionResult.isSuccess()) {
                z16 = false;
            }
            String strZzq = zzhVar.zzq();
            String strValueOf = String.valueOf(connectionResult);
            StringBuilder sb6 = new StringBuilder(String.valueOf(strZzq).length() + 2 + strValueOf.length());
            sb6.append(strZzq);
            sb6.append(": ");
            sb6.append(strValueOf);
            arrayList.add(sb6.toString());
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(z16 ? "None of the queried APIs are available. " : "Some of the queried APIs are unavailable. ");
        sb7.append(TextUtils.join("; ", arrayList));
        return sb7.toString();
    }

    public final b zzl() {
        return this.zzcc;
    }
}
