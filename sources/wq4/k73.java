package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class k73 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402944d;

    /* renamed from: e, reason: collision with root package name */
    public int f402945e;

    /* renamed from: f, reason: collision with root package name */
    public int f402946f;

    /* renamed from: g, reason: collision with root package name */
    public String f402947g;

    /* renamed from: h, reason: collision with root package name */
    public int f402948h;

    /* renamed from: i, reason: collision with root package name */
    public int f402949i;

    /* renamed from: m, reason: collision with root package name */
    public int f402950m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k73)) {
            return false;
        }
        k73 k73Var = (k73) fVar;
        return oy0.f.a(this.BaseRequest, k73Var.BaseRequest) && oy0.f.a(this.f402944d, k73Var.f402944d) && oy0.f.a(Integer.valueOf(this.f402945e), Integer.valueOf(k73Var.f402945e)) && oy0.f.a(Integer.valueOf(this.f402946f), Integer.valueOf(k73Var.f402946f)) && oy0.f.a(this.f402947g, k73Var.f402947g) && oy0.f.a(Integer.valueOf(this.f402948h), Integer.valueOf(k73Var.f402948h)) && oy0.f.a(Integer.valueOf(this.f402949i), Integer.valueOf(k73Var.f402949i)) && oy0.f.a(Integer.valueOf(this.f402950m), Integer.valueOf(k73Var.f402950m));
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
            String str = this.f402944d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f402945e);
            aVar.e(4, this.f402946f);
            String str2 = this.f402947g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f402948h);
            aVar.e(7, this.f402949i);
            aVar.e(8, this.f402950m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f402944d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f402945e) + gl5.a.e(4, this.f402946f);
            String str4 = this.f402947g;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            return iE + gl5.a.e(6, this.f402948h) + gl5.a.e(7, this.f402949i) + gl5.a.e(8, this.f402950m);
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
        k73 k73Var = (k73) objArr[1];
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
                    k73Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                k73Var.f402944d = aVar3.k(iIntValue);
                return 0;
            case 3:
                k73Var.f402945e = aVar3.g(iIntValue);
                return 0;
            case 4:
                k73Var.f402946f = aVar3.g(iIntValue);
                return 0;
            case 5:
                k73Var.f402947g = aVar3.k(iIntValue);
                return 0;
            case 6:
                k73Var.f402948h = aVar3.g(iIntValue);
                return 0;
            case 7:
                k73Var.f402949i = aVar3.g(iIntValue);
                return 0;
            case 8:
                k73Var.f402950m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
