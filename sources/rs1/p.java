package rs1;

import android.content.Context;
import hx.w1;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f348951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f348952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ js1.m f348953f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f348954g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f348955h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f348956i;

    public p(Context context, w1 w1Var, js1.m mVar, String str, String str2, int i16) {
        this.f348951d = context;
        this.f348952e = w1Var;
        this.f348953f = mVar;
        this.f348954g = str;
        this.f348955h = str2;
        this.f348956i = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f348951d;
        w1 w1Var = this.f348952e;
        js1.e app_info = this.f348953f.f283864f;
        kotlin.jvm.internal.o.f(app_info, "app_info");
        s.a(context, w1Var, app_info, this.f348954g, null, this.f348955h, this.f348956i);
    }
}
