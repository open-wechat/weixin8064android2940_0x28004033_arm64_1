package gk1;

import com.tencent.mm.autogen.mmdata.rpt.BizGeneralExceptionReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.pigeon.biz.BizNotificationTabInfo;
import com.tencent.pigeon.biz.NotifyTabInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.d0;
import ph5.n0;
import wq4.dk;
import wq4.dl;

/* loaded from: classes7.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f247871a = new n();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f247872b = oh5.h.a(m.f247870d);

    public final boolean a() {
        String str = z.f182616a;
        dk dkVarC = c();
        if (dkVarC.f397391g == 1) {
            m2.j("MicroMsg.BizPersonalCenterStrategy", "canShowBizCreatorCenter = true", null);
            return true;
        }
        m2.j("MicroMsg.BizPersonalCenterStrategy", "cellInfoList.is_originator_open = " + dkVarC.f397391g, null);
        return false;
    }

    public final boolean b() {
        dk dkVarC = c();
        if (dkVarC.f397389e != 1) {
            m2.j("MicroMsg.BizPersonalCenterStrategy", "cellInfoList.is_feature_open = " + dkVarC.f397389e, null);
            return false;
        }
        if (x8.L0(dkVarC.f397388d)) {
            m2.j("MicroMsg.BizPersonalCenterStrategy", "cellInfoList.cell_list is Empty", null);
            return false;
        }
        m2.j("MicroMsg.BizPersonalCenterStrategy", "canShowPersonalCenter = true", null);
        return true;
    }

    public final dk c() {
        byte[] bArrJ = ((r4) ((oh5.n) f247872b).getValue()).j("personal_center_main_table");
        dk dkVar = new dk();
        if (bArrJ != null) {
            try {
                dkVar.parseFrom(bArrJ);
            } catch (Exception e16) {
                m2.e("MicroMsg.BizPersonalCenterStrategy", "parseFrom failed", e16);
                com.tencent.mm.pluginsdk.model.c cVar = com.tencent.mm.pluginsdk.model.c.f178957a;
                BizGeneralExceptionReportStruct bizGeneralExceptionReportStruct = new BizGeneralExceptionReportStruct();
                bizGeneralExceptionReportStruct.f52698d = 2L;
                bizGeneralExceptionReportStruct.f52699e = bizGeneralExceptionReportStruct.b("data", "", true);
            }
        }
        return dkVar;
    }

    public final BizNotificationTabInfo d() {
        ArrayList arrayList;
        LinkedList<dl> linkedList = c().f397393i;
        List listQ0 = null;
        if (linkedList != null) {
            ArrayList arrayList2 = new ArrayList(d0.q(linkedList, 10));
            for (dl dlVar : linkedList) {
                String str = dlVar.f397411d;
                LinkedList linkedList2 = dlVar.f397412e;
                if (linkedList2 != null) {
                    arrayList = new ArrayList(d0.q(linkedList2, 10));
                    Iterator it = linkedList2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Long.valueOf(((Integer) it.next()).intValue()));
                    }
                } else {
                    arrayList = null;
                }
                arrayList2.add(new NotifyTabInfo(str, arrayList, Boolean.valueOf(dlVar.f397413f)));
            }
            listQ0 = n0.Q0(arrayList2);
        }
        return new BizNotificationTabInfo(Long.valueOf(r0.f397392h), listQ0);
    }

    public final boolean e() {
        Long notifyMsgVersion = d().getNotifyMsgVersion();
        return notifyMsgVersion != null && notifyMsgVersion.longValue() == 1;
    }
}
