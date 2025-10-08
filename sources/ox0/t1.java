package ox0;

import android.database.Cursor;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.p3;
import gl.n8;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import r53.i3;

@cv4.b
/* loaded from: classes7.dex */
public final class t1 extends bv4.w implements mx0.y {
    public boolean aa() {
        Cursor cursorS = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().s(6, new ArrayList(), "opencustomerservicemsg", 1);
        return cursorS != null && cursorS.getCount() > 0;
    }

    public void da(String str, mx0.x xVar) {
        nx0.g1 g1Var = nx0.g1.f315038d;
        m2.j("MicroMsg.OpenIMKefuGetContactService", "closeContact username: " + str, null);
        if (str == null) {
            str = "";
        }
        mx0.j0 j0Var = new mx0.j0(str);
        j0Var.f307457b = 2;
        j0Var.f307459d = xVar;
        nx0.g1.f315038d.e(j0Var);
    }

    public nx0.j0 fa(String str) {
        return nx0.n0.a(str);
    }

    public n8 ga(String str) {
        nx0.g1 g1Var = nx0.g1.f315038d;
        return nx0.n0.b(str);
    }

    public boolean ma(String str, String toSendUsername) {
        m2.j("MicroMsg.OpenIMKefuService", "sendOpenImkfCard toUsername: %s, cardSendingUsername: %s", str, toSendUsername);
        boolean z16 = true;
        if (!(str == null || str.length() == 0)) {
            if (toSendUsername != null && toSendUsername.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                s1 s1Var = new s1(str, this);
                kotlin.jvm.internal.o.g(toSendUsername, "toSendUsername");
                mx0.h0 h0Var = new mx0.h0(0, toSendUsername, null);
                h0Var.f307444d = false;
                PBool pBool = new PBool();
                mx0.y yVar = (mx0.y) bv4.n0.c(mx0.y.class);
                nx0.i0 i0Var = new nx0.i0(pBool, s1Var, "<msg bigheadimgurl=\"%s\" smallheadimgurl=\"%s\" username=\"%s\" nickname=\"%s\" openimappid=\"%s\" openimdesc=\"%s\" openimdescicon=\"%s\"/>", toSendUsername);
                ((t1) yVar).getClass();
                nx0.g1.a(h0Var, i0Var);
                return pBool.value;
            }
        }
        return false;
    }

    public void sa(String str, String str2) throws UnsupportedEncodingException {
        if (str2 == null) {
            return;
        }
        String strDecode = URLDecoder.decode(str2, rv.f32703b);
        if (dv0.v1.a(str == null ? "" : str)) {
            dv0.t1 t1VarB = dv0.u1.b(str, null, 2, null);
            t1VarB.e(strDecode);
            t1VarB.i(67);
            t1VarB.f216435f = 1;
            dv0.t1.d(t1VarB, null, 1, null);
            return;
        }
        dv0.t1 t1VarB2 = dv0.u1.b(str, null, 2, null);
        t1VarB2.h(str);
        t1VarB2.e(strDecode);
        t1VarB2.i(67);
        t1VarB2.f216435f = 1;
        t1VarB2.f216438i = 5;
        t1VarB2.a().a();
    }

    public void ya(p3 p3Var) {
        p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().p("opencustomerservicemsg");
        nx0.z0 z0Var = nx0.z0.f315091a;
        if (p3VarP != null) {
            m2.j("MicroMsg.OpenIMKefuConversationLogic", "openim kefu service conversation has created", null);
            p3VarP.W1(null);
            z0Var.c(p3Var, p3VarP);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().Y(p3VarP, "opencustomerservicemsg");
            return;
        }
        m2.j("MicroMsg.OpenIMKefuConversationLogic", "create openim kefu service conversation", null);
        p3 p3Var2 = new p3("opencustomerservicemsg");
        p3Var2.i2();
        z0Var.c(p3Var, p3Var2);
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga().I(p3Var2);
    }
}
