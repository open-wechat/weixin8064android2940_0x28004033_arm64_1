package c41;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.base.ReportSubmitFormTask;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.gf;

/* loaded from: classes4.dex */
public class o implements h3 {

    /* renamed from: d */
    public final /* synthetic */ gf f19510d;

    /* renamed from: e */
    public final /* synthetic */ ReportSubmitFormTask f19511e;

    public o(ReportSubmitFormTask reportSubmitFormTask, gf gfVar) {
        this.f19511e = reportSubmitFormTask;
        this.f19510d = gfVar;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            return 0;
        }
        synchronized (this.f19511e.getClass()) {
            ReportSubmitFormTask.x(this.f19511e, this.f19510d.f399851d);
        }
        m2.e("MicroMsg.ReportSubmitFormTask", "Error: %d, %d", Integer.valueOf(i16), Integer.valueOf(i17));
        return 0;
    }
}
