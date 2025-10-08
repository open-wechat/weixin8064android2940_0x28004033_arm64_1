package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public long f284564e;

    /* renamed from: f, reason: collision with root package name */
    public int f284565f;

    /* renamed from: h, reason: collision with root package name */
    public int f284567h;

    /* renamed from: i, reason: collision with root package name */
    public int f284568i;

    /* renamed from: m, reason: collision with root package name */
    public int f284569m;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f284563d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f284566g = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public LinkedList f284570n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f284571o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
        if (fVar == null || !(fVar instanceof u)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return false;
        }
        u uVar = (u) fVar;
        if (!oy0.f.a(this.f284563d, uVar.f284563d)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return false;
        }
        if (!oy0.f.a(Long.valueOf(this.f284564e), Long.valueOf(uVar.f284564e))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284565f), Integer.valueOf(uVar.f284565f))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return false;
        }
        if (!oy0.f.a(this.f284566g, uVar.f284566g)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284567h), Integer.valueOf(uVar.f284567h))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284568i), Integer.valueOf(uVar.f284568i))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return false;
        }
        if (!oy0.f.a(Integer.valueOf(this.f284569m), Integer.valueOf(uVar.f284569m))) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return false;
        }
        if (!oy0.f.a(this.f284570n, uVar.f284570n)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return false;
        }
        if (oy0.f.a(this.f284571o, uVar.f284571o)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
        return false;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
        LinkedList linkedList = this.f284566g;
        LinkedList linkedList2 = this.f284563d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 3, linkedList2);
            aVar.h(2, this.f284564e);
            aVar.e(3, this.f284565f);
            aVar.g(4, 3, linkedList);
            aVar.e(5, this.f284567h);
            aVar.e(6, this.f284568i);
            aVar.e(7, this.f284569m);
            aVar.g(8, 1, this.f284570n);
            aVar.g(9, 3, this.f284571o);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 3, linkedList2) + 0 + gl5.a.h(2, this.f284564e) + gl5.a.e(3, this.f284565f) + gl5.a.g(4, 3, linkedList) + gl5.a.e(5, this.f284567h) + gl5.a.e(6, this.f284568i) + gl5.a.e(7, this.f284569m) + gl5.a.g(8, 1, this.f284570n) + gl5.a.g(9, 3, this.f284571o);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            this.f284570n.clear();
            this.f284571o.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return 0;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        u uVar = (u) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                uVar.f284563d.add(Long.valueOf(aVar3.i(iIntValue)));
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return 0;
            case 2:
                uVar.f284564e = aVar3.i(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return 0;
            case 3:
                uVar.f284565f = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return 0;
            case 4:
                uVar.f284566g.add(Long.valueOf(aVar3.i(iIntValue)));
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return 0;
            case 5:
                uVar.f284567h = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return 0;
            case 6:
                uVar.f284568i = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return 0;
            case 7:
                uVar.f284569m = aVar3.g(iIntValue);
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return 0;
            case 8:
                uVar.f284570n.add(aVar3.k(iIntValue));
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return 0;
            case 9:
                uVar.f284571o.add(Long.valueOf(aVar3.i(iIntValue)));
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return 0;
            default:
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsUnreadTipFaultItem");
                return -1;
        }
    }
}
