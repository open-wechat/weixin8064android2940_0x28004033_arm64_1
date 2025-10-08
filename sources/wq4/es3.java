package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class es3 extends df5 {

    /* renamed from: d */
    public String f398468d;

    /* renamed from: e */
    public LinkedList f398469e = new LinkedList();

    /* renamed from: f */
    public int f398470f;

    /* renamed from: g */
    public String f398471g;

    /* renamed from: h */
    public int f398472h;

    /* renamed from: i */
    public int f398473i;

    /* renamed from: m */
    public j17 f398474m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof es3)) {
            return false;
        }
        es3 es3Var = (es3) fVar;
        return oy0.f.a(this.BaseRequest, es3Var.BaseRequest) && oy0.f.a(this.f398468d, es3Var.f398468d) && oy0.f.a(this.f398469e, es3Var.f398469e) && oy0.f.a(Integer.valueOf(this.f398470f), Integer.valueOf(es3Var.f398470f)) && oy0.f.a(this.f398471g, es3Var.f398471g) && oy0.f.a(Integer.valueOf(this.f398472h), Integer.valueOf(es3Var.f398472h)) && oy0.f.a(Integer.valueOf(this.f398473i), Integer.valueOf(es3Var.f398473i)) && oy0.f.a(this.f398474m, es3Var.f398474m);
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
            String str = this.f398468d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f398469e);
            aVar.e(4, this.f398470f);
            String str2 = this.f398471g;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f398472h);
            aVar.e(8, this.f398473i);
            j17 j17Var = this.f398474m;
            if (j17Var != null) {
                aVar.i(9, j17Var.computeSize());
                this.f398474m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f398468d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iG = i17 + gl5.a.g(3, 1, this.f398469e) + gl5.a.e(4, this.f398470f);
            String str4 = this.f398471g;
            if (str4 != null) {
                iG += gl5.a.j(6, str4);
            }
            int iE = iG + gl5.a.e(7, this.f398472h) + gl5.a.e(8, this.f398473i);
            j17 j17Var2 = this.f398474m;
            return j17Var2 != null ? iE + gl5.a.i(9, j17Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f398469e.clear();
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
        es3 es3Var = (es3) objArr[1];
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
                    es3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                es3Var.f398468d = aVar3.k(iIntValue);
                return 0;
            case 3:
                es3Var.f398469e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                es3Var.f398470f = aVar3.g(iIntValue);
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                es3Var.f398471g = aVar3.k(iIntValue);
                return 0;
            case 7:
                es3Var.f398472h = aVar3.g(iIntValue);
                return 0;
            case 8:
                es3Var.f398473i = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    j17 j17Var3 = new j17();
                    if (bArr3 != null && bArr3.length > 0) {
                        j17Var3.parseFrom(bArr3);
                    }
                    es3Var.f398474m = j17Var3;
                }
                return 0;
        }
    }
}
