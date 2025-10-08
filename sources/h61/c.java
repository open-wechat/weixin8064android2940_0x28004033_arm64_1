package h61;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.ipc.i0;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.plugin.appbrand.jsapi.op_report.AppBrandOpReportLogic$AppBrandOnOpReportStartEvent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import ym5.l;

/* loaded from: classes8.dex */
public class c implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final i0 f259221a = this;

    /* renamed from: b, reason: collision with root package name */
    public final v0 f259222b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f259223c;

    public c(c0 c0Var) {
        this.f259223c = c0Var;
        b bVar = new b(this);
        this.f259222b = bVar;
        x0.a(c0Var.getAppId(), bVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) {
        if (obj instanceof AppBrandOpReportLogic$AppBrandOnOpReportStartEvent) {
            String str = ((AppBrandOpReportLogic$AppBrandOnOpReportStartEvent) obj).f77606d;
            c0 c0Var = this.f259223c;
            if (l.c(str, c0Var.getAppId())) {
                MMToClientEvent.B(c0Var.getAppId(), this.f259221a);
                x0.e(c0Var.getAppId(), this.f259222b);
                AppBrandRuntime runtime = c0Var.getRuntime();
                if (runtime != null) {
                    t8 t8VarG0 = runtime.g0();
                    e eVar = new e();
                    eVar.u(t8VarG0);
                    eVar.m();
                }
            }
        }
    }
}
