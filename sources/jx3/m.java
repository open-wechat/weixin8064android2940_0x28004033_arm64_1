package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f284543d;

    /* renamed from: e, reason: collision with root package name */
    public int f284544e;

    /* renamed from: f, reason: collision with root package name */
    public int f284545f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
        if (fVar == null || !(fVar instanceof m)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return false;
        }
        m mVar = (m) fVar;
        if (!oy0.f.a(Long.valueOf(this.f284543d), Long.valueOf(mVar.f284543d))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284544e), Integer.valueOf(mVar.f284544e))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return false;
        }
        if (oy0.f.a(Integer.valueOf(this.f284545f), Integer.valueOf(mVar.f284545f))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
        return false;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f284543d);
            aVar.e(2, this.f284544e);
            aVar.e(3, this.f284545f);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f284543d) + 0 + gl5.a.e(2, this.f284544e) + gl5.a.e(3, this.f284545f);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return iH;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return 0;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        m mVar = (m) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mVar.f284543d = aVar3.i(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return 0;
        }
        if (iIntValue == 2) {
            mVar.f284544e = aVar3.g(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return 0;
        }
        if (iIntValue != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
            return -1;
        }
        mVar.f284545f = aVar3.g(iIntValue);
        SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsObjToDel");
        return 0;
    }
}
