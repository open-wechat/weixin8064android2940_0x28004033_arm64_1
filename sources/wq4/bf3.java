package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bf3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395523d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f395524e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f395525f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f395526g;

    /* renamed from: h, reason: collision with root package name */
    public int f395527h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bf3)) {
            return false;
        }
        bf3 bf3Var = (bf3) fVar;
        return oy0.f.a(this.BaseResponse, bf3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395523d), Integer.valueOf(bf3Var.f395523d)) && oy0.f.a(this.f395524e, bf3Var.f395524e) && oy0.f.a(this.f395525f, bf3Var.f395525f) && oy0.f.a(this.f395526g, bf3Var.f395526g) && oy0.f.a(Integer.valueOf(this.f395527h), Integer.valueOf(bf3Var.f395527h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395524e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f395523d);
            aVar.g(3, 8, linkedList);
            String str = this.f395525f;
            if (str != null) {
                aVar.j(4, str);
            }
            nh5 nh5Var = this.f395526g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f395526g.writeFields(aVar);
            }
            aVar.e(6, this.f395527h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395523d) + gl5.a.g(3, 8, linkedList);
            String str2 = this.f395525f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            nh5 nh5Var2 = this.f395526g;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(5, nh5Var2.computeSize());
            }
            return i17 + gl5.a.e(6, this.f395527h);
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
        bf3 bf3Var = (bf3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    bf3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                bf3Var.f395523d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var.b(bArr3);
                    }
                    bf3Var.f395524e.add(oh5Var);
                }
                return 0;
            case 4:
                bf3Var.f395525f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var3 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var3.b(bArr4);
                    }
                    bf3Var.f395526g = nh5Var3;
                }
                return 0;
            case 6:
                bf3Var.f395527h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
