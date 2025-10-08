package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d53 extends yf5 {

    /* renamed from: d */
    public zv4 f397131d;

    /* renamed from: e */
    public final LinkedList f397132e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f397133f = new LinkedList();

    /* renamed from: g */
    public int f397134g;

    static {
        new d53();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public d53 parseFrom(byte[] bArr) {
        return (d53) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d53)) {
            return false;
        }
        d53 d53Var = (d53) fVar;
        return oy0.f.a(this.BaseResponse, d53Var.BaseResponse) && oy0.f.a(this.f397131d, d53Var.f397131d) && oy0.f.a(this.f397132e, d53Var.f397132e) && oy0.f.a(this.f397133f, d53Var.f397133f) && oy0.f.a(Integer.valueOf(this.f397134g), Integer.valueOf(d53Var.f397134g));
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d53();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397133f;
        LinkedList linkedList2 = this.f397132e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            zv4 zv4Var = this.f397131d;
            if (zv4Var != null) {
                aVar.i(2, zv4Var.computeSize());
                this.f397131d.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f397134g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            zv4 zv4Var2 = this.f397131d;
            if (zv4Var2 != null) {
                i17 += gl5.a.i(2, zv4Var2.computeSize());
            }
            return i17 + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f397134g);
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
                zv4 zv4Var3 = new zv4();
                if (bArr2 != null && bArr2.length > 0) {
                    zv4Var3.parseFrom(bArr2);
                }
                this.f397131d = zv4Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                gg0 gg0Var = new gg0();
                if (bArr3 != null && bArr3.length > 0) {
                    gg0Var.parseFrom(bArr3);
                }
                linkedList2.add(gg0Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            this.f397134g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            af0 af0Var = new af0();
            if (bArr4 != null && bArr4.length > 0) {
                af0Var.parseFrom(bArr4);
            }
            linkedList.add(af0Var);
        }
        return 0;
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
