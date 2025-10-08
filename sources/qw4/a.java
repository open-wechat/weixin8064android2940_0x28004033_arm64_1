package qw4;

import android.database.Cursor;
import com.tencent.mm.plugin.appbrand.service.d4;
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

@cv4.b
/* loaded from: classes7.dex */
public class a extends bv4.w implements d4 {
    public void aa(p3 p3Var) {
        p3 p3VarP = ((u1) ((i3) j1.s(i3.class))).ga().p("appbrandcustomerservicemsg");
        if (p3VarP != null) {
            m2.j("MicroMsg.AppBrandConversationService", "appBrandSuperConv is created", null);
            p3VarP.W1(null);
            da(p3Var, p3VarP);
            ((u1) ((i3) j1.s(i3.class))).ga().Y(p3VarP, "appbrandcustomerservicemsg");
            return;
        }
        m2.j("MicroMsg.AppBrandConversationService", "create parentConv", null);
        p3 p3Var2 = new p3("appbrandcustomerservicemsg");
        p3Var2.i2();
        da(p3Var, p3Var2);
        ((u1) ((i3) j1.s(i3.class))).ga().I(p3Var2);
    }

    public void da(p3 p3Var, p3 p3Var2) {
        p3 p3Var3;
        i8 i8VarB6;
        Map mapC;
        String str = null;
        Cursor cursorS = ((u1) ((i3) j1.s(i3.class))).ga().s(4, null, "appbrandcustomerservicemsg", -1);
        if (cursorS != null) {
            if (cursorS.getCount() <= 0 || !cursorS.moveToFirst()) {
                p3Var3 = null;
            } else {
                p3Var3 = new p3();
                p3Var3.convertFrom(cursorS);
            }
            cursorS.close();
        } else {
            p3Var3 = null;
        }
        if (p3Var3 != null) {
            m2.e("MicroMsg.AppBrandConversationService", "The lastest app brand conversation username is %s", p3Var3.l1());
            i8VarB6 = ((u1) ((i3) j1.s(i3.class))).Ka().b6(p3Var3.l1());
        } else if (p3Var != null) {
            m2.e("MicroMsg.AppBrandConversationService", "The lastest app brand conversation is null", null);
            i8VarB6 = ((u1) ((i3) j1.s(i3.class))).Ka().b6(p3Var.l1());
        } else {
            i8VarB6 = null;
        }
        if (i8VarB6 == null || i8VarB6.getMsgId() <= 0) {
            m2.e("MicroMsg.AppBrandConversationService", "the last of msg is null'", null);
            p3Var2.i2();
            return;
        }
        p3Var2.n2(i8VarB6);
        p3Var2.t1(i8VarB6.V0() + ":" + i8VarB6.j());
        p3Var2.V1(Integer.toString(i8VarB6.getType()));
        if (((u1) ((i3) j1.s(i3.class))).ga().w() != null) {
            PString pString = new PString();
            PString pString2 = new PString();
            PInt pInt = new PInt();
            if (p3Var3 != null) {
                i8VarB6.G1(p3Var3.Z0());
            } else if (p3Var != null) {
                i8VarB6.G1(p3Var.Z0());
            }
            i8VarB6.g1(p3Var2.j());
            ql.a0.d(i8VarB6, pString, pString2, pInt, true);
            int type = i8VarB6.getType();
            String strJ = i8VarB6.j();
            if (!x8.K0(strJ) && type == 49 && (mapC = da.c(strJ, "msg", null)) != null) {
                str = (String) mapC.get(".msg.appmsg.title");
            }
            String str2 = pString.value;
            String strConcat = "";
            if (str2 == null) {
                str2 = "";
            }
            if (!x8.K0(str)) {
                if (str == null) {
                    str = "";
                }
                strConcat = " ".concat(str);
            }
            p3Var2.v1(str2.concat(strConcat));
            p3Var2.y1(pString2.value);
            p3Var2.L1(pInt.value);
        }
    }
}
