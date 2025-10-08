package com.tencent.mm.ui.mmfb.sdk;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Objects;

/* loaded from: classes11.dex */
public class j implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f196061a;

    public j(l lVar) {
        this.f196061a = lVar;
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void b(Bundle bundle) {
        com.tencent.xweb.d.g().flush();
        String string = bundle.getString("access_token");
        l lVar = this.f196061a;
        lVar.g(string);
        String string2 = bundle.getString("expires_in");
        if (string2 != null) {
            lVar.f196074b = string2.equals("0") ? 0L : System.currentTimeMillis() + (x8.E1(string2) * 1000);
        }
        if (bundle.getLong("data_access_expiration_time") > System.currentTimeMillis() / 1000) {
            lVar.f196074b = bundle.getLong("data_access_expiration_time");
        } else {
            m2.j("MicroMsg.FacebookLoginUI", "onComplete, onError, values.getLong(DATAACCESSEXPIRATIONTIME) = " + bundle.getLong("data_access_expiration_time") + ", System.currentTimeMillis() = " + System.currentTimeMillis(), null);
        }
        if (lVar.d()) {
            lVar.f196075c.b(bundle);
        } else {
            lVar.f196075c.d(new n("Failed to receive access token."));
        }
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void c(h hVar) {
        Objects.toString(hVar);
        this.f196061a.f196075c.c(hVar);
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void d(n nVar) {
        Objects.toString(nVar);
        this.f196061a.f196075c.d(nVar);
    }

    @Override // com.tencent.mm.ui.mmfb.sdk.k
    public void onCancel() {
        this.f196061a.f196075c.onCancel();
    }
}
