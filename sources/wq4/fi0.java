package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class fi0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f399094d;

    /* renamed from: e, reason: collision with root package name */
    public String f399095e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f399096f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f399097g;

    /* renamed from: h, reason: collision with root package name */
    public fl5.a f399098h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fi0)) {
            return false;
        }
        fi0 fi0Var = (fi0) fVar;
        return oy0.f.a(this.BaseResponse, fi0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f399094d), Integer.valueOf(fi0Var.f399094d)) && oy0.f.a(this.f399095e, fi0Var.f399095e) && oy0.f.a(this.f399096f, fi0Var.f399096f) && oy0.f.a(Integer.valueOf(this.f399097g), Integer.valueOf(fi0Var.f399097g)) && oy0.f.a(this.f399098h, fi0Var.f399098h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399096f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f399094d);
            String str = this.f399095e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f399097g);
            fl5.a aVar2 = this.f399098h;
            if (aVar2 != null) {
                aVar.i(6, aVar2.computeSize());
                this.f399098h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f399094d);
            String str2 = this.f399095e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f399097g);
            fl5.a aVar3 = this.f399098h;
            return aVar3 != null ? iG + gl5.a.i(6, aVar3.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar4 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        fi0 fi0Var = (fi0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    fi0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                fi0Var.f399094d = aVar5.g(iIntValue);
                return 0;
            case 3:
                fi0Var.f399095e = aVar5.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fl5.i iVar = new fl5.i();
                    if (bArr3 != null && bArr3.length > 0) {
                        iVar.parseFrom(bArr3);
                    }
                    fi0Var.f399096f.add(iVar);
                }
                return 0;
            case 5:
                fi0Var.f399097g = aVar5.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar5.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    fl5.a aVar6 = new fl5.a();
                    if (bArr4 != null && bArr4.length > 0) {
                        aVar6.parseFrom(bArr4);
                    }
                    fi0Var.f399098h = aVar6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
