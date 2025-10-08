package ay0;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.io.UnsupportedEncodingException;
import kotlin.jvm.internal.o;
import lx0.l;
import mx0.y;
import nt0.g9;
import nx0.g1;
import nx0.q0;
import on0.f;
import ox0.t1;

/* loaded from: classes7.dex */
public final class a implements so4.a {
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) throws UnsupportedEncodingException {
        if (strArr != null && o.b("//im", strArr[0]) && o.b("clearContact", strArr[1])) {
            ((t1) ((y) n0.c(y.class))).getClass();
            nx0.n0 n0Var = nx0.n0.f315064a;
            q0 q0VarGa = ((l) n0.c(l.class)).ga();
            if (q0VarGa != null) {
                q0VarGa.f315072d.delete("OpenIMKefuContact", "", new String[0]);
            }
            ((f) nx0.n0.f315065b.f315045a).clear();
            ((f) nx0.n0.f315066c).clear();
            return true;
        }
        if (strArr == null || !o.b("//im", strArr[0]) || !o.b("testCard", strArr[1])) {
            if (strArr == null || !o.b("//im", strArr[0]) || !o.b("confirm", strArr[1])) {
                return false;
            }
            x8.O(strArr[2], 3);
            g1 g1Var = g1.f315038d;
            g1 g1Var2 = g1.f315038d;
            return true;
        }
        y yVar = (y) n0.c(y.class);
        int i16 = x8.D1(strArr[2], 0) == 1 ? 1 : 0;
        t1 t1Var = (t1) yVar;
        t1Var.getClass();
        m2.j("MicroMsg.OpenIMKefuService", "testNameCard %s", str);
        if (!(str == null || str.length() == 0)) {
            i8 i8Var = new i8();
            i8Var.G1(str);
            i8Var.p1(i16 ^ 1);
            i8Var.C1(i16 != 0 ? 3 : 2);
            i8Var.setType(67);
            i8Var.h1(g9.p());
            i8Var.g1("<msg username=\"25984993900277866@kefu.openim\" nickname=\"\u6d4b\u8bd5\u7528\u5ba2\u670d\" sex=\"1\" bigheadimgurl=\"https://wwcdn.weixin.qq.com/node/wework/images/avatar4.c4b5b964d6.png\" smallheadimgurl=\"https://wwcdn.weixin.qq.com/node/wework/images/avatar4.c4b5b964d6.png\" openimappid=\"3552365301\" openimdesc=\"\u817e\u8baf\" openimdescicon=\"https://wwcdn.weixin.qq.com/node/wework/images/uncert21.png\" ticket=\"test_ticket\" />");
            m2.j("MicroMsg.OpenIMKefuService", "testNameCard xml: %s", i8Var.j());
            if (i16 != 0) {
                g9.x(i8Var);
            } else {
                t1Var.sa(str, i8Var.j());
            }
            com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
            q0Var.f66410a = "25984993900277866@kefu.openim";
            q0Var.f66411b = 3;
            q0Var.f66415f = 1;
            q0Var.f66414e = "https://wwcdn.weixin.qq.com/node/wework/images/avatar4.c4b5b964d6.png";
            q0Var.f66413d = "https://wwcdn.weixin.qq.com/node/wework/images/avatar4.c4b5b964d6.png";
            q0Var.f66418i = -1;
            b1.ma().x0(q0Var);
        }
        return true;
    }
}
