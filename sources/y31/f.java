package y31;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.y90;

/* loaded from: classes8.dex */
public class f implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ p5 f428963a;

    /* renamed from: b */
    public final /* synthetic */ int f428964b;

    /* renamed from: c */
    public final /* synthetic */ g f428965c;

    public f(g gVar, p5 p5Var, int i16) {
        this.f428965c = gVar;
        this.f428963a = p5Var;
        this.f428964b = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        y90 y90Var = (y90) obj;
        g gVar = this.f428965c;
        int i16 = this.f428964b;
        p5 p5Var = this.f428963a;
        if (y90Var == null) {
            m2.e("MicroMsg.JsApiDeleteUserAutoFillData", "deleteUserAutoFillData cgi failed, null response", null);
            p5Var.a(i16, gVar.o("fail:cgi fail"));
        } else {
            int i17 = y90Var.BaseResponse.f403044d;
            if (i17 != 0) {
                m2.e("MicroMsg.JsApiDeleteUserAutoFillData", "deleteUserAutoFillData cgi failed, errCode = %d, errMsg = %s", Integer.valueOf(i17), y90Var.BaseResponse.f403045e);
                p5Var.a(i16, gVar.o("fail:cgi fail"));
            } else {
                m2.j("MicroMsg.JsApiDeleteUserAutoFillData", "deleteUserAutoFillData success", null);
                p5Var.a(i16, gVar.o("ok"));
            }
        }
        return null;
    }
}
