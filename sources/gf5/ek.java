package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ek extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public ak f239676e;

    /* renamed from: f, reason: collision with root package name */
    public yj f239677f;

    /* renamed from: h, reason: collision with root package name */
    public dk f239679h;

    /* renamed from: i, reason: collision with root package name */
    public xj f239680i;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f239675d = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f239678g = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f239681m = new boolean[9];

    static {
        new ek();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ek parseFrom(byte[] bArr) {
        return (ek) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ek)) {
            return false;
        }
        ek ekVar = (ek) fVar;
        return oy0.f.a(this.f239675d, ekVar.f239675d) && oy0.f.a(this.f239676e, ekVar.f239676e) && oy0.f.a(this.f239677f, ekVar.f239677f) && oy0.f.a(this.f239678g, ekVar.f239678g) && oy0.f.a(this.f239679h, ekVar.f239679h) && oy0.f.a(this.f239680i, ekVar.f239680i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ek();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239678g;
        LinkedList linkedList2 = this.f239675d;
        boolean[] zArr = this.f239681m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList2);
            ak akVar = this.f239676e;
            if (akVar != null && zArr[2]) {
                aVar.i(2, akVar.computeSize());
                this.f239676e.writeFields(aVar);
            }
            yj yjVar = this.f239677f;
            if (yjVar != null && zArr[3]) {
                aVar.i(3, yjVar.computeSize());
                this.f239677f.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            dk dkVar = this.f239679h;
            if (dkVar != null && zArr[7]) {
                aVar.e(7, dkVar.f239346d);
            }
            xj xjVar = this.f239680i;
            if (xjVar != null && zArr[8]) {
                aVar.e(8, xjVar.f246155d);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList2) + 0;
            ak akVar2 = this.f239676e;
            if (akVar2 != null && zArr[2]) {
                iG += gl5.a.i(2, akVar2.computeSize());
            }
            yj yjVar2 = this.f239677f;
            if (yjVar2 != null && zArr[3]) {
                iG += gl5.a.i(3, yjVar2.computeSize());
            }
            int iG2 = iG + gl5.a.g(6, 8, linkedList);
            dk dkVar2 = this.f239679h;
            if (dkVar2 != null && zArr[7]) {
                iG2 += gl5.a.e(7, dkVar2.f239346d);
            }
            xj xjVar2 = this.f239680i;
            return (xjVar2 == null || !zArr[8]) ? iG2 : iG2 + gl5.a.e(8, xjVar2.f246155d);
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                bk bkVar = new bk();
                if (bArr != null && bArr.length > 0) {
                    bkVar.parseFrom(bArr);
                }
                linkedList2.add(bkVar);
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                ak akVar3 = new ak();
                if (bArr2 != null && bArr2.length > 0) {
                    akVar3.parseFrom(bArr2);
                }
                this.f239676e = akVar3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                yj yjVar3 = new yj();
                if (bArr3 != null && bArr3.length > 0) {
                    yjVar3.parseFrom(bArr3);
                }
                this.f239677f = yjVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 6) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i26 = 0; i26 < size4; i26++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                bk bkVar2 = new bk();
                if (bArr4 != null && bArr4.length > 0) {
                    bkVar2.parseFrom(bArr4);
                }
                linkedList.add(bkVar2);
            }
            zArr[6] = true;
            return 0;
        }
        dk dkVar3 = null;
        xj xjVar3 = null;
        if (iIntValue == 7) {
            int iG3 = aVar3.g(iIntValue);
            if (iG3 == 0) {
                dkVar3 = dk.FinderMVType_FixClip;
            } else if (iG3 == 1) {
                dkVar3 = dk.FinderMVType_FlexClip;
            }
            this.f239679h = dkVar3;
            zArr[7] = true;
            return 0;
        }
        if (iIntValue != 8) {
            return -1;
        }
        int iG4 = aVar3.g(iIntValue);
        if (iG4 == 0) {
            xjVar3 = xj.FinderMVDraftJumpPage_Edit;
        } else if (iG4 == 1) {
            xjVar3 = xj.FinderMVDraftJumpPage_Preview;
        }
        this.f239680i = xjVar3;
        zArr[8] = true;
        return 0;
    }
}
