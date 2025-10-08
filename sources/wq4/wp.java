package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class wp extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413595d;

    /* renamed from: e, reason: collision with root package name */
    public int f413596e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413597f;

    /* renamed from: g, reason: collision with root package name */
    public int f413598g;

    /* renamed from: h, reason: collision with root package name */
    public int f413599h;

    /* renamed from: i, reason: collision with root package name */
    public int f413600i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wp)) {
            return false;
        }
        wp wpVar = (wp) fVar;
        return oy0.f.a(this.BaseRequest, wpVar.BaseRequest) && oy0.f.a(this.f413595d, wpVar.f413595d) && oy0.f.a(Integer.valueOf(this.f413596e), Integer.valueOf(wpVar.f413596e)) && oy0.f.a(this.f413597f, wpVar.f413597f) && oy0.f.a(Integer.valueOf(this.f413598g), Integer.valueOf(wpVar.f413598g)) && oy0.f.a(Integer.valueOf(this.f413599h), Integer.valueOf(wpVar.f413599h)) && oy0.f.a(Integer.valueOf(this.f413600i), Integer.valueOf(wpVar.f413600i));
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
            com.tencent.mm.protobuf.g gVar = this.f413595d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f413596e);
            com.tencent.mm.protobuf.g gVar2 = this.f413597f;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            aVar.e(5, this.f413598g);
            aVar.e(6, this.f413599h);
            aVar.e(7, this.f413600i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar3 = this.f413595d;
            if (gVar3 != null) {
                i17 += gl5.a.b(2, gVar3);
            }
            int iE = i17 + gl5.a.e(3, this.f413596e);
            com.tencent.mm.protobuf.g gVar4 = this.f413597f;
            if (gVar4 != null) {
                iE += gl5.a.b(4, gVar4);
            }
            return iE + gl5.a.e(5, this.f413598g) + gl5.a.e(6, this.f413599h) + gl5.a.e(7, this.f413600i);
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
        wp wpVar = (wp) objArr[1];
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
                    wpVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                wpVar.f413595d = aVar3.d(iIntValue);
                return 0;
            case 3:
                wpVar.f413596e = aVar3.g(iIntValue);
                return 0;
            case 4:
                wpVar.f413597f = aVar3.d(iIntValue);
                return 0;
            case 5:
                wpVar.f413598g = aVar3.g(iIntValue);
                return 0;
            case 6:
                wpVar.f413599h = aVar3.g(iIntValue);
                return 0;
            case 7:
                wpVar.f413600i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
