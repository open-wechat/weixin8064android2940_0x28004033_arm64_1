package wm4;

import com.tencent.mm.autogen.mmdata.rpt.WeVisionModelResStruct;
import com.tencent.mm.autogen.mmdata.rpt.WevisionSwitchResStruct;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes6.dex */
public final class q1 implements r53.a4 {
    @Override // r53.a4
    public com.tencent.mm.modelbase.q0 B6(String str, Map values, com.tencent.mm.modelbase.p0 addMsgInfo) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisModelMgr", "sysMsg consume: " + str + ", " + ph5.n0.e0(values.keySet(), null, null, null, 0, null, o1.f393874d, 31, null) + ", " + ph5.n0.e0(values.values(), null, null, null, 0, null, p1.f393886d, 31, null), null);
        String str2 = (String) values.get(".sysmsg.mmcvswitch.retry");
        int iD1 = str2 == null || str2.length() == 0 ? 0 : x8.D1(str2, 0);
        if (iD1 == 1) {
            WeVisionModelResStruct weVisionModelResStruct = new WeVisionModelResStruct();
            if (qa5.i.f334114a == 0) {
                qa5.i.f334114a = 2014100;
            }
            weVisionModelResStruct.f60019d = qa5.i.f334114a;
            weVisionModelResStruct.f60024i = ((bo3.p) ((xm3.j) bv4.n0.c(xm3.j.class))).fa();
            weVisionModelResStruct.f60022g = 3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WeVisionModelReporter", "reportSysMsgCgi: " + weVisionModelResStruct.n(), null);
            weVisionModelResStruct.k();
            p3.f393888a.d(0L);
        } else if (iD1 == 2) {
            v2.f393946d.getClass();
            WevisionSwitchResStruct wevisionSwitchResStruct = new WevisionSwitchResStruct();
            if (qa5.i.f334114a == 0) {
                qa5.i.f334114a = 2014100;
            }
            wevisionSwitchResStruct.f60076d = qa5.i.f334114a;
            wevisionSwitchResStruct.f60078f = 3;
            wevisionSwitchResStruct.k();
            new b().j().K(t2.f393932a);
        }
        return null;
    }
}
