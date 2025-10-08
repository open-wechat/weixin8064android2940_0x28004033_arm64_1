package tc5;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.jsapi.b6;
import gl.d4;

/* loaded from: classes8.dex */
public class k implements sc5.a {
    @Override // sc5.a
    public sc5.f a(Context context) {
        try {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = context.getContentResolver().acquireContentProviderClient(Uri.parse("content://cn.nubia.identity/identity"));
            if (contentProviderClientAcquireContentProviderClient == null) {
                return new sc5.f(null, -10);
            }
            Bundle bundleCall = contentProviderClientAcquireContentProviderClient.call(b6.NAME, null, null);
            contentProviderClientAcquireContentProviderClient.close();
            return bundleCall == null ? new sc5.f(null, -10) : bundleCall.getInt("code", -1) == 0 ? new sc5.f(bundleCall.getString(d4.COL_ID), 0) : new sc5.f(null, -102);
        } catch (Throwable unused) {
            return new sc5.f(null, -306);
        }
    }
}
