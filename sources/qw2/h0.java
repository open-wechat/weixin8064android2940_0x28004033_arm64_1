package qw2;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.k6;

/* loaded from: classes8.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f340605d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f340606e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f340607f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f340608g;

    public h0(k6 k6Var, Context context, String str, int i16) {
        this.f340605d = k6Var;
        this.f340606e = context;
        this.f340607f = str;
        this.f340608g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((com.tencent.mm.plugin.appbrand.jsruntime.f0) ((com.tencent.mm.plugin.appbrand.service.c0) this.f340605d.f70473p).getF139120e().r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)).post(new g0(this.f340605d, this.f340606e, this.f340607f, this.f340608g));
    }
}
