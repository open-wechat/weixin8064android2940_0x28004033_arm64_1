package v41;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.h4;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;

/* loaded from: classes6.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ t8 f378261d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.q f378262e;

    /* renamed from: f */
    public final /* synthetic */ String f378263f;

    public s(t8 t8Var, kotlinx.coroutines.q qVar, String str) {
        this.f378261d = t8Var;
        this.f378262e = qVar;
        this.f378263f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t8 t8Var = this.f378261d;
        int i16 = t8Var.getRuntime().i0().f258269g;
        int pageCount = t8Var.getRuntime().d0().getPageCount();
        kotlinx.coroutines.q qVar = this.f378262e;
        if (pageCount < i16) {
            g3 g3VarD0 = t8Var.getRuntime().d0();
            g3VarD0.getClass();
            g3VarD0.d0(new h4(g3VarD0, this.f378263f, null));
            ((kotlinx.coroutines.r) qVar).r(f0.f319900a, null);
            return;
        }
        m2.j("Luggage.JsApiOpenChatTool", "page limit exceeded: " + i16, null);
        Result.Companion companion = Result.INSTANCE;
        ((kotlinx.coroutines.r) qVar).resumeWith(Result.m311constructorimpl(ResultKt.createFailure(new c(new f51.d(-1, "page limit exceeded: " + i16)))));
    }
}
