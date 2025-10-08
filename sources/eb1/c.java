package eb1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f220052d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f220053e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f220054f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wd1.b f220055g;

    public c(e eVar, Runnable runnable, AppBrandRuntime appBrandRuntime, wd1.b bVar) {
        this.f220052d = eVar;
        this.f220053e = runnable;
        this.f220054f = appBrandRuntime;
        this.f220055g = bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        Runnable runnable = this.f220053e;
        if (runnable != null) {
            runnable.run();
        }
        m2.j("MicroMsg.BaseAppBrandPageNavigateBackInterceptor", "dialog confirm to navigate back", null);
        a aVar = (a) this.f220052d;
        aVar.getClass();
        ge.n runtime = (ge.n) this.f220054f;
        o.g(runtime, "runtime");
        aVar.c(runtime, 2);
        this.f220055g.dismiss();
    }
}
