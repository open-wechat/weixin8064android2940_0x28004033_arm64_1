package ii2;

import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Map;
import nt0.kc;
import pp2.z8;
import r53.a4;
import wq4.ej2;
import wq4.fz6;
import wq4.kr2;
import wq4.lk2;
import wq4.nk2;
import wq4.vt4;
import wq4.xb4;

/* loaded from: classes9.dex */
public final class a0 implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map values, p0 p26) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(p26, "p2");
        if (kotlin.jvm.internal.o.b(str, "FinderPromotion")) {
            m2.j("Finder.FinderPromotionConsumer", "[FinderPromotionConsumer]", null);
            int iD1 = x8.D1((String) values.get(".sysmsg.msg.msg_type"), 0);
            if (iD1 == 1) {
                int iD12 = x8.D1((String) values.get(".sysmsg.msg.msg_action"), 0);
                m2.j("Finder.FinderPromotionConsumer", "[dealWithRedPackFinder] msgAction:" + iD12, null);
                if (iD12 == 1) {
                    ej2 ej2VarF = f(values);
                    ArrayList arrayListB = b(ej2VarF, new int[]{2, 3});
                    z8 z8VarKe = ((w6) n0.c(w6.class)).ke();
                    lk2 lk2Var = new lk2();
                    lk2Var.f404138h = String.valueOf(kc.c());
                    lk2Var.f404134d = 0;
                    lk2Var.f404135e = 1015;
                    nk2 nk2Var = new nk2();
                    nk2Var.set(10, 1);
                    xb4 xb4Var = (xb4) ej2VarF.getCustom(6);
                    nk2Var.set(11, new com.tencent.mm.protobuf.g(xb4Var != null ? xb4Var.toByteArray() : null));
                    lk2Var.f404136f = new com.tencent.mm.protobuf.g(nk2Var.toByteArray());
                    lk2Var.f404140m = ej2VarF.getInteger(2);
                    int integer = ej2VarF.getInteger(3) - kc.e();
                    if (integer < 0) {
                        integer = 0;
                    }
                    lk2Var.f404139i = integer;
                    kr2 kr2Var = new kr2();
                    kr2Var.f403372d = 3;
                    String str2 = (String) ph5.n0.Y(arrayListB, 0);
                    if (str2 == null) {
                        str2 = "";
                    }
                    kr2Var.f403374f = str2;
                    kr2Var.f403376h = 1;
                    kr2Var.f403377i = "ProfileEntrance";
                    lk2Var.f404137g.add(kr2Var);
                    kr2 kr2Var2 = new kr2();
                    kr2Var2.f403372d = 20;
                    String str3 = (String) ph5.n0.Y(arrayListB, 1);
                    kr2Var2.f403374f = str3 != null ? str3 : "";
                    kr2Var2.f403376h = 1;
                    kr2Var2.f403377i = "FinderProfileBanner";
                    kr2Var2.f403378m = "ProfileEntrance";
                    lk2Var.f404137g.add(kr2Var2);
                    z8.u0(z8VarKe, lk2Var, "checkFinderRedPackRedDot", null, true, null, 20, null);
                    m2.j("Finder.FinderPromotionConsumer", "[dealWithRedPackFinder] starttime" + lk2Var.f404140m + ", endtime" + ej2VarF.getInteger(3) + ", title1:" + kr2Var.f403374f + " ,title2:" + kr2Var2.f403374f + ", expire_time" + lk2Var.f404139i, null);
                } else if (iD12 == 2) {
                    z8.y(((w6) n0.c(w6.class)).ke(), 1015, null, null, 6, null);
                }
            } else if (iD1 == 2) {
                int iD13 = x8.D1((String) values.get(".sysmsg.msg.msg_action"), 0);
                m2.j("Finder.FinderPromotionConsumer", "[dealWithRedPackWx] msgAction:" + iD13, null);
                if (iD13 == 1) {
                    ej2 ej2VarF2 = f(values);
                    ArrayList arrayListB2 = b(ej2VarF2, new int[]{1});
                    z8 z8VarKe2 = ((w6) n0.c(w6.class)).ke();
                    lk2 lk2Var2 = new lk2();
                    lk2Var2.f404138h = String.valueOf(kc.c());
                    lk2Var2.f404134d = ej2VarF2.getInteger(0);
                    lk2Var2.f404135e = 1016;
                    nk2 nk2Var2 = new nk2();
                    nk2Var2.set(10, 1);
                    xb4 xb4Var2 = (xb4) ej2VarF2.getCustom(6);
                    nk2Var2.set(11, new com.tencent.mm.protobuf.g(xb4Var2 != null ? xb4Var2.toByteArray() : null));
                    lk2Var2.f404136f = new com.tencent.mm.protobuf.g(nk2Var2.toByteArray());
                    lk2Var2.f404140m = ej2VarF2.getInteger(2);
                    int integer2 = ej2VarF2.getInteger(3) - kc.e();
                    if (integer2 < 0) {
                        integer2 = 0;
                    }
                    lk2Var2.f404139i = integer2;
                    kr2 kr2Var3 = new kr2();
                    kr2Var3.f403372d = 20;
                    String str4 = (String) ph5.n0.Y(arrayListB2, 0);
                    kr2Var3.f403374f = str4 != null ? str4 : "";
                    kr2Var3.f403376h = 1;
                    kr2Var3.f403377i = "CreateFinderEntrance";
                    lk2Var2.f404137g.add(kr2Var3);
                    z8.u0(z8VarKe2, lk2Var2, "checkFinderRedPackRedDot", null, true, null, 20, null);
                    m2.j("Finder.FinderPromotionConsumer", "[dealWithRedPackFinder] starttime" + lk2Var2.f404140m + ", endtime" + ej2VarF2.getInteger(3) + ", title:" + kr2Var3.f403374f + ", expire_time" + lk2Var2.f404139i, null);
                } else if (iD13 == 2) {
                    z8.y(((w6) n0.c(w6.class)).ke(), 1016, null, null, 6, null);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList b(wq4.ej2 r8, int[] r9) {
        /*
            r7 = this;
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 7
            java.util.LinkedList r8 = r8.getList(r1)
            java.lang.String r1 = "getPath_infos(...)"
            kotlin.jvm.internal.o.f(r8, r1)
            java.util.Iterator r8 = r8.iterator()
        L13:
            boolean r1 = r8.hasNext()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L3a
            java.lang.Object r1 = r8.next()
            wq4.vt4 r1 = (wq4.vt4) r1
            int r3 = r1.getInteger(r3)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.tencent.mm.protobuf.f r1 = r1.getCustom(r2)
            wq4.fz6 r1 = (wq4.fz6) r1
            if (r1 != 0) goto L36
            wq4.fz6 r1 = new wq4.fz6
            r1.<init>()
        L36:
            r0.put(r3, r1)
            goto L13
        L3a:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r1 = r9.length
            r4 = r3
        L41:
            if (r4 >= r1) goto L81
            r5 = r9[r4]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r5 = r0.get(r5)
            wq4.fz6 r5 = (wq4.fz6) r5
            if (r5 == 0) goto L79
            boolean r6 = com.tencent.mm.sdk.platformtools.k2.l()
            if (r6 == 0) goto L5c
            java.lang.String r5 = r5.getString(r3)
            goto L77
        L5c:
            boolean r6 = com.tencent.mm.sdk.platformtools.k2.m()
            if (r6 == 0) goto L67
            java.lang.String r5 = r5.getString(r2)
            goto L77
        L67:
            boolean r6 = com.tencent.mm.sdk.platformtools.k2.j()
            if (r6 != 0) goto L73
            r6 = 2
            java.lang.String r5 = r5.getString(r6)
            goto L77
        L73:
            java.lang.String r5 = r5.getString(r3)
        L77:
            if (r5 != 0) goto L7b
        L79:
            java.lang.String r5 = ""
        L7b:
            r8.add(r5)
            int r4 = r4 + 1
            goto L41
        L81:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.a0.b(wq4.ej2, int[]):java.util.ArrayList");
    }

    public final ej2 f(Map map) {
        ej2 ej2Var = new ej2();
        ej2Var.set(0, Integer.valueOf(x8.D1((String) map.get(".sysmsg.msg.priority"), 0)));
        ej2Var.set(1, Integer.valueOf(x8.D1((String) map.get(".sysmsg.msg.msg_action"), 0)));
        ej2Var.set(2, Integer.valueOf(x8.D1((String) map.get(".sysmsg.msg.start_time"), 0)));
        ej2Var.set(3, Integer.valueOf(x8.D1((String) map.get(".sysmsg.msg.end_time"), 0)));
        ej2Var.set(4, Integer.valueOf(x8.D1((String) map.get(".sysmsg.msg.msg_type"), 0)));
        ej2Var.set(5, Integer.valueOf(x8.D1((String) map.get(".sysmsg.msg.msg_ext"), 0)));
        xb4 xb4Var = new xb4();
        xb4Var.set(0, (String) map.get(".sysmsg.msg.miniapp_msg.miniapp_name"));
        xb4Var.set(1, (String) map.get(".sysmsg.msg.miniapp_msg.miniapp_path"));
        xb4Var.set(2, Integer.valueOf(x8.D1((String) map.get(".sysmsg.msg.miniapp_msg.miniapp_scene"), 0)));
        ej2Var.set(6, xb4Var);
        LinkedList linkedList = new LinkedList();
        int i16 = 1;
        String str = ".sysmsg.msg.path_info";
        while (map.containsKey(str)) {
            fz6 fz6Var = new fz6();
            fz6Var.set(0, (String) map.get(str + ".wording.zh_cn"));
            fz6Var.set(1, (String) map.get(str + ".wording.zh_tw"));
            fz6Var.set(2, (String) map.get(str + ".wording.en"));
            vt4 vt4Var = new vt4();
            vt4Var.set(1, fz6Var);
            vt4Var.set(0, Integer.valueOf(x8.D1((String) map.get(str + ".msg_position"), 0)));
            linkedList.add(vt4Var);
            str = ".sysmsg.msg.path_info" + i16;
            i16++;
        }
        ej2Var.set(7, linkedList);
        return ej2Var;
    }
}
