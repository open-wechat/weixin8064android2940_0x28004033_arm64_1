package h61;

import android.util.SparseIntArray;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.we5;

/* loaded from: classes8.dex */
public class g implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ x f259228a;

    /* renamed from: b */
    public final /* synthetic */ int f259229b;

    /* renamed from: c */
    public final /* synthetic */ String f259230c;

    /* renamed from: d */
    public final /* synthetic */ h f259231d;

    public g(h hVar, x xVar, int i16, String str) {
        this.f259231d = hVar;
        this.f259228a = xVar;
        this.f259229b = i16;
        this.f259230c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        we5 we5Var = (we5) obj;
        if (we5Var == null) {
            m2.e("Luggage.JsApiReportPageData", "reportwxaappexpose cgi failed, null response", null);
            this.f259228a.a(this.f259229b, this.f259231d.o("fail:cgi fail"));
        } else {
            int i16 = we5Var.BaseResponse.f403044d;
            if (i16 != 0) {
                m2.e("Luggage.JsApiReportPageData", "reportwxaappexpose cgi failed, errCode = %d, errMsg = %s", Integer.valueOf(i16), we5Var.BaseResponse.f403045e);
                this.f259228a.a(this.f259229b, this.f259231d.o("fail:cgi fail"));
            } else {
                String str = this.f259230c;
                int i17 = we5Var.f413314d;
                SparseIntArray sparseIntArray = d.f259224a;
                if (!x8.K0(str)) {
                    SparseIntArray sparseIntArray2 = d.f259224a;
                    synchronized (sparseIntArray2) {
                        sparseIntArray2.put(str.hashCode(), i17);
                    }
                }
                this.f259228a.a(this.f259229b, this.f259231d.o("ok"));
            }
        }
        return null;
    }
}
