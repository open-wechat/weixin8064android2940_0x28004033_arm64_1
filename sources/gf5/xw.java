package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class xw extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f246221d;

    /* renamed from: f, reason: collision with root package name */
    public boolean f246223f;

    /* renamed from: g, reason: collision with root package name */
    public int f246224g;

    /* renamed from: h, reason: collision with root package name */
    public String f246225h;

    /* renamed from: i, reason: collision with root package name */
    public int f246226i;

    /* renamed from: m, reason: collision with root package name */
    public int f246227m;

    /* renamed from: n, reason: collision with root package name */
    public x20 f246228n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f246229o;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f246222e = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f246230p = new boolean[11];

    static {
        new xw();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xw parseFrom(byte[] bArr) {
        return (xw) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xw)) {
            return false;
        }
        xw xwVar = (xw) fVar;
        return oy0.f.a(this.BaseResponse, xwVar.BaseResponse) && oy0.f.a(this.f246221d, xwVar.f246221d) && oy0.f.a(this.f246222e, xwVar.f246222e) && oy0.f.a(Boolean.valueOf(this.f246223f), Boolean.valueOf(xwVar.f246223f)) && oy0.f.a(Integer.valueOf(this.f246224g), Integer.valueOf(xwVar.f246224g)) && oy0.f.a(this.f246225h, xwVar.f246225h) && oy0.f.a(Integer.valueOf(this.f246226i), Integer.valueOf(xwVar.f246226i)) && oy0.f.a(Integer.valueOf(this.f246227m), Integer.valueOf(xwVar.f246227m)) && oy0.f.a(this.f246228n, xwVar.f246228n) && oy0.f.a(this.f246229o, xwVar.f246229o);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f246230p[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xw();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246222e;
        int iB = 0;
        boolean[] zArr = this.f246230p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f246221d;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            aVar.g(3, 8, linkedList);
            if (zArr[4]) {
                aVar.a(4, this.f246223f);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246224g);
            }
            String str = this.f246225h;
            if (str != null && zArr[6]) {
                aVar.j(6, str);
            }
            if (zArr[7]) {
                aVar.e(7, this.f246226i);
            }
            if (zArr[8]) {
                aVar.e(8, this.f246227m);
            }
            x20 x20Var = this.f246228n;
            if (x20Var != null && zArr[9]) {
                aVar.i(9, x20Var.computeSize());
                this.f246228n.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f246229o;
            if (gVar2 != null && zArr[10]) {
                aVar.b(10, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                iB = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar3 = this.f246221d;
            if (gVar3 != null && zArr[2]) {
                iB += gl5.a.b(2, gVar3);
            }
            int iG = iB + gl5.a.g(3, 8, linkedList);
            if (zArr[4]) {
                iG += gl5.a.a(4, this.f246223f);
            }
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f246224g);
            }
            String str2 = this.f246225h;
            if (str2 != null && zArr[6]) {
                iG += gl5.a.j(6, str2);
            }
            if (zArr[7]) {
                iG += gl5.a.e(7, this.f246226i);
            }
            if (zArr[8]) {
                iG += gl5.a.e(8, this.f246227m);
            }
            x20 x20Var2 = this.f246228n;
            if (x20Var2 != null && zArr[9]) {
                iG += gl5.a.i(9, x20Var2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f246229o;
            return (gVar4 == null || !zArr[10]) ? iG : iG + gl5.a.b(10, gVar4);
        }
        if (i16 == 2) {
            linkedList.clear();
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
                this.f246221d = aVar3.d(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    y20 y20Var = new y20();
                    if (bArr2 != null && bArr2.length > 0) {
                        y20Var.parseFrom(bArr2);
                    }
                    linkedList.add(y20Var);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f246223f = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f246224g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f246225h = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f246226i = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f246227m = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    x20 x20Var3 = new x20();
                    if (bArr3 != null && bArr3.length > 0) {
                        x20Var3.parseFrom(bArr3);
                    }
                    this.f246228n = x20Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                this.f246229o = aVar3.d(iIntValue);
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f246230p[1] = true;
        return this;
    }
}
