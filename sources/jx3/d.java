package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f284503d;

    /* renamed from: e, reason: collision with root package name */
    public String f284504e;

    /* renamed from: f, reason: collision with root package name */
    public String f284505f;

    /* renamed from: g, reason: collision with root package name */
    public String f284506g;

    /* renamed from: h, reason: collision with root package name */
    public g f284507h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Author");
        if (fVar == null || !(fVar instanceof d)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return false;
        }
        d dVar = (d) fVar;
        if (!oy0.f.a(this.f284503d, dVar.f284503d)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return false;
        }
        if (!oy0.f.a(this.f284504e, dVar.f284504e)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return false;
        }
        if (!oy0.f.a(this.f284505f, dVar.f284505f)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return false;
        }
        if (!oy0.f.a(this.f284506g, dVar.f284506g)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return false;
        }
        if (oy0.f.a(this.f284507h, dVar.f284507h)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.Author");
        return false;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f284503d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f284504e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f284505f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f284506g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            g gVar = this.f284507h;
            if (gVar != null) {
                aVar.i(5, gVar.computeSize());
                this.f284507h.writeFields(aVar);
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f284503d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f284504e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f284505f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f284506g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            g gVar2 = this.f284507h;
            if (gVar2 != null) {
                iJ += gl5.a.i(5, gVar2.computeSize());
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return iJ;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return 0;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        d dVar = (d) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dVar.f284503d = aVar3.k(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return 0;
        }
        if (iIntValue == 2) {
            dVar.f284504e = aVar3.k(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return 0;
        }
        if (iIntValue == 3) {
            dVar.f284505f = aVar3.k(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return 0;
        }
        if (iIntValue == 4) {
            dVar.f284506g = aVar3.k(iIntValue);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return 0;
        }
        if (iIntValue != 5) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            g gVar3 = new g();
            if (bArr != null && bArr.length > 0) {
                gVar3.parseFrom(bArr);
            }
            dVar.f284507h = gVar3;
        }
        SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.Author");
        return 0;
    }
}
