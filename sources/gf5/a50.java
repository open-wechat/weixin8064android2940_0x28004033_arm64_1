package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class a50 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f238153d;

    /* renamed from: e, reason: collision with root package name */
    public String f238154e;

    /* renamed from: f, reason: collision with root package name */
    public int f238155f;

    /* renamed from: g, reason: collision with root package name */
    public int f238156g;

    /* renamed from: h, reason: collision with root package name */
    public String f238157h;

    /* renamed from: i, reason: collision with root package name */
    public String f238158i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f238159m = new boolean[8];

    static {
        new a50();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a50)) {
            return false;
        }
        a50 a50Var = (a50) fVar;
        return oy0.f.a(this.BaseResponse, a50Var.BaseResponse) && oy0.f.a(this.f238153d, a50Var.f238153d) && oy0.f.a(this.f238154e, a50Var.f238154e) && oy0.f.a(Integer.valueOf(this.f238155f), Integer.valueOf(a50Var.f238155f)) && oy0.f.a(Integer.valueOf(this.f238156g), Integer.valueOf(a50Var.f238156g)) && oy0.f.a(this.f238157h, a50Var.f238157h) && oy0.f.a(this.f238158i, a50Var.f238158i);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f238159m[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f238159m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f238153d;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f238154e;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238155f);
            }
            if (zArr[5]) {
                aVar.e(5, this.f238156g);
            }
            String str3 = this.f238157h;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            String str4 = this.f238158i;
            if (str4 != null && zArr[7]) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            String str5 = this.f238153d;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f238154e;
            if (str6 != null && zArr[3]) {
                iJ += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f238155f);
            }
            if (zArr[5]) {
                iJ += gl5.a.e(5, this.f238156g);
            }
            String str7 = this.f238157h;
            if (str7 != null && zArr[6]) {
                iJ += gl5.a.j(6, str7);
            }
            String str8 = this.f238158i;
            return (str8 == null || !zArr[7]) ? iJ : iJ + gl5.a.j(7, str8);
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
                    wq4.kd kdVar3 = new wq4.kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f238153d = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238154e = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238155f = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238156g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238157h = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f238158i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (a50) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f238159m[1] = true;
        return this;
    }
}
