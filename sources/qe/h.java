package qe;

import android.content.Context;

/* loaded from: classes6.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f335817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.b f335818e;

    public h(Context context, com.tencent.luggage.sdk.jsapi.component.b bVar) {
        this.f335817d = context;
        this.f335818e = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(this.f335817d, "renderer: auto", 0).show();
        this.f335818e.T1().O();
    }
}
