package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jz5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f402772d;

    /* renamed from: e, reason: collision with root package name */
    public String f402773e;

    /* renamed from: f, reason: collision with root package name */
    public String f402774f;

    /* renamed from: g, reason: collision with root package name */
    public String f402775g;

    /* renamed from: h, reason: collision with root package name */
    public int f402776h;

    /* renamed from: i, reason: collision with root package name */
    public int f402777i;

    /* renamed from: m, reason: collision with root package name */
    public int f402778m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jz5)) {
            return false;
        }
        jz5 jz5Var = (jz5) fVar;
        return oy0.f.a(this.BaseRequest, jz5Var.BaseRequest) && oy0.f.a(this.f402772d, jz5Var.f402772d) && oy0.f.a(this.f402773e, jz5Var.f402773e) && oy0.f.a(this.f402774f, jz5Var.f402774f) && oy0.f.a(this.f402775g, jz5Var.f402775g) && oy0.f.a(Integer.valueOf(this.f402776h), Integer.valueOf(jz5Var.f402776h)) && oy0.f.a(Integer.valueOf(this.f402777i), Integer.valueOf(jz5Var.f402777i)) && oy0.f.a(Integer.valueOf(this.f402778m), Integer.valueOf(jz5Var.f402778m));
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
            String str = this.f402772d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f402773e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f402774f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f402775g;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.e(6, this.f402776h);
            aVar.e(7, this.f402777i);
            aVar.e(8, this.f402778m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f402772d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f402773e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f402774f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f402775g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            return i17 + gl5.a.e(6, this.f402776h) + gl5.a.e(7, this.f402777i) + gl5.a.e(8, this.f402778m);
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
        jz5 jz5Var = (jz5) objArr[1];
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
                    jz5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                jz5Var.f402772d = aVar3.k(iIntValue);
                return 0;
            case 3:
                jz5Var.f402773e = aVar3.k(iIntValue);
                return 0;
            case 4:
                jz5Var.f402774f = aVar3.k(iIntValue);
                return 0;
            case 5:
                jz5Var.f402775g = aVar3.k(iIntValue);
                return 0;
            case 6:
                jz5Var.f402776h = aVar3.g(iIntValue);
                return 0;
            case 7:
                jz5Var.f402777i = aVar3.g(iIntValue);
                return 0;
            case 8:
                jz5Var.f402778m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
