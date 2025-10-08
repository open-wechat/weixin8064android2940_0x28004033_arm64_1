package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class hz5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f401184d;

    /* renamed from: e, reason: collision with root package name */
    public String f401185e;

    /* renamed from: f, reason: collision with root package name */
    public String f401186f;

    /* renamed from: g, reason: collision with root package name */
    public int f401187g;

    /* renamed from: h, reason: collision with root package name */
    public int f401188h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hz5)) {
            return false;
        }
        hz5 hz5Var = (hz5) fVar;
        return oy0.f.a(this.BaseRequest, hz5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f401184d), Integer.valueOf(hz5Var.f401184d)) && oy0.f.a(this.f401185e, hz5Var.f401185e) && oy0.f.a(this.f401186f, hz5Var.f401186f) && oy0.f.a(Integer.valueOf(this.f401187g), Integer.valueOf(hz5Var.f401187g)) && oy0.f.a(Integer.valueOf(this.f401188h), Integer.valueOf(hz5Var.f401188h));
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
            aVar.e(2, this.f401184d);
            String str = this.f401185e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f401186f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f401187g);
            aVar.e(6, this.f401188h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f401184d);
            String str3 = this.f401185e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            String str4 = this.f401186f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            return i17 + gl5.a.e(5, this.f401187g) + gl5.a.e(6, this.f401188h);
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
        hz5 hz5Var = (hz5) objArr[1];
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
                    hz5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                hz5Var.f401184d = aVar3.g(iIntValue);
                return 0;
            case 3:
                hz5Var.f401185e = aVar3.k(iIntValue);
                return 0;
            case 4:
                hz5Var.f401186f = aVar3.k(iIntValue);
                return 0;
            case 5:
                hz5Var.f401187g = aVar3.g(iIntValue);
                return 0;
            case 6:
                hz5Var.f401188h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
