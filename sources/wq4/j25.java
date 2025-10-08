package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class j25 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402054d;

    /* renamed from: e, reason: collision with root package name */
    public String f402055e;

    /* renamed from: f, reason: collision with root package name */
    public String f402056f;

    /* renamed from: g, reason: collision with root package name */
    public String f402057g;

    /* renamed from: h, reason: collision with root package name */
    public String f402058h;

    /* renamed from: i, reason: collision with root package name */
    public int f402059i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j25)) {
            return false;
        }
        j25 j25Var = (j25) fVar;
        return oy0.f.a(this.BaseRequest, j25Var.BaseRequest) && oy0.f.a(this.f402054d, j25Var.f402054d) && oy0.f.a(this.f402055e, j25Var.f402055e) && oy0.f.a(this.f402056f, j25Var.f402056f) && oy0.f.a(this.f402057g, j25Var.f402057g) && oy0.f.a(this.f402058h, j25Var.f402058h) && oy0.f.a(Integer.valueOf(this.f402059i), Integer.valueOf(j25Var.f402059i));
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
            String str = this.f402054d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402055e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402056f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f402057g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f402058h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f402059i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f402054d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f402055e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f402056f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            String str9 = this.f402057g;
            if (str9 != null) {
                i17 += gl5.a.j(5, str9);
            }
            String str10 = this.f402058h;
            if (str10 != null) {
                i17 += gl5.a.j(6, str10);
            }
            return i17 + gl5.a.e(7, this.f402059i);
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
        j25 j25Var = (j25) objArr[1];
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
                    j25Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                j25Var.f402054d = aVar3.k(iIntValue);
                return 0;
            case 3:
                j25Var.f402055e = aVar3.k(iIntValue);
                return 0;
            case 4:
                j25Var.f402056f = aVar3.k(iIntValue);
                return 0;
            case 5:
                j25Var.f402057g = aVar3.k(iIntValue);
                return 0;
            case 6:
                j25Var.f402058h = aVar3.k(iIntValue);
                return 0;
            case 7:
                j25Var.f402059i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
