package h64;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.appbrand.service.r5;
import nt0.kc;

/* loaded from: classes8.dex */
public final class i1 extends s44.o0 {

    /* renamed from: c */
    public final /* synthetic */ k1 f259441c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(String str, k1 k1Var) {
        super(str);
        this.f259441c = k1Var;
    }

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        String string;
        String string2;
        e64.j0 j0Var = this.f351847b;
        if (j0Var == null || !kotlin.jvm.internal.o.b(j0Var.f219189d, "12")) {
            return false;
        }
        String str = "";
        if (bundle == null || (string = bundle.getString("textStatusModelInfoStr")) == null) {
            string = "";
        }
        if (bundle != null && (string2 = bundle.getString("clickTagName")) != null) {
            str = string2;
        }
        this.f259441c.getClass();
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = "gh_390359b3fd13@app";
        w0Var.f275967k = 1190;
        w0Var.f275954c = kotlin.jvm.internal.o.b(v55.c1.f378898a.d(v55.y.RepairerConfig_TextStatus_UsePreviewMiniApp_Int, 0), 1) ? 2 : 0;
        w0Var.f275965i = new j1(string, str);
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(context, w0Var);
        return true;
    }

    @Override // s44.o0
    public boolean j() {
        return false;
    }

    @Override // s44.o0
    public void m(String str, e64.j0 j0Var) {
        super.m(str, j0Var);
        this.f259441c.getClass();
        ((h4) bv4.n0.c(h4.class)).ng(r5.F);
        long jC = kc.c();
        if (Math.abs(jC - k1.f259448d) > 3600000) {
            ((m5) bv4.n0.c(m5.class)).t7("gh_390359b3fd13@app", 0);
            k1.f259448d = jC;
        }
    }

    @Override // s44.o0
    public void n() {
    }
}
