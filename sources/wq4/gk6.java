package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gk6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f400007d;

    /* renamed from: e, reason: collision with root package name */
    public long f400008e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f400009f;

    /* renamed from: g, reason: collision with root package name */
    public String f400010g;

    /* renamed from: h, reason: collision with root package name */
    public String f400011h;

    /* renamed from: i, reason: collision with root package name */
    public int f400012i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gk6)) {
            return false;
        }
        gk6 gk6Var = (gk6) fVar;
        return oy0.f.a(this.BaseRequest, gk6Var.BaseRequest) && oy0.f.a(this.f400007d, gk6Var.f400007d) && oy0.f.a(Long.valueOf(this.f400008e), Long.valueOf(gk6Var.f400008e)) && oy0.f.a(this.f400009f, gk6Var.f400009f) && oy0.f.a(this.f400010g, gk6Var.f400010g) && oy0.f.a(this.f400011h, gk6Var.f400011h) && oy0.f.a(Integer.valueOf(this.f400012i), Integer.valueOf(gk6Var.f400012i));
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
            String str = this.f400007d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f400008e);
            nh5 nh5Var = this.f400009f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f400009f.writeFields(aVar);
            }
            String str2 = this.f400010g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f400011h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.e(7, this.f400012i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f400007d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iH = i17 + gl5.a.h(3, this.f400008e);
            nh5 nh5Var2 = this.f400009f;
            if (nh5Var2 != null) {
                iH += gl5.a.i(4, nh5Var2.computeSize());
            }
            String str5 = this.f400010g;
            if (str5 != null) {
                iH += gl5.a.j(5, str5);
            }
            String str6 = this.f400011h;
            if (str6 != null) {
                iH += gl5.a.j(6, str6);
            }
            return iH + gl5.a.e(7, this.f400012i);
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
        gk6 gk6Var = (gk6) objArr[1];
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
                    gk6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                gk6Var.f400007d = aVar3.k(iIntValue);
                return 0;
            case 3:
                gk6Var.f400008e = aVar3.i(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    gk6Var.f400009f = nh5Var3;
                }
                return 0;
            case 5:
                gk6Var.f400010g = aVar3.k(iIntValue);
                return 0;
            case 6:
                gk6Var.f400011h = aVar3.k(iIntValue);
                return 0;
            case 7:
                gk6Var.f400012i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
