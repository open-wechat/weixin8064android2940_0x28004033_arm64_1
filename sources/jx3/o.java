package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class o extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f284548d;

    /* renamed from: e, reason: collision with root package name */
    public int f284549e;

    /* renamed from: f, reason: collision with root package name */
    public String f284550f;

    /* renamed from: g, reason: collision with root package name */
    public long f284551g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
        if (fVar == null || !(fVar instanceof o)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return false;
        }
        o oVar = (o) fVar;
        if (!oy0.f.a(this.f284548d, oVar.f284548d)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284549e), Integer.valueOf(oVar.f284549e))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return false;
        }
        if (!oy0.f.a(this.f284550f, oVar.f284550f)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return false;
        }
        if (oy0.f.a(Long.valueOf(this.f284551g), Long.valueOf(oVar.f284551g))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
        return false;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f284548d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f284549e);
            String str2 = this.f284550f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.h(4, this.f284551g);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f284548d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f284549e);
            String str4 = this.f284550f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            int iH = iJ + gl5.a.h(4, this.f284551g);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return iH;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return 0;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        o oVar = (o) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            oVar.f284548d = aVar3.k(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return 0;
        }
        if (iIntValue == 2) {
            oVar.f284549e = aVar3.g(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return 0;
        }
        if (iIntValue == 3) {
            oVar.f284550f = aVar3.k(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return 0;
        }
        if (iIntValue != 4) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
            return -1;
        }
        oVar.f284551g = aVar3.i(iIntValue);
        SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsPostCgiReportObj");
        return 0;
    }
}
