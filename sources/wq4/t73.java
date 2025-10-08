package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t73 extends yf5 {

    /* renamed from: d */
    public int f410528d;

    /* renamed from: e */
    public int f410529e;

    /* renamed from: f */
    public final LinkedList f410530f = new LinkedList();

    /* renamed from: g */
    public String f410531g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t73)) {
            return false;
        }
        t73 t73Var = (t73) fVar;
        return oy0.f.a(this.BaseResponse, t73Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f410528d), Integer.valueOf(t73Var.f410528d)) && oy0.f.a(Integer.valueOf(this.f410529e), Integer.valueOf(t73Var.f410529e)) && oy0.f.a(this.f410530f, t73Var.f410530f) && oy0.f.a(this.f410531g, t73Var.f410531g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410530f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f410528d);
            aVar.e(3, this.f410529e);
            aVar.g(4, 8, linkedList);
            String str = this.f410531g;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410528d) + gl5.a.e(3, this.f410529e) + gl5.a.g(4, 8, linkedList);
            String str2 = this.f410531g;
            return str2 != null ? i17 + gl5.a.j(5, str2) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        t73 t73Var = (t73) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                t73Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            t73Var.f410528d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            t73Var.f410529e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            t73Var.f410531g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
            zs3 zs3Var = new zs3();
            if (bArr3 != null && bArr3.length > 0) {
                zs3Var.parseFrom(bArr3);
            }
            t73Var.f410530f.add(zs3Var);
        }
        return 0;
    }
}
