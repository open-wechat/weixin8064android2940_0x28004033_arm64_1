package com.tencent.mm.ui.mmfb.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class i extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f196060a;

    public i(l lVar) {
        this.f196060a = lVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra(l.f196062f);
        m2.j("MicroMsg.FacebookLoginUI", "data = %s, action = %s.", stringExtra, intent.getAction());
        Bundle bundle = new Bundle();
        if (l.f196068l.equals(intent.getAction()) && stringExtra != null && stringExtra.startsWith("fb290293790992170://authorize")) {
            Bundle bundleE = l.e(stringExtra);
            bundle.putString("access_token", bundleE.getString("access_token"));
            try {
                bundle.putLong("data_access_expiration_time", Long.parseLong(bundleE.getString("data_access_expiration_time")) * 1000);
                m2.j("MicroMsg.FacebookLoginUI", "DATAACCESSEXPIRATIONTIME = %s", Long.valueOf(bundle.getLong("data_access_expiration_time")));
            } catch (Exception unused) {
            }
            bundle.putString("expires_in", bundleE.getString("expires_in"));
            bundle.putString("service_disabled", bundleE.getString("service_disabled"));
            k kVar = this.f196060a.f196076d;
            if (kVar != null) {
                ((j) kVar).b(bundle);
            }
        }
    }
}
