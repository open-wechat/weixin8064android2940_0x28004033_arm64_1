package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class um4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411774d;

    /* renamed from: e, reason: collision with root package name */
    public int f411775e;

    /* renamed from: f, reason: collision with root package name */
    public String f411776f;

    /* renamed from: g, reason: collision with root package name */
    public String f411777g;

    /* renamed from: h, reason: collision with root package name */
    public long f411778h;

    /* renamed from: i, reason: collision with root package name */
    public String f411779i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof um4)) {
            return false;
        }
        um4 um4Var = (um4) fVar;
        return oy0.f.a(this.BaseRequest, um4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f411774d), Integer.valueOf(um4Var.f411774d)) && oy0.f.a(Integer.valueOf(this.f411775e), Integer.valueOf(um4Var.f411775e)) && oy0.f.a(this.f411776f, um4Var.f411776f) && oy0.f.a(this.f411777g, um4Var.f411777g) && oy0.f.a(Long.valueOf(this.f411778h), Long.valueOf(um4Var.f411778h)) && oy0.f.a(this.f411779i, um4Var.f411779i);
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
            aVar.e(2, this.f411774d);
            aVar.e(3, this.f411775e);
            String str = this.f411776f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f411777g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.h(6, this.f411778h);
            String str3 = this.f411779i;
            if (str3 != null) {
                aVar.j(100, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f411774d) + gl5.a.e(3, this.f411775e);
            String str4 = this.f411776f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f411777g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            int iH = i17 + gl5.a.h(6, this.f411778h);
            String str6 = this.f411779i;
            return str6 != null ? iH + gl5.a.j(100, str6) : iH;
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
        um4 um4Var = (um4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            um4Var.f411779i = aVar3.k(iIntValue);
            return 0;
        }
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
                    um4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                um4Var.f411774d = aVar3.g(iIntValue);
                return 0;
            case 3:
                um4Var.f411775e = aVar3.g(iIntValue);
                return 0;
            case 4:
                um4Var.f411776f = aVar3.k(iIntValue);
                return 0;
            case 5:
                um4Var.f411777g = aVar3.k(iIntValue);
                return 0;
            case 6:
                um4Var.f411778h = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
