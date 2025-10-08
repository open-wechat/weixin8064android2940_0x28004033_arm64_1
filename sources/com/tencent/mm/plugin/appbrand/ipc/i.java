package com.tencent.mm.plugin.appbrand.ipc;

import android.support.v4.os.ResultReceiver;

/* loaded from: classes8.dex */
public class i implements i90.t0 {

    /* renamed from: a */
    public boolean f73997a = false;

    /* renamed from: b */
    public final /* synthetic */ j f73998b;

    public i(j jVar) {
        this.f73998b = jVar;
    }

    @Override // i90.t0
    public void a() {
        b(-2);
        this.f73998b.f73999d.K6(null);
    }

    public final void b(int i16) {
        if (this.f73997a) {
            return;
        }
        this.f73997a = true;
        ResultReceiver resultReceiver = (ResultReceiver) this.f73998b.f73999d.getIntent().getParcelableExtra("key_result_receiver");
        if (resultReceiver != null) {
            resultReceiver.b(i16, null);
        }
    }

    @Override // i90.t0
    public void onSuccess() {
        b(-1);
        this.f73998b.f73999d.K6(null);
    }
}
