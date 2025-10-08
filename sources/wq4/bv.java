package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bv extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395931d;

    /* renamed from: e, reason: collision with root package name */
    public String f395932e;

    /* renamed from: f, reason: collision with root package name */
    public String f395933f;

    /* renamed from: g, reason: collision with root package name */
    public String f395934g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f395935h;

    /* renamed from: i, reason: collision with root package name */
    public String f395936i;

    /* renamed from: m, reason: collision with root package name */
    public int f395937m;

    /* renamed from: n, reason: collision with root package name */
    public bu6 f395938n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f395939o;

    /* renamed from: p, reason: collision with root package name */
    public jh5 f395940p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bv)) {
            return false;
        }
        bv bvVar = (bv) fVar;
        return oy0.f.a(this.BaseResponse, bvVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395931d), Integer.valueOf(bvVar.f395931d)) && oy0.f.a(this.f395932e, bvVar.f395932e) && oy0.f.a(this.f395933f, bvVar.f395933f) && oy0.f.a(this.f395934g, bvVar.f395934g) && oy0.f.a(Boolean.valueOf(this.f395935h), Boolean.valueOf(bvVar.f395935h)) && oy0.f.a(this.f395936i, bvVar.f395936i) && oy0.f.a(Integer.valueOf(this.f395937m), Integer.valueOf(bvVar.f395937m)) && oy0.f.a(this.f395938n, bvVar.f395938n) && oy0.f.a(Boolean.valueOf(this.f395939o), Boolean.valueOf(bvVar.f395939o)) && oy0.f.a(this.f395940p, bvVar.f395940p);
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
            aVar.e(2, this.f395931d);
            String str = this.f395932e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f395933f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f395934g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.a(6, this.f395935h);
            String str4 = this.f395936i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f395937m);
            bu6 bu6Var = this.f395938n;
            if (bu6Var != null) {
                aVar.i(9, bu6Var.computeSize());
                this.f395938n.writeFields(aVar);
            }
            aVar.a(10, this.f395939o);
            jh5 jh5Var = this.f395940p;
            if (jh5Var != null) {
                aVar.i(11, jh5Var.computeSize());
                this.f395940p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395931d);
            String str5 = this.f395932e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            String str6 = this.f395933f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f395934g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            int iA = i17 + gl5.a.a(6, this.f395935h);
            String str8 = this.f395936i;
            if (str8 != null) {
                iA += gl5.a.j(7, str8);
            }
            int iE = iA + gl5.a.e(8, this.f395937m);
            bu6 bu6Var2 = this.f395938n;
            if (bu6Var2 != null) {
                iE += gl5.a.i(9, bu6Var2.computeSize());
            }
            int iA2 = iE + gl5.a.a(10, this.f395939o);
            jh5 jh5Var2 = this.f395940p;
            return jh5Var2 != null ? iA2 + gl5.a.i(11, jh5Var2.computeSize()) : iA2;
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
        bv bvVar = (bv) objArr[1];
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
                    bvVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                bvVar.f395931d = aVar3.g(iIntValue);
                return 0;
            case 3:
                bvVar.f395932e = aVar3.k(iIntValue);
                return 0;
            case 4:
                bvVar.f395933f = aVar3.k(iIntValue);
                return 0;
            case 5:
                bvVar.f395934g = aVar3.k(iIntValue);
                return 0;
            case 6:
                bvVar.f395935h = aVar3.c(iIntValue);
                return 0;
            case 7:
                bvVar.f395936i = aVar3.k(iIntValue);
                return 0;
            case 8:
                bvVar.f395937m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    bu6 bu6Var3 = new bu6();
                    if (bArr2 != null && bArr2.length > 0) {
                        bu6Var3.parseFrom(bArr2);
                    }
                    bvVar.f395938n = bu6Var3;
                }
                return 0;
            case 10:
                bvVar.f395939o = aVar3.c(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    jh5 jh5Var3 = new jh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        jh5Var3.parseFrom(bArr3);
                    }
                    bvVar.f395940p = jh5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
