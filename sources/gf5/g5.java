package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class g5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f240241d;

    /* renamed from: e, reason: collision with root package name */
    public int f240242e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240243f;

    /* renamed from: g, reason: collision with root package name */
    public String f240244g;

    /* renamed from: h, reason: collision with root package name */
    public String f240245h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f240246i = new boolean[7];

    static {
        new g5();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g5)) {
            return false;
        }
        g5 g5Var = (g5) fVar;
        return oy0.f.a(this.BaseRequest, g5Var.BaseRequest) && oy0.f.a(this.f240241d, g5Var.f240241d) && oy0.f.a(Integer.valueOf(this.f240242e), Integer.valueOf(g5Var.f240242e)) && oy0.f.a(this.f240243f, g5Var.f240243f) && oy0.f.a(this.f240244g, g5Var.f240244g) && oy0.f.a(this.f240245h, g5Var.f240245h);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f240246i[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240246i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f240241d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240242e);
            }
            com.tencent.mm.protobuf.g gVar = this.f240243f;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            String str2 = this.f240244g;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            String str3 = this.f240245h;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            String str4 = this.f240241d;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f240242e);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240243f;
            if (gVar2 != null && zArr[4]) {
                iJ += gl5.a.b(4, gVar2);
            }
            String str5 = this.f240244g;
            if (str5 != null && zArr[5]) {
                iJ += gl5.a.j(5, str5);
            }
            String str6 = this.f240245h;
            return (str6 == null || !zArr[6]) ? iJ : iJ + gl5.a.j(6, str6);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    wq4.jd jdVar3 = new wq4.jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    this.BaseRequest = jdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f240241d = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240242e = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240243f = aVar3.d(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240244g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240245h = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (g5) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f240246i[1] = true;
        return this;
    }
}
