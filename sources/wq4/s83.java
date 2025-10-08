package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class s83 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public float f409674d;

    /* renamed from: e, reason: collision with root package name */
    public float f409675e;

    /* renamed from: f, reason: collision with root package name */
    public int f409676f;

    /* renamed from: g, reason: collision with root package name */
    public int f409677g;

    /* renamed from: h, reason: collision with root package name */
    public String f409678h;

    /* renamed from: i, reason: collision with root package name */
    public int f409679i;

    /* renamed from: m, reason: collision with root package name */
    public int f409680m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s83)) {
            return false;
        }
        s83 s83Var = (s83) fVar;
        return oy0.f.a(this.BaseRequest, s83Var.BaseRequest) && oy0.f.a(Float.valueOf(this.f409674d), Float.valueOf(s83Var.f409674d)) && oy0.f.a(Float.valueOf(this.f409675e), Float.valueOf(s83Var.f409675e)) && oy0.f.a(Integer.valueOf(this.f409676f), Integer.valueOf(s83Var.f409676f)) && oy0.f.a(Integer.valueOf(this.f409677g), Integer.valueOf(s83Var.f409677g)) && oy0.f.a(this.f409678h, s83Var.f409678h) && oy0.f.a(Integer.valueOf(this.f409679i), Integer.valueOf(s83Var.f409679i)) && oy0.f.a(Integer.valueOf(this.f409680m), Integer.valueOf(s83Var.f409680m));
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
            aVar.d(2, this.f409674d);
            aVar.d(3, this.f409675e);
            aVar.e(4, this.f409676f);
            aVar.e(5, this.f409677g);
            String str = this.f409678h;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.e(7, this.f409679i);
            aVar.e(8, this.f409680m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.d(2, this.f409674d) + gl5.a.d(3, this.f409675e) + gl5.a.e(4, this.f409676f) + gl5.a.e(5, this.f409677g);
            String str2 = this.f409678h;
            if (str2 != null) {
                i17 += gl5.a.j(6, str2);
            }
            return i17 + gl5.a.e(7, this.f409679i) + gl5.a.e(8, this.f409680m);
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
        s83 s83Var = (s83) objArr[1];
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
                    s83Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                s83Var.f409674d = aVar3.f(iIntValue);
                return 0;
            case 3:
                s83Var.f409675e = aVar3.f(iIntValue);
                return 0;
            case 4:
                s83Var.f409676f = aVar3.g(iIntValue);
                return 0;
            case 5:
                s83Var.f409677g = aVar3.g(iIntValue);
                return 0;
            case 6:
                s83Var.f409678h = aVar3.k(iIntValue);
                return 0;
            case 7:
                s83Var.f409679i = aVar3.g(iIntValue);
                return 0;
            case 8:
                s83Var.f409680m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
