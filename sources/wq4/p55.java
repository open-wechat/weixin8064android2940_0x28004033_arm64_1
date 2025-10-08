package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p55 extends yf5 {

    /* renamed from: d */
    public int f407126d;

    /* renamed from: e */
    public String f407127e;

    /* renamed from: f */
    public final LinkedList f407128f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f407129g = new LinkedList();

    /* renamed from: h */
    public String f407130h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p55)) {
            return false;
        }
        p55 p55Var = (p55) fVar;
        return oy0.f.a(this.BaseResponse, p55Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f407126d), Integer.valueOf(p55Var.f407126d)) && oy0.f.a(this.f407127e, p55Var.f407127e) && oy0.f.a(this.f407128f, p55Var.f407128f) && oy0.f.a(this.f407129g, p55Var.f407129g) && oy0.f.a(this.f407130h, p55Var.f407130h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407129g;
        LinkedList linkedList2 = this.f407128f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f407126d);
            String str = this.f407127e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 8, linkedList);
            String str2 = this.f407130h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407126d);
            String str3 = this.f407127e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 8, linkedList);
            String str4 = this.f407130h;
            return str4 != null ? iG + gl5.a.j(6, str4) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        p55 p55Var = (p55) objArr[1];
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
                    p55Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                p55Var.f407126d = aVar3.g(iIntValue);
                return 0;
            case 3:
                p55Var.f407127e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    jc6 jc6Var = new jc6();
                    if (bArr3 != null && bArr3.length > 0) {
                        jc6Var.parseFrom(bArr3);
                    }
                    p55Var.f407128f.add(jc6Var);
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    jc6 jc6Var2 = new jc6();
                    if (bArr4 != null && bArr4.length > 0) {
                        jc6Var2.parseFrom(bArr4);
                    }
                    p55Var.f407129g.add(jc6Var2);
                }
                return 0;
            case 6:
                p55Var.f407130h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
