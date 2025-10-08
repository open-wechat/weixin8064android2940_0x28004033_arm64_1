package vv2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes9.dex */
public class z1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f386932d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f386933e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f386934f;

    /* renamed from: g, reason: collision with root package name */
    public h0 f386935g;

    /* renamed from: h, reason: collision with root package name */
    public int f386936h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f386937i;

    /* renamed from: m, reason: collision with root package name */
    public int f386938m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) fVar;
        return oy0.f.a(this.BaseRequest, z1Var.BaseRequest) && oy0.f.a(this.f386932d, z1Var.f386932d) && oy0.f.a(this.f386933e, z1Var.f386933e) && oy0.f.a(this.f386934f, z1Var.f386934f) && oy0.f.a(this.f386935g, z1Var.f386935g) && oy0.f.a(Integer.valueOf(this.f386936h), Integer.valueOf(z1Var.f386936h)) && oy0.f.a(Boolean.valueOf(this.f386937i), Boolean.valueOf(z1Var.f386937i)) && oy0.f.a(Integer.valueOf(this.f386938m), Integer.valueOf(z1Var.f386938m));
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
            String str = this.f386932d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f386933e);
            String str2 = this.f386934f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            h0 h0Var = this.f386935g;
            if (h0Var != null) {
                aVar.i(5, h0Var.computeSize());
                this.f386935g.writeFields(aVar);
            }
            aVar.e(6, this.f386936h);
            aVar.a(7, this.f386937i);
            aVar.e(8, this.f386938m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f386932d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iG = i17 + gl5.a.g(3, 1, this.f386933e);
            String str4 = this.f386934f;
            if (str4 != null) {
                iG += gl5.a.j(4, str4);
            }
            h0 h0Var2 = this.f386935g;
            if (h0Var2 != null) {
                iG += gl5.a.i(5, h0Var2.computeSize());
            }
            return iG + gl5.a.e(6, this.f386936h) + gl5.a.a(7, this.f386937i) + gl5.a.e(8, this.f386938m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f386933e.clear();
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
        z1 z1Var = (z1) objArr[1];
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
                    z1Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                z1Var.f386932d = aVar3.k(iIntValue);
                return 0;
            case 3:
                z1Var.f386933e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                z1Var.f386934f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    h0 h0Var3 = new h0();
                    if (bArr3 != null && bArr3.length > 0) {
                        h0Var3.parseFrom(bArr3);
                    }
                    z1Var.f386935g = h0Var3;
                }
                return 0;
            case 6:
                z1Var.f386936h = aVar3.g(iIntValue);
                return 0;
            case 7:
                z1Var.f386937i = aVar3.c(iIntValue);
                return 0;
            case 8:
                z1Var.f386938m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
