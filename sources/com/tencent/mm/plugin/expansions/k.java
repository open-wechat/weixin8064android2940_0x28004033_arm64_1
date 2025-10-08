package com.tencent.mm.plugin.expansions;

import android.os.Bundle;
import android.os.IBinder;
import java.util.concurrent.ExecutorService;

/* loaded from: classes15.dex */
public class k implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f94214a;

    public k(ExpansionsGlobal$CP expansionsGlobal$CP, Bundle bundle) {
        this.f94214a = bundle;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        IBinder binder;
        Integer num = (Integer) obj;
        Bundle bundle = this.f94214a;
        if (bundle != null && (binder = bundle.getBinder("messenger")) != null) {
            j jVar = new j(this, binder, num);
            ExecutorService executorService = i6.m.f267158f;
            i6.n nVar = new i6.n();
            try {
                executorService.execute(new i6.l(null, nVar, jVar));
            } catch (Exception e16) {
                nVar.a(new i6.i(e16));
            }
        }
        return null;
    }
}
