package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ey extends yf5 {

    /* renamed from: d */
    public int f398608d;

    /* renamed from: e */
    public String f398609e;

    /* renamed from: f */
    public hl3 f398610f;

    /* renamed from: g */
    public final LinkedList f398611g = new LinkedList();

    /* renamed from: h */
    public String f398612h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ey)) {
            return false;
        }
        ey eyVar = (ey) fVar;
        return oy0.f.a(this.BaseResponse, eyVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f398608d), Integer.valueOf(eyVar.f398608d)) && oy0.f.a(this.f398609e, eyVar.f398609e) && oy0.f.a(this.f398610f, eyVar.f398610f) && oy0.f.a(this.f398611g, eyVar.f398611g) && oy0.f.a(this.f398612h, eyVar.f398612h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398611g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f398608d);
            String str = this.f398609e;
            if (str != null) {
                aVar.j(3, str);
            }
            hl3 hl3Var = this.f398610f;
            if (hl3Var != null) {
                aVar.i(4, hl3Var.computeSize());
                this.f398610f.writeFields(aVar);
            }
            aVar.g(5, 8, linkedList);
            String str2 = this.f398612h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398608d);
            String str3 = this.f398609e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            hl3 hl3Var2 = this.f398610f;
            if (hl3Var2 != null) {
                i17 += gl5.a.i(4, hl3Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(5, 8, linkedList);
            String str4 = this.f398612h;
            return str4 != null ? iG + gl5.a.j(6, str4) : iG;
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
        ey eyVar = (ey) objArr[1];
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
                    eyVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                eyVar.f398608d = aVar3.g(iIntValue);
                return 0;
            case 3:
                eyVar.f398609e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    hl3 hl3Var3 = new hl3();
                    if (bArr3 != null && bArr3.length > 0) {
                        hl3Var3.parseFrom(bArr3);
                    }
                    eyVar.f398610f = hl3Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    gl3 gl3Var = new gl3();
                    if (bArr4 != null && bArr4.length > 0) {
                        gl3Var.parseFrom(bArr4);
                    }
                    eyVar.f398611g.add(gl3Var);
                }
                return 0;
            case 6:
                eyVar.f398612h = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
