package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vm extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412625d;

    /* renamed from: e, reason: collision with root package name */
    public String f412626e;

    /* renamed from: f, reason: collision with root package name */
    public String f412627f;

    /* renamed from: g, reason: collision with root package name */
    public int f412628g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412629h;

    /* renamed from: i, reason: collision with root package name */
    public String f412630i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vm)) {
            return false;
        }
        vm vmVar = (vm) fVar;
        return oy0.f.a(this.BaseRequest, vmVar.BaseRequest) && oy0.f.a(this.f412625d, vmVar.f412625d) && oy0.f.a(this.f412626e, vmVar.f412626e) && oy0.f.a(this.f412627f, vmVar.f412627f) && oy0.f.a(Integer.valueOf(this.f412628g), Integer.valueOf(vmVar.f412628g)) && oy0.f.a(this.f412629h, vmVar.f412629h) && oy0.f.a(this.f412630i, vmVar.f412630i);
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
            String str = this.f412625d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412626e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f412627f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f412628g);
            com.tencent.mm.protobuf.g gVar = this.f412629h;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            String str4 = this.f412630i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f412625d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f412626e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f412627f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            int iE = i17 + gl5.a.e(5, this.f412628g);
            com.tencent.mm.protobuf.g gVar2 = this.f412629h;
            if (gVar2 != null) {
                iE += gl5.a.b(6, gVar2);
            }
            String str8 = this.f412630i;
            return str8 != null ? iE + gl5.a.j(7, str8) : iE;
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
        vm vmVar = (vm) objArr[1];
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
                    vmVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vmVar.f412625d = aVar3.k(iIntValue);
                return 0;
            case 3:
                vmVar.f412626e = aVar3.k(iIntValue);
                return 0;
            case 4:
                vmVar.f412627f = aVar3.k(iIntValue);
                return 0;
            case 5:
                vmVar.f412628g = aVar3.g(iIntValue);
                return 0;
            case 6:
                vmVar.f412629h = aVar3.d(iIntValue);
                return 0;
            case 7:
                vmVar.f412630i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
