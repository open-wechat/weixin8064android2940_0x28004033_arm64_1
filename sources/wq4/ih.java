package wq4;

import com.tencent.mm.protocal.protobuf.GoodsObject;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ih extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f401577d;

    /* renamed from: e, reason: collision with root package name */
    public GoodsObject f401578e;

    /* renamed from: f, reason: collision with root package name */
    public float f401579f;

    /* renamed from: g, reason: collision with root package name */
    public String f401580g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401581h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ih)) {
            return false;
        }
        ih ihVar = (ih) fVar;
        return oy0.f.a(Integer.valueOf(this.f401577d), Integer.valueOf(ihVar.f401577d)) && oy0.f.a(this.f401578e, ihVar.f401578e) && oy0.f.a(Float.valueOf(this.f401579f), Float.valueOf(ihVar.f401579f)) && oy0.f.a(this.f401580g, ihVar.f401580g) && oy0.f.a(this.f401581h, ihVar.f401581h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f401577d);
            GoodsObject goodsObject = this.f401578e;
            if (goodsObject != null) {
                aVar.i(2, goodsObject.computeSize());
                this.f401578e.writeFields(aVar);
            }
            aVar.d(3, this.f401579f);
            String str = this.f401580g;
            if (str != null) {
                aVar.j(4, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f401581h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f401577d) + 0;
            GoodsObject goodsObject2 = this.f401578e;
            if (goodsObject2 != null) {
                iE += gl5.a.i(2, goodsObject2.computeSize());
            }
            int iD = iE + gl5.a.d(3, this.f401579f);
            String str2 = this.f401580g;
            if (str2 != null) {
                iD += gl5.a.j(4, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f401581h;
            return gVar2 != null ? iD + gl5.a.b(5, gVar2) : iD;
        }
        if (i16 == 2) {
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
        ih ihVar = (ih) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ihVar.f401577d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                ihVar.f401579f = aVar3.f(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                ihVar.f401580g = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            ihVar.f401581h = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            GoodsObject goodsObject3 = new GoodsObject();
            if (bArr != null && bArr.length > 0) {
                goodsObject3.parseFrom(bArr);
            }
            ihVar.f401578e = goodsObject3;
        }
        return 0;
    }
}
