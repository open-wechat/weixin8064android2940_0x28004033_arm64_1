package gf5;

import java.util.LinkedList;
import wq4.df5;
import wq4.lo3;

/* loaded from: classes2.dex */
public class g00 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f240173d;

    /* renamed from: e, reason: collision with root package name */
    public String f240174e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240175f;

    /* renamed from: g, reason: collision with root package name */
    public String f240176g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240177h = new boolean[6];

    static {
        new g00();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g00)) {
            return false;
        }
        g00 g00Var = (g00) fVar;
        return oy0.f.a(this.BaseRequest, g00Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f240173d), Integer.valueOf(g00Var.f240173d)) && oy0.f.a(this.f240174e, g00Var.f240174e) && oy0.f.a(this.f240175f, g00Var.f240175f) && oy0.f.a(this.f240176g, g00Var.f240176g);
    }

    @Override // wq4.df5, wq4.lo3
    public wq4.jd getBaseRequest() {
        return this.f240177h[1] ? this.BaseRequest : new wq4.jd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iB = 0;
        boolean[] zArr = this.f240177h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.jd jdVar = this.BaseRequest;
            if (jdVar != null && zArr[1]) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240173d);
            }
            String str = this.f240174e;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f240175f;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            String str2 = this.f240176g;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.jd jdVar2 = this.BaseRequest;
            if (jdVar2 != null && zArr[1]) {
                iB = 0 + gl5.a.i(1, jdVar2.computeSize());
            }
            if (zArr[2]) {
                iB += gl5.a.e(2, this.f240173d);
            }
            String str3 = this.f240174e;
            if (str3 != null && zArr[3]) {
                iB += gl5.a.j(3, str3);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240175f;
            if (gVar2 != null && zArr[4]) {
                iB += gl5.a.b(4, gVar2);
            }
            String str4 = this.f240176g;
            return (str4 == null || !zArr[5]) ? iB : iB + gl5.a.j(5, str4);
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
        if (iIntValue == 1) {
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
        }
        if (iIntValue == 2) {
            this.f240173d = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240174e = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f240175f = aVar3.d(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f240176g = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (g00) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(wq4.jd jdVar) {
        this.BaseRequest = jdVar;
        this.f240177h[1] = true;
        return this;
    }
}
