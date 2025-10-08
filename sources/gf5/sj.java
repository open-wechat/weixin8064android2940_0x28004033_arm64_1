package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class sj extends yf5 {

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244293f;

    /* renamed from: g, reason: collision with root package name */
    public int f244294g;

    /* renamed from: h, reason: collision with root package name */
    public int f244295h;

    /* renamed from: i, reason: collision with root package name */
    public ao f244296i;

    /* renamed from: m, reason: collision with root package name */
    public xn f244297m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244298n;

    /* renamed from: o, reason: collision with root package name */
    public uj f244299o;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f244291d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f244292e = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f244300p = new boolean[11];

    static {
        new sj();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sj)) {
            return false;
        }
        sj sjVar = (sj) fVar;
        return oy0.f.a(this.BaseResponse, sjVar.BaseResponse) && oy0.f.a(this.f244291d, sjVar.f244291d) && oy0.f.a(this.f244292e, sjVar.f244292e) && oy0.f.a(this.f244293f, sjVar.f244293f) && oy0.f.a(Integer.valueOf(this.f244294g), Integer.valueOf(sjVar.f244294g)) && oy0.f.a(Integer.valueOf(this.f244295h), Integer.valueOf(sjVar.f244295h)) && oy0.f.a(this.f244296i, sjVar.f244296i) && oy0.f.a(this.f244297m, sjVar.f244297m) && oy0.f.a(this.f244298n, sjVar.f244298n) && oy0.f.a(this.f244299o, sjVar.f244299o);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f244300p[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244292e;
        LinkedList linkedList2 = this.f244291d;
        boolean[] zArr = this.f244300p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f244293f;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f244294g);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244295h);
            }
            ao aoVar = this.f244296i;
            if (aoVar != null && zArr[7]) {
                aVar.i(7, aoVar.computeSize());
                this.f244296i.writeFields(aVar);
            }
            xn xnVar = this.f244297m;
            if (xnVar != null && zArr[8]) {
                aVar.i(8, xnVar.computeSize());
                this.f244297m.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f244298n;
            if (gVar2 != null && zArr[9]) {
                aVar.b(9, gVar2);
            }
            uj ujVar = this.f244299o;
            if (ujVar == null || !zArr[10]) {
                return 0;
            }
            aVar.i(10, ujVar.computeSize());
            this.f244299o.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            int i17 = ((kdVar2 == null || !zArr[1]) ? 0 : 0 + gl5.a.i(1, kdVar2.computeSize())) + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar3 = this.f244293f;
            if (gVar3 != null && zArr[4]) {
                i17 += gl5.a.b(4, gVar3);
            }
            if (zArr[5]) {
                i17 += gl5.a.e(5, this.f244294g);
            }
            if (zArr[6]) {
                i17 += gl5.a.e(6, this.f244295h);
            }
            ao aoVar2 = this.f244296i;
            if (aoVar2 != null && zArr[7]) {
                i17 += gl5.a.i(7, aoVar2.computeSize());
            }
            xn xnVar2 = this.f244297m;
            if (xnVar2 != null && zArr[8]) {
                i17 += gl5.a.i(8, xnVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f244298n;
            if (gVar4 != null && zArr[9]) {
                i17 += gl5.a.b(9, gVar4);
            }
            uj ujVar2 = this.f244299o;
            return (ujVar2 == null || !zArr[10]) ? i17 : i17 + gl5.a.i(10, ujVar2.computeSize());
        }
        if (i16 == 2) {
            linkedList2.clear();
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
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    wq4.kd kdVar3 = new wq4.kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    tj tjVar = new tj();
                    if (bArr2 != null && bArr2.length > 0) {
                        tjVar.parseFrom(bArr2);
                    }
                    linkedList2.add(tjVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    tj tjVar2 = new tj();
                    if (bArr3 != null && bArr3.length > 0) {
                        tjVar2.parseFrom(bArr3);
                    }
                    linkedList.add(tjVar2);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f244293f = aVar3.d(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244294g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244295h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ao aoVar3 = new ao();
                    if (bArr4 != null && bArr4.length > 0) {
                        aoVar3.parseFrom(bArr4);
                    }
                    this.f244296i = aoVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    xn xnVar3 = new xn();
                    if (bArr5 != null && bArr5.length > 0) {
                        xnVar3.parseFrom(bArr5);
                    }
                    this.f244297m = xnVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                this.f244298n = aVar3.d(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    uj ujVar3 = new uj();
                    if (bArr6 != null && bArr6.length > 0) {
                        ujVar3.parseFrom(bArr6);
                    }
                    this.f244299o = ujVar3;
                }
                zArr[10] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (sj) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f244300p[1] = true;
        return this;
    }
}
