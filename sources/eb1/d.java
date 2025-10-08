package eb1;

import android.content.DialogInterface;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class d implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f220056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f220057e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wd1.b f220058f;

    public d(e eVar, AppBrandRuntime appBrandRuntime, wd1.b bVar) {
        this.f220056d = eVar;
        this.f220057e = appBrandRuntime;
        this.f220058f = bVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.BaseAppBrandPageNavigateBackInterceptor", "keep staying current page", null);
        a aVar = (a) this.f220056d;
        aVar.getClass();
        ge.n runtime = (ge.n) this.f220057e;
        o.g(runtime, "runtime");
        aVar.c(runtime, 3);
        this.f220058f.dismiss();
    }
}
