package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class wl implements i90.t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ cm f105148a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Intent f105149b;

    public wl(cm cmVar, Intent intent) {
        this.f105148a = cmVar;
        this.f105149b = intent;
    }

    @Override // i90.t0
    public void a() {
    }

    @Override // i90.t0
    public void onSuccess() throws JSONException {
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).yg(this.f105148a.f101159d, this.f105149b);
    }
}
