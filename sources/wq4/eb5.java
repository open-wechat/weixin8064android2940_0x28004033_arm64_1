package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class eb5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f398088d;

    /* renamed from: e, reason: collision with root package name */
    public int f398089e;

    /* renamed from: f, reason: collision with root package name */
    public lj6 f398090f;

    /* renamed from: g, reason: collision with root package name */
    public int f398091g;

    /* renamed from: h, reason: collision with root package name */
    public xa6 f398092h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eb5)) {
            return false;
        }
        eb5 eb5Var = (eb5) fVar;
        return oy0.f.a(this.BaseRequest, eb5Var.BaseRequest) && oy0.f.a(this.f398088d, eb5Var.f398088d) && oy0.f.a(Integer.valueOf(this.f398089e), Integer.valueOf(eb5Var.f398089e)) && oy0.f.a(this.f398090f, eb5Var.f398090f) && oy0.f.a(Integer.valueOf(this.f398091g), Integer.valueOf(eb5Var.f398091g)) && oy0.f.a(this.f398092h, eb5Var.f398092h);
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
            String str = this.f398088d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f398089e);
            lj6 lj6Var = this.f398090f;
            if (lj6Var != null) {
                aVar.i(4, lj6Var.computeSize());
                this.f398090f.writeFields(aVar);
            }
            aVar.e(5, this.f398091g);
            xa6 xa6Var = this.f398092h;
            if (xa6Var != null) {
                aVar.i(6, xa6Var.computeSize());
                this.f398092h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f398088d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f398089e);
            lj6 lj6Var2 = this.f398090f;
            if (lj6Var2 != null) {
                iE += gl5.a.i(4, lj6Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f398091g);
            xa6 xa6Var2 = this.f398092h;
            return xa6Var2 != null ? iE2 + gl5.a.i(6, xa6Var2.computeSize()) : iE2;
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
        eb5 eb5Var = (eb5) objArr[1];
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
                    eb5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                eb5Var.f398088d = aVar3.k(iIntValue);
                return 0;
            case 3:
                eb5Var.f398089e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    lj6 lj6Var3 = new lj6();
                    if (bArr2 != null && bArr2.length > 0) {
                        lj6Var3.parseFrom(bArr2);
                    }
                    eb5Var.f398090f = lj6Var3;
                }
                return 0;
            case 5:
                eb5Var.f398091g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    xa6 xa6Var3 = new xa6();
                    if (bArr3 != null && bArr3.length > 0) {
                        xa6Var3.parseFrom(bArr3);
                    }
                    eb5Var.f398092h = xa6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
