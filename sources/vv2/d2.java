package vv2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes9.dex */
public class d2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f386328d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f386329e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f386330f;

    /* renamed from: g, reason: collision with root package name */
    public h0 f386331g;

    /* renamed from: h, reason: collision with root package name */
    public int f386332h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f386333i;

    /* renamed from: m, reason: collision with root package name */
    public int f386334m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d2)) {
            return false;
        }
        d2 d2Var = (d2) fVar;
        return oy0.f.a(this.BaseRequest, d2Var.BaseRequest) && oy0.f.a(this.f386328d, d2Var.f386328d) && oy0.f.a(this.f386329e, d2Var.f386329e) && oy0.f.a(this.f386330f, d2Var.f386330f) && oy0.f.a(this.f386331g, d2Var.f386331g) && oy0.f.a(Integer.valueOf(this.f386332h), Integer.valueOf(d2Var.f386332h)) && oy0.f.a(Boolean.valueOf(this.f386333i), Boolean.valueOf(d2Var.f386333i)) && oy0.f.a(Integer.valueOf(this.f386334m), Integer.valueOf(d2Var.f386334m));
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
            String str = this.f386328d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f386329e);
            String str2 = this.f386330f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            h0 h0Var = this.f386331g;
            if (h0Var != null) {
                aVar.i(5, h0Var.computeSize());
                this.f386331g.writeFields(aVar);
            }
            aVar.e(6, this.f386332h);
            aVar.a(7, this.f386333i);
            aVar.e(8, this.f386334m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f386328d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iG = i17 + gl5.a.g(3, 1, this.f386329e);
            String str4 = this.f386330f;
            if (str4 != null) {
                iG += gl5.a.j(4, str4);
            }
            h0 h0Var2 = this.f386331g;
            if (h0Var2 != null) {
                iG += gl5.a.i(5, h0Var2.computeSize());
            }
            return iG + gl5.a.e(6, this.f386332h) + gl5.a.a(7, this.f386333i) + gl5.a.e(8, this.f386334m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f386329e.clear();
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
        d2 d2Var = (d2) objArr[1];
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
                    d2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                d2Var.f386328d = aVar3.k(iIntValue);
                return 0;
            case 3:
                d2Var.f386329e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                d2Var.f386330f = aVar3.k(iIntValue);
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
                    d2Var.f386331g = h0Var3;
                }
                return 0;
            case 6:
                d2Var.f386332h = aVar3.g(iIntValue);
                return 0;
            case 7:
                d2Var.f386333i = aVar3.c(iIntValue);
                return 0;
            case 8:
                d2Var.f386334m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
