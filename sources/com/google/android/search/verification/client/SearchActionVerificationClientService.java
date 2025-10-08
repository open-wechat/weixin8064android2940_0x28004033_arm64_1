package com.google.android.search.verification.client;

import android.app.IntentService;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.common.internal.GmsIntents;
import ia.c;
import ja.a;

/* loaded from: classes8.dex */
public abstract class SearchActionVerificationClientService extends IntentService {

    /* renamed from: d */
    public final boolean f26267d;

    /* renamed from: e */
    public final long f26268e;

    /* renamed from: f */
    public final Intent f26269f;

    /* renamed from: g */
    public a f26270g;

    /* renamed from: h */
    public c f26271h;

    public SearchActionVerificationClientService() {
        super("SearchActionVerificationClientService");
        this.f26269f = new Intent("com.google.android.googlequicksearchbox.SEARCH_ACTION_VERIFICATION_SERVICE").setPackage(GmsIntents.GOOGLE_NOW_PACKAGE_NAME);
        this.f26271h = null;
        this.f26267d = !"user".equals(Build.TYPE);
        this.f26268e = 1000L;
    }

    public abstract boolean a(Intent intent, boolean z16, Bundle bundle);

    @Override // android.app.IntentService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        a aVar = new a(this);
        this.f26270g = aVar;
        bindService(this.f26269f, aVar, 1);
    }

    @Override // android.app.IntentService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        unbindService(this.f26270g);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0051  */
    @Override // android.app.IntentService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onHandleIntent(android.content.Intent r14) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 337
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.search.verification.client.SearchActionVerificationClientService.onHandleIntent(android.content.Intent):void");
    }
}
