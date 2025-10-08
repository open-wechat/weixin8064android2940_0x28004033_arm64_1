package a51;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import ox0.b2;
import rd5.t0;
import rd5.u0;

/* loaded from: classes7.dex */
public final class c implements b2 {

    /* renamed from: a */
    public boolean f1215a;

    /* renamed from: b */
    public final /* synthetic */ d f1216b;

    /* renamed from: c */
    public final /* synthetic */ l f1217c;

    /* renamed from: d */
    public final /* synthetic */ int f1218d;

    public c(d dVar, l lVar, int i16, ts4.a aVar) {
        this.f1216b = dVar;
        this.f1217c = lVar;
        this.f1218d = i16;
    }

    @Override // ox0.b2
    public void a(Bundle bundle) {
        int i16;
        if (bundle != null && (i16 = bundle.getInt("result_key_action", -1)) >= 0) {
            int i17 = bundle.getInt("result_key_err_code", -1);
            String string = bundle.getString("result_key_err_msg");
            if (string == null) {
                string = "";
            }
            String str = string;
            m2.j("MicroMsg.JsApiOpenCustomerServiceChat", "openCustomerServiceChat onReceiveResult action: " + i16 + ", errCode: " + i17 + ", errMsg: " + str, null);
            d dVar = this.f1216b;
            if (i16 == 2) {
                dVar.F(this.f1217c, this.f1218d, i17, str);
                return;
            }
            if (i16 == 3) {
                u0 u0Var = t0.f344539d;
                b bVar = new b(this.f1216b, this.f1217c, this.f1218d, i17, str);
                long j16 = this.f1215a ? 0L : 1000L;
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(bVar, j16, false);
                return;
            }
            if (i16 == 4) {
                dVar.F(this.f1217c, this.f1218d, i17, str);
                return;
            }
            if (i16 == 5) {
                this.f1215a = true;
            } else if (i16 == 6) {
                dVar.F(this.f1217c, this.f1218d, i17, str);
            } else {
                if (i16 != 8) {
                    return;
                }
                dVar.F(this.f1217c, this.f1218d, i17, str);
            }
        }
    }
}
