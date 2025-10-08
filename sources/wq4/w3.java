package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class w3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413106d;

    /* renamed from: e, reason: collision with root package name */
    public int f413107e;

    /* renamed from: f, reason: collision with root package name */
    public int f413108f;

    /* renamed from: g, reason: collision with root package name */
    public String f413109g;

    /* renamed from: h, reason: collision with root package name */
    public String f413110h;

    /* renamed from: i, reason: collision with root package name */
    public String f413111i;

    /* renamed from: m, reason: collision with root package name */
    public int f413112m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) fVar;
        return oy0.f.a(this.BaseRequest, w3Var.BaseRequest) && oy0.f.a(this.f413106d, w3Var.f413106d) && oy0.f.a(Integer.valueOf(this.f413107e), Integer.valueOf(w3Var.f413107e)) && oy0.f.a(Integer.valueOf(this.f413108f), Integer.valueOf(w3Var.f413108f)) && oy0.f.a(this.f413109g, w3Var.f413109g) && oy0.f.a(this.f413110h, w3Var.f413110h) && oy0.f.a(this.f413111i, w3Var.f413111i) && oy0.f.a(Integer.valueOf(this.f413112m), Integer.valueOf(w3Var.f413112m));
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
            String str = this.f413106d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f413107e);
            aVar.e(4, this.f413108f);
            String str2 = this.f413109g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f413110h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f413111i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f413112m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f413106d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f413107e) + gl5.a.e(4, this.f413108f);
            String str6 = this.f413109g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            String str7 = this.f413110h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            String str8 = this.f413111i;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            return iE + gl5.a.e(8, this.f413112m);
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
        w3 w3Var = (w3) objArr[1];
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
                    w3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                w3Var.f413106d = aVar3.k(iIntValue);
                return 0;
            case 3:
                w3Var.f413107e = aVar3.g(iIntValue);
                return 0;
            case 4:
                w3Var.f413108f = aVar3.g(iIntValue);
                return 0;
            case 5:
                w3Var.f413109g = aVar3.k(iIntValue);
                return 0;
            case 6:
                w3Var.f413110h = aVar3.k(iIntValue);
                return 0;
            case 7:
                w3Var.f413111i = aVar3.k(iIntValue);
                return 0;
            case 8:
                w3Var.f413112m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
