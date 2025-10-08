package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f284538d;

    /* renamed from: e, reason: collision with root package name */
    public int f284539e;

    /* renamed from: f, reason: collision with root package name */
    public int f284540f;

    /* renamed from: g, reason: collision with root package name */
    public String f284541g;

    /* renamed from: h, reason: collision with root package name */
    public String f284542h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
        if (fVar == null || !(fVar instanceof l)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return false;
        }
        l lVar = (l) fVar;
        if (!oy0.f.a(Long.valueOf(this.f284538d), Long.valueOf(lVar.f284538d))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284539e), Integer.valueOf(lVar.f284539e))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284540f), Integer.valueOf(lVar.f284540f))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return false;
        }
        if (!oy0.f.a(this.f284541g, lVar.f284541g)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return false;
        }
        if (oy0.f.a(this.f284542h, lVar.f284542h)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
        return false;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f284538d);
            aVar.e(2, this.f284539e);
            aVar.e(3, this.f284540f);
            String str = this.f284541g;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f284542h;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f284538d) + 0 + gl5.a.e(2, this.f284539e) + gl5.a.e(3, this.f284540f);
            String str3 = this.f284541g;
            if (str3 != null) {
                iH += gl5.a.j(6, str3);
            }
            String str4 = this.f284542h;
            if (str4 != null) {
                iH += gl5.a.j(7, str4);
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return iH;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return 0;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        l lVar = (l) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lVar.f284538d = aVar3.i(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return 0;
        }
        if (iIntValue == 2) {
            lVar.f284539e = aVar3.g(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return 0;
        }
        if (iIntValue == 3) {
            lVar.f284540f = aVar3.g(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return 0;
        }
        if (iIntValue == 6) {
            lVar.f284541g = aVar3.k(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return 0;
        }
        if (iIntValue != 7) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
            return -1;
        }
        lVar.f284542h = aVar3.k(iIntValue);
        SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsFailComment");
        return 0;
    }
}
