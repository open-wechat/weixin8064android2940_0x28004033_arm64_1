package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class a93 extends df5 {

    /* renamed from: d */
    public int f394549d;

    /* renamed from: e */
    public String f394550e;

    /* renamed from: f */
    public int f394551f;

    /* renamed from: h */
    public int f394553h;

    /* renamed from: m */
    public int f394555m;

    /* renamed from: g */
    public LinkedList f394552g = new LinkedList();

    /* renamed from: i */
    public LinkedList f394554i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a93)) {
            return false;
        }
        a93 a93Var = (a93) fVar;
        return oy0.f.a(this.BaseRequest, a93Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f394549d), Integer.valueOf(a93Var.f394549d)) && oy0.f.a(this.f394550e, a93Var.f394550e) && oy0.f.a(Integer.valueOf(this.f394551f), Integer.valueOf(a93Var.f394551f)) && oy0.f.a(this.f394552g, a93Var.f394552g) && oy0.f.a(Integer.valueOf(this.f394553h), Integer.valueOf(a93Var.f394553h)) && oy0.f.a(this.f394554i, a93Var.f394554i) && oy0.f.a(Integer.valueOf(this.f394555m), Integer.valueOf(a93Var.f394555m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f394549d);
            String str = this.f394550e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f394551f);
            aVar.g(5, 8, this.f394552g);
            aVar.e(6, this.f394553h);
            aVar.g(7, 8, this.f394554i);
            aVar.e(8, this.f394555m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f394549d);
            String str2 = this.f394550e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            return i17 + gl5.a.e(4, this.f394551f) + gl5.a.g(5, 8, this.f394552g) + gl5.a.e(6, this.f394553h) + gl5.a.g(7, 8, this.f394554i) + gl5.a.e(8, this.f394555m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f394552g.clear();
            this.f394554i.clear();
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
        a93 a93Var = (a93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    a93Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                a93Var.f394549d = aVar3.g(iIntValue);
                return 0;
            case 3:
                a93Var.f394550e = aVar3.k(iIntValue);
                return 0;
            case 4:
                a93Var.f394551f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fc4 fc4Var = new fc4();
                    if (bArr3 != null && bArr3.length > 0) {
                        fc4Var.parseFrom(bArr3);
                    }
                    a93Var.f394552g.add(fc4Var);
                }
                return 0;
            case 6:
                a93Var.f394553h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    j34 j34Var = new j34();
                    if (bArr4 != null && bArr4.length > 0) {
                        j34Var.parseFrom(bArr4);
                    }
                    a93Var.f394554i.add(j34Var);
                }
                return 0;
            case 8:
                a93Var.f394555m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
