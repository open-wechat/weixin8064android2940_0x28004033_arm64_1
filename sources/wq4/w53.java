package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w53 extends yf5 {

    /* renamed from: e */
    public int f413170e;

    /* renamed from: g */
    public cg0 f413172g;

    /* renamed from: d */
    public final LinkedList f413169d = new LinkedList();

    /* renamed from: f */
    public final LinkedList f413171f = new LinkedList();

    static {
        new w53();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public w53 parseFrom(byte[] bArr) {
        return (w53) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w53)) {
            return false;
        }
        w53 w53Var = (w53) fVar;
        return oy0.f.a(this.BaseResponse, w53Var.BaseResponse) && oy0.f.a(this.f413169d, w53Var.f413169d) && oy0.f.a(Integer.valueOf(this.f413170e), Integer.valueOf(w53Var.f413170e)) && oy0.f.a(this.f413171f, w53Var.f413171f) && oy0.f.a(this.f413172g, w53Var.f413172g);
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w53();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413171f;
        LinkedList linkedList2 = this.f413169d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            aVar.e(3, this.f413170e);
            aVar.g(4, 8, linkedList);
            cg0 cg0Var = this.f413172g;
            if (cg0Var != null) {
                aVar.i(5, cg0Var.computeSize());
                this.f413172g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.e(3, this.f413170e) + gl5.a.g(4, 8, linkedList);
            cg0 cg0Var2 = this.f413172g;
            return cg0Var2 != null ? i17 + gl5.a.i(5, cg0Var2.computeSize()) : i17;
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
                bg0 bg0Var = new bg0();
                if (bArr2 != null && bArr2.length > 0) {
                    bg0Var.parseFrom(bArr2);
                }
                linkedList2.add(bg0Var);
            }
            return 0;
        }
        if (iIntValue == 3) {
            this.f413170e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                yf0 yf0Var = new yf0();
                if (bArr3 != null && bArr3.length > 0) {
                    yf0Var.parseFrom(bArr3);
                }
                linkedList.add(yf0Var);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            cg0 cg0Var3 = new cg0();
            if (bArr4 != null && bArr4.length > 0) {
                cg0Var3.parseFrom(bArr4);
            }
            this.f413172g = cg0Var3;
        }
        return 0;
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
