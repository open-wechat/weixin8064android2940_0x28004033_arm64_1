package cm4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f25365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f25366e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f25367f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j f25368g;

    public y(kotlin.jvm.internal.c0 c0Var, String str, String str2, j jVar) {
        this.f25365d = c0Var;
        this.f25366e = str;
        this.f25367f = str2;
        this.f25368g = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f25321a;
        Object obj = d0.f25322b;
        kotlin.jvm.internal.c0 c0Var = this.f25365d;
        String str = this.f25366e;
        String str2 = this.f25367f;
        j jVar = this.f25368g;
        synchronized (obj) {
            if (!c0Var.f292771d) {
                m2.e("MicroMsg.WePkgUpdateManager", "gamelog.webpkg, fetchLastLitePkg ,check time out pkgId = " + str + " appId = " + str2, null);
                c0Var.f292771d = true;
                jVar.a("check time out");
            }
        }
    }
}
