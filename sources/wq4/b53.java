package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b53 extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public nh5 f395315e;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395317g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f395314d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f395316f = new LinkedList();

    static {
        new b53();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b53 parseFrom(byte[] bArr) {
        return (b53) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b53)) {
            return false;
        }
        b53 b53Var = (b53) fVar;
        return oy0.f.a(this.BaseResponse, b53Var.BaseResponse) && oy0.f.a(this.f395314d, b53Var.f395314d) && oy0.f.a(this.f395315e, b53Var.f395315e) && oy0.f.a(this.f395316f, b53Var.f395316f) && oy0.f.a(this.f395317g, b53Var.f395317g);
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b53();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395316f;
        LinkedList linkedList2 = this.f395314d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            nh5 nh5Var = this.f395315e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f395315e.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f395317g;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2);
            nh5 nh5Var2 = this.f395315e;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(3, nh5Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f395317g;
            return gVar2 != null ? iG + gl5.a.b(5, gVar2) : iG;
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
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                this.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                af0 af0Var = new af0();
                if (bArr2 != null && bArr2.length > 0) {
                    af0Var.parseFrom(bArr2);
                }
                linkedList2.add(af0Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                nh5 nh5Var3 = new nh5();
                if (bArr3 != null && bArr3.length > 0) {
                    nh5Var3.b(bArr3);
                }
                this.f395315e = nh5Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            this.f395317g = aVar3.d(iIntValue);
            return 0;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            gf0 gf0Var = new gf0();
            if (bArr4 != null && bArr4.length > 0) {
                gf0Var.parseFrom(bArr4);
            }
            linkedList.add(gf0Var);
        }
        return 0;
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
