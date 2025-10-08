package qe;

import android.content.Context;

/* loaded from: classes6.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f335815d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f335816e;

    public g(Context context, com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f335815d = context;
        this.f335816e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(this.f335815d, "renderer: auto", 0).show();
        this.f335816e.T1().O();
    }
}
