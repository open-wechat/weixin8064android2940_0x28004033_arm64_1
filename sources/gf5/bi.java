package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class bi extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public String f238614e;

    /* renamed from: f, reason: collision with root package name */
    public String f238615f;

    /* renamed from: g, reason: collision with root package name */
    public String f238616g;

    /* renamed from: h, reason: collision with root package name */
    public int f238617h;

    /* renamed from: i, reason: collision with root package name */
    public th f238618i;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f238613d = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f238619m = new boolean[12];

    static {
        new bi();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bi parseFrom(byte[] bArr) {
        return (bi) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bi)) {
            return false;
        }
        bi biVar = (bi) fVar;
        return oy0.f.a(this.f238613d, biVar.f238613d) && oy0.f.a(this.f238614e, biVar.f238614e) && oy0.f.a(this.f238615f, biVar.f238615f) && oy0.f.a(this.f238616g, biVar.f238616g) && oy0.f.a(Integer.valueOf(this.f238617h), Integer.valueOf(biVar.f238617h)) && oy0.f.a(this.f238618i, biVar.f238618i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bi();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238613d;
        boolean[] zArr = this.f238619m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList);
            String str = this.f238614e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f238615f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f238616g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[10]) {
                aVar.e(10, this.f238617h);
            }
            th thVar = this.f238618i;
            if (thVar != null && zArr[11]) {
                aVar.i(11, thVar.computeSize());
                this.f238618i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 1, linkedList) + 0;
            String str4 = this.f238614e;
            if (str4 != null && zArr[2]) {
                iG += gl5.a.j(2, str4);
            }
            String str5 = this.f238615f;
            if (str5 != null && zArr[3]) {
                iG += gl5.a.j(3, str5);
            }
            String str6 = this.f238616g;
            if (str6 != null && zArr[4]) {
                iG += gl5.a.j(4, str6);
            }
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f238617h);
            }
            th thVar2 = this.f238618i;
            return (thVar2 == null || !zArr[11]) ? iG : iG + gl5.a.i(11, thVar2.computeSize());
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
            linkedList.add(aVar3.k(iIntValue));
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238614e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238615f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f238616g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue == 10) {
            this.f238617h = aVar3.g(iIntValue);
            zArr[10] = true;
            return 0;
        }
        if (iIntValue != 11) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            th thVar3 = new th();
            if (bArr != null && bArr.length > 0) {
                thVar3.parseFrom(bArr);
            }
            this.f238618i = thVar3;
        }
        zArr[11] = true;
        return 0;
    }
}
