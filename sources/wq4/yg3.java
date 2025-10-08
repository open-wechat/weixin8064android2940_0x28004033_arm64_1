package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class yg3 extends yf5 {

    /* renamed from: d */
    public jj6 f415161d;

    /* renamed from: e */
    public String f415162e;

    /* renamed from: f */
    public String f415163f;

    /* renamed from: g */
    public o6 f415164g;

    /* renamed from: h */
    public oj6 f415165h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yg3)) {
            return false;
        }
        yg3 yg3Var = (yg3) fVar;
        return oy0.f.a(this.BaseResponse, yg3Var.BaseResponse) && oy0.f.a(this.f415161d, yg3Var.f415161d) && oy0.f.a(this.f415162e, yg3Var.f415162e) && oy0.f.a(this.f415163f, yg3Var.f415163f) && oy0.f.a(this.f415164g, yg3Var.f415164g) && oy0.f.a(this.f415165h, yg3Var.f415165h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            jj6 jj6Var = this.f415161d;
            if (jj6Var != null) {
                aVar.i(2, jj6Var.computeSize());
                this.f415161d.writeFields(aVar);
            }
            String str = this.f415162e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f415163f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            o6 o6Var = this.f415164g;
            if (o6Var != null) {
                aVar.i(5, o6Var.computeSize());
                this.f415164g.writeFields(aVar);
            }
            oj6 oj6Var = this.f415165h;
            if (oj6Var != null) {
                aVar.i(6, oj6Var.computeSize());
                this.f415165h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            jj6 jj6Var2 = this.f415161d;
            if (jj6Var2 != null) {
                i17 += gl5.a.i(2, jj6Var2.computeSize());
            }
            String str3 = this.f415162e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f415163f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            o6 o6Var2 = this.f415164g;
            if (o6Var2 != null) {
                i17 += gl5.a.i(5, o6Var2.computeSize());
            }
            oj6 oj6Var2 = this.f415165h;
            return oj6Var2 != null ? i17 + gl5.a.i(6, oj6Var2.computeSize()) : i17;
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
        yg3 yg3Var = (yg3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    yg3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    jj6 jj6Var3 = new jj6();
                    if (bArr2 != null && bArr2.length > 0) {
                        jj6Var3.parseFrom(bArr2);
                    }
                    yg3Var.f415161d = jj6Var3;
                }
                return 0;
            case 3:
                yg3Var.f415162e = aVar3.k(iIntValue);
                return 0;
            case 4:
                yg3Var.f415163f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    o6 o6Var3 = new o6();
                    if (bArr3 != null && bArr3.length > 0) {
                        o6Var3.parseFrom(bArr3);
                    }
                    yg3Var.f415164g = o6Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    oj6 oj6Var3 = new oj6();
                    if (bArr4 != null && bArr4.length > 0) {
                        oj6Var3.parseFrom(bArr4);
                    }
                    yg3Var.f415165h = oj6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
