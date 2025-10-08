package jx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f284525d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f284526e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f284527f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f284528g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f284529h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f284530i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f284531m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
        if (fVar == null || !(fVar instanceof j)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return false;
        }
        j jVar = (j) fVar;
        if (!oy0.f.a(this.f284525d, jVar.f284525d)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return false;
        }
        if (!oy0.f.a(this.f284526e, jVar.f284526e)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return false;
        }
        if (!oy0.f.a(this.f284527f, jVar.f284527f)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return false;
        }
        if (!oy0.f.a(this.f284528g, jVar.f284528g)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return false;
        }
        if (!oy0.f.a(this.f284529h, jVar.f284529h)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return false;
        }
        if (!oy0.f.a(this.f284530i, jVar.f284530i)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return false;
        }
        if (oy0.f.a(this.f284531m, jVar.f284531m)) {
            SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return true;
        }
        SnsMethodCalculate.markEndTimeMs("compareContent", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
        return false;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        SnsMethodCalculate.markStartTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
        LinkedList linkedList = this.f284531m;
        LinkedList linkedList2 = this.f284530i;
        LinkedList linkedList3 = this.f284529h;
        LinkedList linkedList4 = this.f284528g;
        LinkedList linkedList5 = this.f284527f;
        LinkedList linkedList6 = this.f284526e;
        LinkedList linkedList7 = this.f284525d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList7);
            aVar.g(2, 8, linkedList6);
            aVar.g(3, 8, linkedList5);
            aVar.g(4, 8, linkedList4);
            aVar.g(5, 8, linkedList3);
            aVar.g(6, 8, linkedList2);
            aVar.g(7, 8, linkedList);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList7) + 0 + gl5.a.g(2, 8, linkedList6) + gl5.a.g(3, 8, linkedList5) + gl5.a.g(4, 8, linkedList4) + gl5.a.g(5, 8, linkedList3) + gl5.a.g(6, 8, linkedList2) + gl5.a.g(7, 8, linkedList);
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList7.clear();
            linkedList6.clear();
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return 0;
        }
        if (i16 != 3) {
            SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        j jVar = (j) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    k kVar = new k();
                    if (bArr2 != null && bArr2.length > 0) {
                        kVar.parseFrom(bArr2);
                    }
                    jVar.f284525d.add(kVar);
                }
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    k kVar2 = new k();
                    if (bArr3 != null && bArr3.length > 0) {
                        kVar2.parseFrom(bArr3);
                    }
                    jVar.f284526e.add(kVar2);
                }
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    k kVar3 = new k();
                    if (bArr4 != null && bArr4.length > 0) {
                        kVar3.parseFrom(bArr4);
                    }
                    jVar.f284527f.add(kVar3);
                }
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    k kVar4 = new k();
                    if (bArr5 != null && bArr5.length > 0) {
                        kVar4.parseFrom(bArr5);
                    }
                    jVar.f284528g.add(kVar4);
                }
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    m mVar = new m();
                    if (bArr6 != null && bArr6.length > 0) {
                        mVar.parseFrom(bArr6);
                    }
                    jVar.f284529h.add(mVar);
                }
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    m mVar2 = new m();
                    if (bArr7 != null && bArr7.length > 0) {
                        mVar2.parseFrom(bArr7);
                    }
                    jVar.f284530i.add(mVar2);
                }
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i29);
                    l lVar = new l();
                    if (bArr8 != null && bArr8.length > 0) {
                        lVar.parseFrom(bArr8);
                    }
                    jVar.f284531m.add(lVar);
                }
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
                return 0;
            default:
                SnsMethodCalculate.markEndTimeMs("op", "com.tencent.mm.plugin.sns.snstimeline.SnsAsyncQueue");
                return -1;
        }
    }
}
