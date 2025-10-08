package com.tencent.mm.plugin.account.model;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import vz0.a;

@Deprecated
/* loaded from: classes9.dex */
public class AccountAuthenticatorService extends Service {

    /* renamed from: d, reason: collision with root package name */
    public static a f68956d;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent == null || intent.getAction() == null || !intent.getAction().equals("android.accounts.AccountAuthenticator")) {
            return null;
        }
        if (f68956d == null) {
            f68956d = new a(this);
        }
        return f68956d.getIBinder();
    }
}
