package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.bi5;

/* loaded from: classes8.dex */
public class z0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ p5 f429068a;

    /* renamed from: b */
    public final /* synthetic */ int f429069b;

    /* renamed from: c */
    public final /* synthetic */ a1 f429070c;

    public z0(a1 a1Var, p5 p5Var, int i16) {
        this.f429070c = a1Var;
        this.f429068a = p5Var;
        this.f429069b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        bi5 bi5Var = (bi5) obj;
        a1 a1Var = this.f429070c;
        int i16 = this.f429069b;
        p5 p5Var = this.f429068a;
        if (bi5Var == null) {
            m2.e("MicroMsg.JsApiSetUserAutoFillData", "setUserAutoFillData SaveUserAutoFillInfo cgi failed, null response", null);
            p5Var.a(i16, a1Var.o("fail:cgi fail"));
        } else {
            int i17 = bi5Var.BaseResponse.f403044d;
            if (i17 != 0) {
                m2.e("MicroMsg.JsApiSetUserAutoFillData", "setUserAutoFillData SaveUserAutoFillInfo cgi failed, errCode = %d, errMsg = %s", Integer.valueOf(i17), bi5Var.BaseResponse.f403045e);
                p5Var.a(i16, a1Var.o("fail:cgi fail"));
            } else {
                m2.j("MicroMsg.JsApiSetUserAutoFillData", "setUserAutoFillData success", null);
                p5Var.a(i16, a1Var.o("ok"));
            }
        }
        return null;
    }
}
