package qe;

import android.content.Context;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f335813d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f335814e;

    public f(Context context, com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f335813d = context;
        this.f335814e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(this.f335813d, "renderer: skyline", 0).show();
        this.f335814e.T1().O();
    }
}
