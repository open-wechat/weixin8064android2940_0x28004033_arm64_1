package qe;

import android.content.Context;

/* loaded from: classes6.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f335811d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f335812e;

    public e(Context context, com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f335811d = context;
        this.f335812e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(this.f335811d, "renderer: webview", 0).show();
        this.f335812e.T1().O();
    }
}
