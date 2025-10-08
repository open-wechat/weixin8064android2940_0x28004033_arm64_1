package ip1;

import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes9.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final f0 f271817d = new f0();

    public f0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.a e16 = (di5.a) obj;
        kotlin.jvm.internal.o.g(e16, "e");
        String str = (String) e16.invoke();
        m2.e("MicroMsg.XMLTelemetryHelperLog", str, null);
        if (rj.m.b(j1.b().h(), 1000) <= 10) {
            ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
            errorMsgInfoStruct.f53339e = 2662L;
            errorMsgInfoStruct.p("20");
            errorMsgInfoStruct.f53341g = vi.d.e(a3.f181960a).f381907d;
            errorMsgInfoStruct.r(str);
            errorMsgInfoStruct.k();
        }
        return oh5.f0.f319900a;
    }
}
