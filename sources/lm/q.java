package lm;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.e2;
import java.util.Map;
import nt0.w6;
import nt0.x7;
import r53.a4;
import rg0.j1;

/* loaded from: classes.dex */
public class q implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) {
        boolean z16 = x8.f182599a;
        String str2 = "";
        if ((str == null ? "" : str).equals("IMUnionRoom2AssociateRoom")) {
            Object[] objArr = new Object[1];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            m2.j("MicroMsg.IMUnionRoom2AssociateRoomNewXmlConsumer", "consumeNewXml subType:%s", objArr);
            if (map != null) {
                try {
                    String str3 = (String) map.get(".sysmsg.associateroomname");
                    if (str3 == null) {
                        str3 = "";
                    }
                    String strTrim = str3.trim();
                    String str4 = (String) map.get(".sysmsg.imunionroomname");
                    if (str4 == null) {
                        str4 = "";
                    }
                    String strTrim2 = str4.trim();
                    Object[] objArr2 = new Object[2];
                    objArr2[0] = strTrim2 == null ? "" : strTrim2;
                    if (strTrim != null) {
                        str2 = strTrim;
                    }
                    objArr2[1] = str2;
                    m2.j("MicroMsg.IMUnionRoom2AssociateRoomNewXmlConsumer", "consumeNewXml %s %s", objArr2);
                    if (d3.A4(strTrim) && !x8.K0(strTrim2)) {
                        e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(strTrim);
                        if (e2VarG0 == null) {
                            ((w6) x7.a()).a(strTrim, null, new p(this, strTrim, strTrim2));
                        } else {
                            b(e2VarG0, strTrim, strTrim2);
                        }
                    }
                } catch (Exception e16) {
                    m2.e("MicroMsg.IMUnionRoom2AssociateRoomNewXmlConsumer", "consumeNewXml Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
                }
            }
        }
        return null;
    }

    public final void b(e2 e2Var, String str, String str2) {
        String strValueOf = "null";
        boolean z16 = false;
        if (e2Var != null) {
            try {
                if (x8.K0(e2Var.field_associateOpenIMRoomName)) {
                    e2 e2VarG0 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str2);
                    Object[] objArr = new Object[4];
                    objArr[0] = str;
                    objArr[1] = Boolean.valueOf(e2Var.Q0());
                    objArr[2] = str2;
                    if (e2VarG0 != null) {
                        strValueOf = Boolean.valueOf(e2VarG0.Q0());
                    }
                    objArr[3] = strValueOf;
                    m2.j("MicroMsg.IMUnionRoom2AssociateRoomNewXmlConsumer", "associateRoomName %s finish %s, imunionRoomName %s finish %s", objArr);
                    if (e2VarG0 != null && !e2VarG0.Q0()) {
                        e2VarG0.field_openIMRoomMigrateStatus = 2;
                        e2VarG0.field_associateOpenIMRoomName = str;
                        ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().replace(e2VarG0);
                        z16 = true;
                    }
                    if (z16) {
                        e2Var.field_openIMRoomMigrateStatus = 1;
                    } else {
                        e2Var.field_openIMRoomMigrateStatus = 3;
                    }
                    e2Var.field_associateOpenIMRoomName = str2;
                    ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().replace(e2Var);
                    if (z16) {
                        ((nm.j) n0.c(nm.j.class)).ma().c(str, str2);
                        return;
                    }
                    return;
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.IMUnionRoom2AssociateRoomNewXmlConsumer", "handleInfo Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
                return;
            }
        }
        Object[] objArr2 = new Object[1];
        if (e2Var != null) {
            String str3 = e2Var.field_associateOpenIMRoomName;
            boolean z17 = x8.f182599a;
            strValueOf = str3 == null ? "" : str3;
        }
        objArr2[0] = strValueOf;
        m2.e("MicroMsg.IMUnionRoom2AssociateRoomNewXmlConsumer", "handleInfo member:%s", objArr2);
    }
}
