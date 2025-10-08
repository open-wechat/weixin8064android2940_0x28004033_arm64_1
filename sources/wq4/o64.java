package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class o64 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406337d;

    /* renamed from: e, reason: collision with root package name */
    public String f406338e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406339f;

    /* renamed from: g, reason: collision with root package name */
    public int f406340g;

    /* renamed from: h, reason: collision with root package name */
    public int f406341h;

    /* renamed from: i, reason: collision with root package name */
    public int f406342i;

    /* renamed from: m, reason: collision with root package name */
    public int f406343m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o64)) {
            return false;
        }
        o64 o64Var = (o64) fVar;
        return oy0.f.a(this.BaseRequest, o64Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f406337d), Integer.valueOf(o64Var.f406337d)) && oy0.f.a(this.f406338e, o64Var.f406338e) && oy0.f.a(this.f406339f, o64Var.f406339f) && oy0.f.a(Integer.valueOf(this.f406340g), Integer.valueOf(o64Var.f406340g)) && oy0.f.a(Integer.valueOf(this.f406341h), Integer.valueOf(o64Var.f406341h)) && oy0.f.a(Integer.valueOf(this.f406342i), Integer.valueOf(o64Var.f406342i)) && oy0.f.a(Integer.valueOf(this.f406343m), Integer.valueOf(o64Var.f406343m));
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
            aVar.e(2, this.f406337d);
            String str = this.f406338e;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f406339f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f406340g);
            aVar.e(6, this.f406341h);
            aVar.e(7, this.f406342i);
            aVar.e(8, this.f406343m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f406337d);
            String str2 = this.f406338e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f406339f;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            return i17 + gl5.a.e(5, this.f406340g) + gl5.a.e(6, this.f406341h) + gl5.a.e(7, this.f406342i) + gl5.a.e(8, this.f406343m);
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
        o64 o64Var = (o64) objArr[1];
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
                    o64Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                o64Var.f406337d = aVar3.g(iIntValue);
                return 0;
            case 3:
                o64Var.f406338e = aVar3.k(iIntValue);
                return 0;
            case 4:
                o64Var.f406339f = aVar3.d(iIntValue);
                return 0;
            case 5:
                o64Var.f406340g = aVar3.g(iIntValue);
                return 0;
            case 6:
                o64Var.f406341h = aVar3.g(iIntValue);
                return 0;
            case 7:
                o64Var.f406342i = aVar3.g(iIntValue);
                return 0;
            case 8:
                o64Var.f406343m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
