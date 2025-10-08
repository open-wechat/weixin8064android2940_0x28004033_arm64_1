package cm4;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.h0;

/* loaded from: classes6.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f25305d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f25306e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f25307f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f25308g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f25309h;

    public a0(h0 h0Var, kotlin.jvm.internal.c0 c0Var, String str, String str2, j jVar) {
        this.f25305d = h0Var;
        this.f25306e = c0Var;
        this.f25307f = str;
        this.f25308g = str2;
        this.f25309h = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.plugin.wepkg.event.h.b((com.tencent.mm.plugin.wepkg.event.c) this.f25305d.f292782d);
        d0 d0Var = d0.f25321a;
        Object obj = d0.f25322b;
        kotlin.jvm.internal.c0 c0Var = this.f25306e;
        String str = this.f25307f;
        String str2 = this.f25308g;
        j jVar = this.f25309h;
        synchronized (obj) {
            if (!c0Var.f292771d) {
                m2.e("MicroMsg.WePkgUpdateManager", "gamelog.webpkg, fetchLastLitePkg ,download time out pkgId = " + str + " appId = " + str2, null);
                c0Var.f292771d = true;
                jVar.a("download time out");
            }
        }
    }
}
