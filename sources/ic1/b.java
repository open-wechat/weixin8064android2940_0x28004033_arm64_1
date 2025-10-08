package ic1;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.tipsmsg.AppBrandOnGetTipsMsg;
import com.tencent.mm.plugin.appbrand.tipsmsg.TipsMsgInfo;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes8.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AppBrandOnGetTipsMsg f269239d;

    /* renamed from: e */
    public final /* synthetic */ k6 f269240e;

    public b(AppBrandOnGetTipsMsg appBrandOnGetTipsMsg, k6 k6Var) {
        this.f269239d = appBrandOnGetTipsMsg;
        this.f269240e = k6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TipsMsgInfo tipsMsgInfo;
        if (!this.f269239d.f84017g) {
            c cVar = new c();
            c0 c0Var = (c0) this.f269240e.f70473p;
            kotlin.jvm.internal.o.f(c0Var, "getService(...)");
            cVar.x(c0Var, this.f269239d.f84016f);
            return;
        }
        if (((c0) this.f269240e.f70473p).getAppState() == r11.b.FOREGROUND) {
            c cVar2 = new c();
            c0 c0Var2 = (c0) this.f269240e.f70473p;
            kotlin.jvm.internal.o.f(c0Var2, "getService(...)");
            cVar2.x(c0Var2, this.f269239d.f84016f);
            return;
        }
        ArrayList arrayList = this.f269239d.f84016f;
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList == null || (tipsMsgInfo = (TipsMsgInfo) n0.V(arrayList)) == null) {
            return;
        }
        m.c(tipsMsgInfo);
    }
}
