package rs1;

import android.content.Context;
import hx.w1;

/* loaded from: classes6.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f348945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1 f348946e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ js1.m f348947f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f348948g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f348949h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f348950i;

    public o(Context context, w1 w1Var, js1.m mVar, String str, String str2, int i16) {
        this.f348945d = context;
        this.f348946e = w1Var;
        this.f348947f = mVar;
        this.f348948g = str;
        this.f348949h = str2;
        this.f348950i = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f348945d;
        w1 w1Var = this.f348946e;
        js1.m mVar = this.f348947f;
        js1.e app_info = mVar.f283864f;
        kotlin.jvm.internal.o.f(app_info, "app_info");
        s.a(context, w1Var, app_info, this.f348948g, mVar.f283863e, this.f348949h, this.f348950i);
    }
}
