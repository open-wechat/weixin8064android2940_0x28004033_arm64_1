package com.tencent.mm.plugin.appbrand.jsapi.profile;

import android.content.Intent;
import com.google.android.gms.common.Scopes;

/* loaded from: classes.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77888d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f77889e;

    public a(com.tencent.mm.plugin.appbrand.jsapi.l lVar, Intent intent) {
        this.f77888d = lVar;
        this.f77889e = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oq4.l.j(this.f77888d.getContext(), Scopes.PROFILE, ".ui.ContactInfoUI", this.f77889e, null);
    }
}
