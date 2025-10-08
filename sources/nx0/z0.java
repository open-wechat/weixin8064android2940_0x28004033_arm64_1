package nx0;

import android.database.Cursor;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import java.util.Map;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class z0 {

    /* renamed from: a */
    public static final z0 f315091a = new z0();

    public static final boolean a(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p(username);
        if (p3VarP != null) {
            String strL1 = p3VarP.l1();
            if (!(strL1 == null || strL1.length() == 0) && p3VarP.l1().equals(username)) {
                return true;
            }
        }
        m2.e("MicroMsg.OpenIMKefuConversationLogic", "isKefuConversationExist conv invalid username: %s", username);
        return false;
    }

    public final void b(String str, i8 i8Var, p3 p3Var) {
        Map mapC;
        if (p3Var == null) {
            return;
        }
        p3Var.n2(i8Var);
        p3Var.V1(String.valueOf(i8Var.getType()));
        p3Var.t1(i8Var.V0() + ':' + i8Var.j());
        i8Var.j();
        if (((u1) ((i3) j1.s(i3.class))).ga().w() != null) {
            PString pString = new PString();
            PString pString2 = new PString();
            PInt pInt = new PInt();
            String strV0 = i8Var.V0();
            i8Var.G1(str);
            i8Var.g1(p3Var.j());
            ql.a0.d(i8Var, pString, pString2, pInt, true);
            String str2 = pString2.value;
            if (str2 == null || str2.length() == 0) {
                pString2.value = strV0;
            }
            int type = i8Var.getType();
            String strJ = i8Var.j();
            kotlin.jvm.internal.o.f(strJ, "getContent(...)");
            String str3 = null;
            if (!x8.K0(strJ) && type == 49 && (mapC = da.c(strJ, "msg", null)) != null) {
                str3 = (String) mapC.get(".msg.appmsg.title");
            }
            if (str3 == null) {
                str3 = "";
            }
            StringBuilder sb6 = new StringBuilder();
            String str4 = pString.value;
            if (str4 == null) {
                str4 = "";
            }
            sb6.append(str4);
            sb6.append(str3.length() == 0 ? "" : " ".concat(str3));
            p3Var.v1(sb6.toString());
            p3Var.y1(pString2.value);
            p3Var.L1(pInt.value);
            m2.j("MicroMsg.OpenIMKefuConversationLogic", "doFillParentConversationInfo talker: %s, msgType: %s, digest: %s, digestUser: %s, parenConv: %s, lastOfMsgTalker: %s", str, Integer.valueOf(i8Var.getType()), p3Var.G0(), p3Var.I0(), p3Var.l1(), strV0);
        }
    }

    public final void c(p3 p3Var, p3 p3Var2) {
        String strZ0;
        i8 i8VarB6;
        p3 p3VarD = d();
        if (p3VarD != null) {
            m2.e("MicroMsg.OpenIMKefuConversationLogic", "fillParentConversationInfo the lastest openim kefu conversation username is %s", p3VarD.l1());
            i8VarB6 = ((u1) ((i3) j1.s(i3.class))).Ka().b6(p3VarD.l1());
            strZ0 = p3VarD.Z0();
            kotlin.jvm.internal.o.f(strZ0, "getParentRef(...)");
        } else if (p3Var != null) {
            m2.e("MicroMsg.OpenIMKefuConversationLogic", "fillParentConversationInfo the lastest openim kefu conversation is null", null);
            i8 i8VarB62 = ((u1) ((i3) j1.s(i3.class))).Ka().b6(p3Var.l1());
            String strZ02 = p3Var.Z0();
            kotlin.jvm.internal.o.f(strZ02, "getParentRef(...)");
            strZ0 = strZ02;
            i8VarB6 = i8VarB62;
        } else {
            strZ0 = "";
            i8VarB6 = null;
        }
        boolean z16 = false;
        if (i8VarB6 != null) {
            if (i8VarB6.getMsgId() > 0) {
                z16 = true;
            }
        }
        if (z16) {
            b(strZ0, i8VarB6, p3Var2);
        } else {
            m2.e("MicroMsg.OpenIMKefuConversationLogic", "the last of msg is invalid", null);
            p3Var2.i2();
        }
    }

    public final p3 d() {
        p3 p3Var = null;
        Cursor cursorS = ((u1) ((i3) j1.s(i3.class))).ga().s(6, null, "opencustomerservicemsg", -1);
        if (cursorS != null) {
            if (cursorS.getCount() > 0 && cursorS.moveToFirst()) {
                p3 p3Var2 = new p3();
                p3Var2.convertFrom(cursorS);
                p3Var = p3Var2;
            }
            cursorS.close();
        }
        return p3Var;
    }
}
