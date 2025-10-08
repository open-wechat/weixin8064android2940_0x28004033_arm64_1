package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class tg extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public cw f244680e;

    /* renamed from: f, reason: collision with root package name */
    public int f244681f;

    /* renamed from: g, reason: collision with root package name */
    public String f244682g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f244679d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244683h = new boolean[5];

    static {
        new tg();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tg parseFrom(byte[] bArr) {
        return (tg) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tg)) {
            return false;
        }
        tg tgVar = (tg) fVar;
        return oy0.f.a(this.f244679d, tgVar.f244679d) && oy0.f.a(this.f244680e, tgVar.f244680e) && oy0.f.a(Integer.valueOf(this.f244681f), Integer.valueOf(tgVar.f244681f)) && oy0.f.a(this.f244682g, tgVar.f244682g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tg();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244679d;
        boolean[] zArr = this.f244683h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            cw cwVar = this.f244680e;
            if (cwVar != null && zArr[2]) {
                aVar.i(2, cwVar.computeSize());
                this.f244680e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244681f);
            }
            String str = this.f244682g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            cw cwVar2 = this.f244680e;
            if (cwVar2 != null && zArr[2]) {
                iG += gl5.a.i(2, cwVar2.computeSize());
            }
            if (zArr[3]) {
                iG += gl5.a.e(3, this.f244681f);
            }
            String str2 = this.f244682g;
            return (str2 == null || !zArr[4]) ? iG : iG + gl5.a.j(4, str2);
        }
        if (i16 == 2) {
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
                rf rfVar = new rf();
                if (bArr != null && bArr.length > 0) {
                    rfVar.parseFrom(bArr);
                }
                linkedList.add(rfVar);
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f244681f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f244682g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            cw cwVar3 = new cw();
            if (bArr2 != null && bArr2.length > 0) {
                cwVar3.parseFrom(bArr2);
            }
            this.f244680e = cwVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
