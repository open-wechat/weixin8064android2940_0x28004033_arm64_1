package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class rk3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f409113d;

    /* renamed from: e, reason: collision with root package name */
    public String f409114e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f409115f;

    /* renamed from: g, reason: collision with root package name */
    public String f409116g;

    /* renamed from: h, reason: collision with root package name */
    public z25 f409117h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rk3)) {
            return false;
        }
        rk3 rk3Var = (rk3) fVar;
        return oy0.f.a(this.BaseRequest, rk3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f409113d), Integer.valueOf(rk3Var.f409113d)) && oy0.f.a(this.f409114e, rk3Var.f409114e) && oy0.f.a(this.f409115f, rk3Var.f409115f) && oy0.f.a(this.f409116g, rk3Var.f409116g) && oy0.f.a(this.f409117h, rk3Var.f409117h);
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
            aVar.e(2, this.f409113d);
            String str = this.f409114e;
            if (str != null) {
                aVar.j(3, str);
            }
            nh5 nh5Var = this.f409115f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f409115f.writeFields(aVar);
            }
            String str2 = this.f409116g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            z25 z25Var = this.f409117h;
            if (z25Var != null) {
                aVar.i(6, z25Var.computeSize());
                this.f409117h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f409113d);
            String str3 = this.f409114e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            nh5 nh5Var2 = this.f409115f;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(4, nh5Var2.computeSize());
            }
            String str4 = this.f409116g;
            if (str4 != null) {
                i17 += gl5.a.j(5, str4);
            }
            z25 z25Var2 = this.f409117h;
            return z25Var2 != null ? i17 + gl5.a.i(6, z25Var2.computeSize()) : i17;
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
        rk3 rk3Var = (rk3) objArr[1];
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
                    rk3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                rk3Var.f409113d = aVar3.g(iIntValue);
                return 0;
            case 3:
                rk3Var.f409114e = aVar3.k(iIntValue);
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
                    rk3Var.f409115f = nh5Var3;
                }
                return 0;
            case 5:
                rk3Var.f409116g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    z25 z25Var3 = new z25();
                    if (bArr3 != null && bArr3.length > 0) {
                        z25Var3.parseFrom(bArr3);
                    }
                    rk3Var.f409117h = z25Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
