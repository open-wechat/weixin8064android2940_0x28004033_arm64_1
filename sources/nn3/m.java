package nn3;

import bv4.n0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import d30.c0;
import java.util.Map;
import p53.t0;
import sn0.g0;

/* loaded from: classes10.dex */
public final class m {

    /* renamed from: a */
    public static final m f312879a = new m();

    public static final void a(s request, long j16, String str, int i16) {
        kotlin.jvm.internal.o.g(request, "request");
        i8 i8VarN = g0.U0.n(str, j16);
        if (i8VarN == null) {
            return;
        }
        ((c30.i) ((c0) n0.c(c0.class))).getClass();
        e0 e0VarN2 = c2.ya().N2(i8VarN.V0(), i8VarN.P0());
        Map mapC = da.c(e0VarN2.f66897v, "msg", null);
        if (mapC == null) {
            m2.e("MicroMsg.AiScanChatImageUtils", "fillImageCDNInfo parse cdnInfo failed. [%s]", e0VarN2.f66897v);
            return;
        }
        boolean z16 = true;
        String str2 = i16 != 1 ? (String) mapC.get(".msg.img.$cdnmidimgurl") : (String) mapC.get(".msg.img.$cdnbigimgurl");
        String str3 = i16 != 1 ? (String) mapC.get(".msg.img.$tpurl") : (String) mapC.get(".msg.img.$tphdurl");
        if (str2 == null) {
            str2 = "";
        }
        request.f312888d = str2;
        String str4 = (String) mapC.get(".msg.img.$aeskey");
        if (str4 == null) {
            str4 = "";
        }
        request.f312889e = str4;
        if (str3 != null && str3.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return;
        }
        kotlin.jvm.internal.o.g(str3, "<set-?>");
        request.f312888d = str3;
        String str5 = (String) mapC.get(".msg.img.$tpauthkey");
        request.f312889e = str5 != null ? str5 : "";
    }

    public final String b(i8 i8Var) {
        if (i8Var == null) {
            return null;
        }
        if (!i8Var.L2() && !i8Var.r2()) {
            return null;
        }
        bv4.m mVarC = n0.c(t0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        String strConcat = t0.P7((t0) mVarC, i8Var, i8Var.I0(), false, 4, null).concat("hd");
        if (y1.g(strConcat)) {
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            strConcat = c2.ya().d1(strConcat);
            kotlin.jvm.internal.o.f(strConcat, "exportToJpgAndGetFullPath(...)");
        }
        m2.j("MicroMsg.AiScanChatImageUtils", "getImagePath hdThumbPath: %s", strConcat);
        if (w6.k(strConcat)) {
            return strConcat;
        }
        return null;
    }
}
