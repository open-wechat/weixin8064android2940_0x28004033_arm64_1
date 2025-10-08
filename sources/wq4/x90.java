package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class x90 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f414117d;

    /* renamed from: e, reason: collision with root package name */
    public String f414118e;

    /* renamed from: f, reason: collision with root package name */
    public int f414119f;

    /* renamed from: g, reason: collision with root package name */
    public int f414120g;

    /* renamed from: h, reason: collision with root package name */
    public int f414121h;

    /* renamed from: i, reason: collision with root package name */
    public int f414122i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x90)) {
            return false;
        }
        x90 x90Var = (x90) fVar;
        return oy0.f.a(this.BaseRequest, x90Var.BaseRequest) && oy0.f.a(this.f414117d, x90Var.f414117d) && oy0.f.a(this.f414118e, x90Var.f414118e) && oy0.f.a(Integer.valueOf(this.f414119f), Integer.valueOf(x90Var.f414119f)) && oy0.f.a(Integer.valueOf(this.f414120g), Integer.valueOf(x90Var.f414120g)) && oy0.f.a(Integer.valueOf(this.f414121h), Integer.valueOf(x90Var.f414121h)) && oy0.f.a(Integer.valueOf(this.f414122i), Integer.valueOf(x90Var.f414122i));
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
            String str = this.f414117d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414118e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f414119f);
            aVar.e(5, this.f414120g);
            aVar.e(6, this.f414121h);
            aVar.e(7, this.f414122i);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f414117d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            String str4 = this.f414118e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            return i17 + gl5.a.e(4, this.f414119f) + gl5.a.e(5, this.f414120g) + gl5.a.e(6, this.f414121h) + gl5.a.e(7, this.f414122i);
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
        x90 x90Var = (x90) objArr[1];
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
                    x90Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                x90Var.f414117d = aVar3.k(iIntValue);
                return 0;
            case 3:
                x90Var.f414118e = aVar3.k(iIntValue);
                return 0;
            case 4:
                x90Var.f414119f = aVar3.g(iIntValue);
                return 0;
            case 5:
                x90Var.f414120g = aVar3.g(iIntValue);
                return 0;
            case 6:
                x90Var.f414121h = aVar3.g(iIntValue);
                return 0;
            case 7:
                x90Var.f414122i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
