package g63;

import bv4.n0;
import bv4.w;
import com.tencent.mm.autogen.mmdata.rpt.MMEcRedDotReportStruct;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import pp2.f5;
import pp2.z8;
import wq4.kr2;

@cv4.b
/* loaded from: classes9.dex */
public final class i extends w implements d50.k {
    public void aa(int i16, boolean z16) {
        m2.j("MMEcRedDotReportService", "[exposeMyTab] action=" + i16 + " hasRedDot=" + z16, null);
        if (z16) {
            z8 z8VarKe = ((w6) ((f5) n0.c(f5.class))).ke();
            ra raVarI0 = z8VarKe.I0("MyTab");
            kr2 kr2VarG0 = z8VarKe.G0("MyTab");
            if (raVarI0 == null || kr2VarG0 == null) {
                return;
            }
            ((i) ((d50.k) n0.c(d50.k.class))).da(i16, raVarI0, kr2VarG0);
        }
    }

    public void da(int i16, ra ctrlInfo, kr2 showInfo) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        MMEcRedDotReportStruct mMEcRedDotReportStruct = new MMEcRedDotReportStruct();
        mMEcRedDotReportStruct.f55944d = mMEcRedDotReportStruct.b("RedDotTipsUuid", ctrlInfo.field_tips_uuid, true);
        mMEcRedDotReportStruct.f55945e = ctrlInfo.field_ctrInfo.f404135e;
        mMEcRedDotReportStruct.f55946f = mMEcRedDotReportStruct.b("RedDotShowInfoPath", showInfo.f403377i, true);
        mMEcRedDotReportStruct.f55947g = mMEcRedDotReportStruct.b("RedDotShowInfoParentPath", showInfo.f403378m, true);
        mMEcRedDotReportStruct.f55948h = showInfo.f403372d;
        mMEcRedDotReportStruct.f55949i = showInfo.f403373e;
        mMEcRedDotReportStruct.f55950j = mMEcRedDotReportStruct.b("RedDotShowInfoTitle", showInfo.f403374f, true);
        mMEcRedDotReportStruct.f55951k = i16;
        mMEcRedDotReportStruct.f55952l = System.currentTimeMillis();
        mMEcRedDotReportStruct.f55953m = ctrlInfo.field_time;
        mMEcRedDotReportStruct.f55954n = mMEcRedDotReportStruct.b("RedDotShowInfoIconUrl", showInfo.f403375g, true);
        mMEcRedDotReportStruct.f55955o = 0L;
        mMEcRedDotReportStruct.f55956p = mMEcRedDotReportStruct.b("ReportExtInfo", ctrlInfo.field_ctrInfo.f404147t, true);
        mMEcRedDotReportStruct.o();
        mMEcRedDotReportStruct.k();
    }
}
