package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class zn6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f416252d;

    /* renamed from: e, reason: collision with root package name */
    public int f416253e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f416254f;

    /* renamed from: g, reason: collision with root package name */
    public int f416255g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f416256h;

    /* renamed from: i, reason: collision with root package name */
    public int f416257i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f416258m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f416259n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zn6)) {
            return false;
        }
        zn6 zn6Var = (zn6) fVar;
        return oy0.f.a(this.BaseRequest, zn6Var.BaseRequest) && oy0.f.a(this.f416252d, zn6Var.f416252d) && oy0.f.a(Integer.valueOf(this.f416253e), Integer.valueOf(zn6Var.f416253e)) && oy0.f.a(this.f416254f, zn6Var.f416254f) && oy0.f.a(Integer.valueOf(this.f416255g), Integer.valueOf(zn6Var.f416255g)) && oy0.f.a(Boolean.valueOf(this.f416256h), Boolean.valueOf(zn6Var.f416256h)) && oy0.f.a(Integer.valueOf(this.f416257i), Integer.valueOf(zn6Var.f416257i)) && oy0.f.a(this.f416258m, zn6Var.f416258m) && oy0.f.a(this.f416259n, zn6Var.f416259n);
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
            String str = this.f416252d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f416253e);
            com.tencent.mm.protobuf.g gVar = this.f416254f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f416255g);
            aVar.a(6, this.f416256h);
            aVar.e(7, this.f416257i);
            com.tencent.mm.protobuf.g gVar2 = this.f416258m;
            if (gVar2 != null) {
                aVar.b(8, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f416259n;
            if (gVar3 != null) {
                aVar.b(9, gVar3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f416252d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f416253e);
            com.tencent.mm.protobuf.g gVar4 = this.f416254f;
            if (gVar4 != null) {
                iE += gl5.a.b(4, gVar4);
            }
            int iE2 = iE + gl5.a.e(5, this.f416255g) + gl5.a.a(6, this.f416256h) + gl5.a.e(7, this.f416257i);
            com.tencent.mm.protobuf.g gVar5 = this.f416258m;
            if (gVar5 != null) {
                iE2 += gl5.a.b(8, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f416259n;
            return gVar6 != null ? iE2 + gl5.a.b(9, gVar6) : iE2;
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
        zn6 zn6Var = (zn6) objArr[1];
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
                    zn6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                zn6Var.f416252d = aVar3.k(iIntValue);
                return 0;
            case 3:
                zn6Var.f416253e = aVar3.g(iIntValue);
                return 0;
            case 4:
                zn6Var.f416254f = aVar3.d(iIntValue);
                return 0;
            case 5:
                zn6Var.f416255g = aVar3.g(iIntValue);
                return 0;
            case 6:
                zn6Var.f416256h = aVar3.c(iIntValue);
                return 0;
            case 7:
                zn6Var.f416257i = aVar3.g(iIntValue);
                return 0;
            case 8:
                zn6Var.f416258m = aVar3.d(iIntValue);
                return 0;
            case 9:
                zn6Var.f416259n = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
