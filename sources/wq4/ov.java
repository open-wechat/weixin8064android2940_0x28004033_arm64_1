package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ov extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406823d;

    /* renamed from: e, reason: collision with root package name */
    public String f406824e;

    /* renamed from: f, reason: collision with root package name */
    public we6 f406825f;

    /* renamed from: g, reason: collision with root package name */
    public String f406826g;

    /* renamed from: h, reason: collision with root package name */
    public cq3 f406827h;

    /* renamed from: i, reason: collision with root package name */
    public cq3 f406828i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ov)) {
            return false;
        }
        ov ovVar = (ov) fVar;
        return oy0.f.a(this.BaseResponse, ovVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406823d), Integer.valueOf(ovVar.f406823d)) && oy0.f.a(this.f406824e, ovVar.f406824e) && oy0.f.a(this.f406825f, ovVar.f406825f) && oy0.f.a(this.f406826g, ovVar.f406826g) && oy0.f.a(this.f406827h, ovVar.f406827h) && oy0.f.a(this.f406828i, ovVar.f406828i);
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
            aVar.e(2, this.f406823d);
            String str = this.f406824e;
            if (str != null) {
                aVar.j(3, str);
            }
            we6 we6Var = this.f406825f;
            if (we6Var != null) {
                aVar.i(4, we6Var.computeSize());
                this.f406825f.writeFields(aVar);
            }
            String str2 = this.f406826g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            cq3 cq3Var = this.f406827h;
            if (cq3Var != null) {
                aVar.i(6, cq3Var.computeSize());
                this.f406827h.writeFields(aVar);
            }
            cq3 cq3Var2 = this.f406828i;
            if (cq3Var2 != null) {
                aVar.i(7, cq3Var2.computeSize());
                this.f406828i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406823d);
            String str3 = this.f406824e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            we6 we6Var2 = this.f406825f;
            if (we6Var2 != null) {
                i17 += gl5.a.i(4, we6Var2.computeSize());
            }
            String str4 = this.f406826g;
            if (str4 != null) {
                i17 += gl5.a.j(5, str4);
            }
            cq3 cq3Var3 = this.f406827h;
            if (cq3Var3 != null) {
                i17 += gl5.a.i(6, cq3Var3.computeSize());
            }
            cq3 cq3Var4 = this.f406828i;
            return cq3Var4 != null ? i17 + gl5.a.i(7, cq3Var4.computeSize()) : i17;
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
        ov ovVar = (ov) objArr[1];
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
                    ovVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ovVar.f406823d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ovVar.f406824e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    we6 we6Var3 = new we6();
                    if (bArr2 != null && bArr2.length > 0) {
                        we6Var3.parseFrom(bArr2);
                    }
                    ovVar.f406825f = we6Var3;
                }
                return 0;
            case 5:
                ovVar.f406826g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    cq3 cq3Var5 = new cq3();
                    if (bArr3 != null && bArr3.length > 0) {
                        cq3Var5.parseFrom(bArr3);
                    }
                    ovVar.f406827h = cq3Var5;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    cq3 cq3Var6 = new cq3();
                    if (bArr4 != null && bArr4.length > 0) {
                        cq3Var6.parseFrom(bArr4);
                    }
                    ovVar.f406828i = cq3Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
