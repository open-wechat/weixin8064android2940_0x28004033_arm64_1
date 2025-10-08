package m42;

import com.tencent.mm.autogen.mmdata.rpt.RedDotFeatureLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f302449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f302450e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w1 f302451f;

    public z0(g1 g1Var, String str, w1 w1Var) {
        this.f302449d = g1Var;
        this.f302450e = str;
        this.f302451f = w1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g1 g1Var = this.f302449d;
        RedDotFeatureLogStruct redDotFeatureLogStruct = g1Var.f302303x;
        if (redDotFeatureLogStruct != null) {
            String str = this.f302450e;
            w1 w1Var = this.f302451f;
            q qVarF = g1Var.f();
            g gVarA = g.f302266e.a(str);
            int i16 = w1Var.f302420d;
            qVarF.getClass();
            JSONObject jSONObject = new JSONObject();
            List<g> labelBusiness = qVarF.f302380h;
            kotlin.jvm.internal.o.f(labelBusiness, "labelBusiness");
            synchronized (labelBusiness) {
                for (g gVar : labelBusiness) {
                    jSONObject.put(String.valueOf(gVar.f302278d), gVar == gVarA ? i16 : 0);
                }
            }
            redDotFeatureLogStruct.f56981d = redDotFeatureLogStruct.b("label_info", l1.e(jSONObject), true);
            redDotFeatureLogStruct.k();
        } else {
            m2.e("FinderKaraInfoManager", "report but pendingReportData is null!", null);
        }
        this.f302449d.f302303x = null;
    }
}
