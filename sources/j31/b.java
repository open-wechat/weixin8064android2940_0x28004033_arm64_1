package j31;

import com.tencent.mm.plugin.appbrand.app.AppBrandMixExportLogicService$AppBrandOnStartReportCanvasDataEvent;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.ipc.i0;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public class b implements i0 {

    /* renamed from: a */
    public final /* synthetic */ String f276502a;

    /* renamed from: b */
    public final /* synthetic */ t8 f276503b;

    public b(String str, t8 t8Var) {
        this.f276502a = str;
        this.f276503b = t8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.i0
    public void a(Object obj) {
        if (obj instanceof AppBrandMixExportLogicService$AppBrandOnStartReportCanvasDataEvent) {
            String str = ((AppBrandMixExportLogicService$AppBrandOnStartReportCanvasDataEvent) obj).f70646d;
            String str2 = this.f276502a;
            if (str2.equals(str)) {
                MMToClientEvent.B(str2, this);
                new d().x(this.f276503b, c.BeforeIdentifyQRCode, 0);
            }
        }
    }
}
