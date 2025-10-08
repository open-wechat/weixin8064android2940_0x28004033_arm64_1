package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes2.dex */
public class q extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f284554d;

    /* renamed from: e, reason: collision with root package name */
    public int f284555e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
        if (fVar == null || !(fVar instanceof q)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
            return false;
        }
        q qVar = (q) fVar;
        if (!oy0.f.a(this.f284554d, qVar.f284554d)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
            return false;
        }
        if (oy0.f.a(Integer.valueOf(this.f284555e), Integer.valueOf(qVar.f284555e))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
        return false;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f284554d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f284555e);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f284554d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f284555e);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
            return iJ;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
            return 0;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        q qVar = (q) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            qVar.f284554d = aVar3.k(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
            return 0;
        }
        if (iIntValue != 2) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
            return -1;
        }
        qVar.f284555e = aVar3.g(iIntValue);
        SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsRedDot");
        return 0;
    }
}
