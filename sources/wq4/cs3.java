package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class cs3 extends df5 {

    /* renamed from: d */
    public String f396740d;

    /* renamed from: e */
    public LinkedList f396741e = new LinkedList();

    /* renamed from: f */
    public int f396742f;

    /* renamed from: g */
    public j17 f396743g;

    /* renamed from: h */
    public String f396744h;

    /* renamed from: i */
    public h27 f396745i;

    /* renamed from: m */
    public boolean f396746m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cs3)) {
            return false;
        }
        cs3 cs3Var = (cs3) fVar;
        return oy0.f.a(this.BaseRequest, cs3Var.BaseRequest) && oy0.f.a(this.f396740d, cs3Var.f396740d) && oy0.f.a(this.f396741e, cs3Var.f396741e) && oy0.f.a(Integer.valueOf(this.f396742f), Integer.valueOf(cs3Var.f396742f)) && oy0.f.a(this.f396743g, cs3Var.f396743g) && oy0.f.a(this.f396744h, cs3Var.f396744h) && oy0.f.a(this.f396745i, cs3Var.f396745i) && oy0.f.a(Boolean.valueOf(this.f396746m), Boolean.valueOf(cs3Var.f396746m));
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
            String str = this.f396740d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f396741e);
            aVar.e(4, this.f396742f);
            j17 j17Var = this.f396743g;
            if (j17Var != null) {
                aVar.i(5, j17Var.computeSize());
                this.f396743g.writeFields(aVar);
            }
            String str2 = this.f396744h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            h27 h27Var = this.f396745i;
            if (h27Var != null) {
                aVar.i(7, h27Var.computeSize());
                this.f396745i.writeFields(aVar);
            }
            aVar.a(8, this.f396746m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f396740d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iG = i17 + gl5.a.g(3, 1, this.f396741e) + gl5.a.e(4, this.f396742f);
            j17 j17Var2 = this.f396743g;
            if (j17Var2 != null) {
                iG += gl5.a.i(5, j17Var2.computeSize());
            }
            String str4 = this.f396744h;
            if (str4 != null) {
                iG += gl5.a.j(6, str4);
            }
            h27 h27Var2 = this.f396745i;
            if (h27Var2 != null) {
                iG += gl5.a.i(7, h27Var2.computeSize());
            }
            return iG + gl5.a.a(8, this.f396746m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f396741e.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        cs3 cs3Var = (cs3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    cs3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                cs3Var.f396740d = aVar3.k(iIntValue);
                return 0;
            case 3:
                cs3Var.f396741e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                cs3Var.f396742f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    j17 j17Var3 = new j17();
                    if (bArr3 != null && bArr3.length > 0) {
                        j17Var3.parseFrom(bArr3);
                    }
                    cs3Var.f396743g = j17Var3;
                }
                return 0;
            case 6:
                cs3Var.f396744h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    h27 h27Var3 = new h27();
                    if (bArr4 != null && bArr4.length > 0) {
                        h27Var3.parseFrom(bArr4);
                    }
                    cs3Var.f396745i = h27Var3;
                }
                return 0;
            case 8:
                cs3Var.f396746m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
