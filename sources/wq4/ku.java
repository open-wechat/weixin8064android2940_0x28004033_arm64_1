package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ku extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403448d;

    /* renamed from: e, reason: collision with root package name */
    public int f403449e;

    /* renamed from: f, reason: collision with root package name */
    public String f403450f;

    /* renamed from: g, reason: collision with root package name */
    public String f403451g;

    /* renamed from: h, reason: collision with root package name */
    public int f403452h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403453i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f403454m = false;

    /* renamed from: n, reason: collision with root package name */
    public String f403455n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ku)) {
            return false;
        }
        ku kuVar = (ku) fVar;
        return oy0.f.a(this.BaseRequest, kuVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f403448d), Integer.valueOf(kuVar.f403448d)) && oy0.f.a(Integer.valueOf(this.f403449e), Integer.valueOf(kuVar.f403449e)) && oy0.f.a(this.f403450f, kuVar.f403450f) && oy0.f.a(this.f403451g, kuVar.f403451g) && oy0.f.a(Integer.valueOf(this.f403452h), Integer.valueOf(kuVar.f403452h)) && oy0.f.a(this.f403453i, kuVar.f403453i) && oy0.f.a(Boolean.valueOf(this.f403454m), Boolean.valueOf(kuVar.f403454m)) && oy0.f.a(this.f403455n, kuVar.f403455n);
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
            aVar.e(2, this.f403448d);
            aVar.e(3, this.f403449e);
            String str = this.f403450f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f403451g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f403452h);
            com.tencent.mm.protobuf.g gVar = this.f403453i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.a(8, this.f403454m);
            String str3 = this.f403455n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403448d) + gl5.a.e(3, this.f403449e);
            String str4 = this.f403450f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            String str5 = this.f403451g;
            if (str5 != null) {
                i17 += gl5.a.j(5, str5);
            }
            int iE = i17 + gl5.a.e(6, this.f403452h);
            com.tencent.mm.protobuf.g gVar2 = this.f403453i;
            if (gVar2 != null) {
                iE += gl5.a.b(7, gVar2);
            }
            int iA = iE + gl5.a.a(8, this.f403454m);
            String str6 = this.f403455n;
            return str6 != null ? iA + gl5.a.j(9, str6) : iA;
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
        ku kuVar = (ku) objArr[1];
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
                    kuVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                kuVar.f403448d = aVar3.g(iIntValue);
                return 0;
            case 3:
                kuVar.f403449e = aVar3.g(iIntValue);
                return 0;
            case 4:
                kuVar.f403450f = aVar3.k(iIntValue);
                return 0;
            case 5:
                kuVar.f403451g = aVar3.k(iIntValue);
                return 0;
            case 6:
                kuVar.f403452h = aVar3.g(iIntValue);
                return 0;
            case 7:
                kuVar.f403453i = aVar3.d(iIntValue);
                return 0;
            case 8:
                kuVar.f403454m = aVar3.c(iIntValue);
                return 0;
            case 9:
                kuVar.f403455n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
