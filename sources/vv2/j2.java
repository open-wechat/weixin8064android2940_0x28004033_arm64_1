package vv2;

import java.util.LinkedList;
import wq4.df5;
import wq4.jd;

/* loaded from: classes4.dex */
public class j2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f386524d;

    /* renamed from: e, reason: collision with root package name */
    public int f386525e;

    /* renamed from: f, reason: collision with root package name */
    public String f386526f;

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f386527g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public String f386528h;

    /* renamed from: i, reason: collision with root package name */
    public int f386529i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f386530m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) fVar;
        return oy0.f.a(this.BaseRequest, j2Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f386524d), Integer.valueOf(j2Var.f386524d)) && oy0.f.a(Integer.valueOf(this.f386525e), Integer.valueOf(j2Var.f386525e)) && oy0.f.a(this.f386526f, j2Var.f386526f) && oy0.f.a(this.f386527g, j2Var.f386527g) && oy0.f.a(this.f386528h, j2Var.f386528h) && oy0.f.a(Integer.valueOf(this.f386529i), Integer.valueOf(j2Var.f386529i)) && oy0.f.a(Boolean.valueOf(this.f386530m), Boolean.valueOf(j2Var.f386530m));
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
            aVar.e(2, this.f386524d);
            aVar.e(3, this.f386525e);
            String str = this.f386526f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.g(5, 1, this.f386527g);
            String str2 = this.f386528h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f386529i);
            aVar.a(8, this.f386530m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f386524d) + gl5.a.e(3, this.f386525e);
            String str3 = this.f386526f;
            if (str3 != null) {
                i17 += gl5.a.j(4, str3);
            }
            int iG = i17 + gl5.a.g(5, 1, this.f386527g);
            String str4 = this.f386528h;
            if (str4 != null) {
                iG += gl5.a.j(6, str4);
            }
            return iG + gl5.a.e(7, this.f386529i) + gl5.a.a(8, this.f386530m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f386527g.clear();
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
        j2 j2Var = (j2) objArr[1];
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
                    j2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                j2Var.f386524d = aVar3.g(iIntValue);
                return 0;
            case 3:
                j2Var.f386525e = aVar3.g(iIntValue);
                return 0;
            case 4:
                j2Var.f386526f = aVar3.k(iIntValue);
                return 0;
            case 5:
                j2Var.f386527g.add(aVar3.k(iIntValue));
                return 0;
            case 6:
                j2Var.f386528h = aVar3.k(iIntValue);
                return 0;
            case 7:
                j2Var.f386529i = aVar3.g(iIntValue);
                return 0;
            case 8:
                j2Var.f386530m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
