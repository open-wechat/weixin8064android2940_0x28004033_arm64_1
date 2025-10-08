package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tj5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public oh5 f410809d;

    /* renamed from: e, reason: collision with root package name */
    public int f410810e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f410811f;

    /* renamed from: g, reason: collision with root package name */
    public int f410812g;

    /* renamed from: h, reason: collision with root package name */
    public int f410813h;

    /* renamed from: i, reason: collision with root package name */
    public int f410814i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tj5)) {
            return false;
        }
        tj5 tj5Var = (tj5) fVar;
        return oy0.f.a(this.BaseRequest, tj5Var.BaseRequest) && oy0.f.a(this.f410809d, tj5Var.f410809d) && oy0.f.a(Integer.valueOf(this.f410810e), Integer.valueOf(tj5Var.f410810e)) && oy0.f.a(this.f410811f, tj5Var.f410811f) && oy0.f.a(Integer.valueOf(this.f410812g), Integer.valueOf(tj5Var.f410812g)) && oy0.f.a(Integer.valueOf(this.f410813h), Integer.valueOf(tj5Var.f410813h)) && oy0.f.a(Integer.valueOf(this.f410814i), Integer.valueOf(tj5Var.f410814i));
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
            oh5 oh5Var = this.f410809d;
            if (oh5Var != null) {
                aVar.i(2, oh5Var.computeSize());
                this.f410809d.writeFields(aVar);
            }
            aVar.e(3, this.f410810e);
            nh5 nh5Var = this.f410811f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f410811f.writeFields(aVar);
            }
            aVar.e(5, this.f410812g);
            aVar.e(6, this.f410813h);
            aVar.e(7, this.f410814i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            oh5 oh5Var2 = this.f410809d;
            if (oh5Var2 != null) {
                i17 += gl5.a.i(2, oh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f410810e);
            nh5 nh5Var2 = this.f410811f;
            if (nh5Var2 != null) {
                iE += gl5.a.i(4, nh5Var2.computeSize());
            }
            return iE + gl5.a.e(5, this.f410812g) + gl5.a.e(6, this.f410813h) + gl5.a.e(7, this.f410814i);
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
        tj5 tj5Var = (tj5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    tj5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oh5 oh5Var3 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var3.b(bArr2);
                    }
                    tj5Var.f410809d = oh5Var3;
                }
                return 0;
            case 3:
                tj5Var.f410810e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var3 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var3.b(bArr3);
                    }
                    tj5Var.f410811f = nh5Var3;
                }
                return 0;
            case 5:
                tj5Var.f410812g = aVar3.g(iIntValue);
                return 0;
            case 6:
                tj5Var.f410813h = aVar3.g(iIntValue);
                return 0;
            case 7:
                tj5Var.f410814i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
