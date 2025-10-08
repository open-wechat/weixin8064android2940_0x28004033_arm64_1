package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;
import wq4.vu5;

/* loaded from: classes4.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f284532d;

    /* renamed from: e, reason: collision with root package name */
    public vu5 f284533e;

    /* renamed from: f, reason: collision with root package name */
    public int f284534f;

    /* renamed from: g, reason: collision with root package name */
    public String f284535g;

    /* renamed from: h, reason: collision with root package name */
    public int f284536h;

    /* renamed from: i, reason: collision with root package name */
    public int f284537i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
        if (fVar == null || !(fVar instanceof k)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return false;
        }
        k kVar = (k) fVar;
        if (!oy0.f.a(this.f284532d, kVar.f284532d)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return false;
        }
        if (!oy0.f.a(this.f284533e, kVar.f284533e)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284534f), Integer.valueOf(kVar.f284534f))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return false;
        }
        if (!oy0.f.a(this.f284535g, kVar.f284535g)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284536h), Integer.valueOf(kVar.f284536h))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return false;
        }
        if (oy0.f.a(Integer.valueOf(this.f284537i), Integer.valueOf(kVar.f284537i))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
        return false;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f284532d;
            if (str != null) {
                aVar.j(1, str);
            }
            vu5 vu5Var = this.f284533e;
            if (vu5Var != null) {
                aVar.i(2, vu5Var.computeSize());
                this.f284533e.writeFields(aVar);
            }
            aVar.e(3, this.f284534f);
            String str2 = this.f284535g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f284536h);
            aVar.e(6, this.f284537i);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f284532d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            vu5 vu5Var2 = this.f284533e;
            if (vu5Var2 != null) {
                iJ += gl5.a.i(2, vu5Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(3, this.f284534f);
            String str4 = this.f284535g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            int iE2 = iE + gl5.a.e(5, this.f284536h) + gl5.a.e(6, this.f284537i);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return iE2;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return 0;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        k kVar = (k) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                kVar.f284532d = aVar3.k(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    vu5 vu5Var3 = new vu5();
                    if (bArr != null && bArr.length > 0) {
                        vu5Var3.parseFrom(bArr);
                    }
                    kVar.f284533e = vu5Var3;
                }
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
                return 0;
            case 3:
                kVar.f284534f = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
                return 0;
            case 4:
                kVar.f284535g = aVar3.k(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
                return 0;
            case 5:
                kVar.f284536h = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
                return 0;
            case 6:
                kVar.f284537i = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
                return 0;
            default:
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsCommentToSend");
                return -1;
        }
    }
}
