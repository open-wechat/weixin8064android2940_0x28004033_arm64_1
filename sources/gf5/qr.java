package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class qr extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243783e;

    /* renamed from: f, reason: collision with root package name */
    public int f243784f;

    /* renamed from: g, reason: collision with root package name */
    public int f243785g;

    /* renamed from: h, reason: collision with root package name */
    public ao f243786h;

    /* renamed from: i, reason: collision with root package name */
    public String f243787i;

    /* renamed from: m, reason: collision with root package name */
    public xn f243788m;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f243782d = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f243789n = new boolean[9];

    static {
        new qr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public qr parseFrom(byte[] bArr) {
        return (qr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qr)) {
            return false;
        }
        qr qrVar = (qr) fVar;
        return oy0.f.a(this.BaseResponse, qrVar.BaseResponse) && oy0.f.a(this.f243782d, qrVar.f243782d) && oy0.f.a(this.f243783e, qrVar.f243783e) && oy0.f.a(Integer.valueOf(this.f243784f), Integer.valueOf(qrVar.f243784f)) && oy0.f.a(Integer.valueOf(this.f243785g), Integer.valueOf(qrVar.f243785g)) && oy0.f.a(this.f243786h, qrVar.f243786h) && oy0.f.a(this.f243787i, qrVar.f243787i) && oy0.f.a(this.f243788m, qrVar.f243788m);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f243789n[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243782d;
        int i17 = 0;
        boolean[] zArr = this.f243789n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f243783e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243784f);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243785g);
            }
            ao aoVar = this.f243786h;
            if (aoVar != null && zArr[6]) {
                aVar.i(6, aoVar.computeSize());
                this.f243786h.writeFields(aVar);
            }
            String str = this.f243787i;
            if (str != null && zArr[7]) {
                aVar.j(7, str);
            }
            xn xnVar = this.f243788m;
            if (xnVar != null && zArr[8]) {
                aVar.i(8, xnVar.computeSize());
                this.f243788m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f243783e;
            if (gVar2 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar2);
            }
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f243784f);
            }
            if (zArr[5]) {
                iG += gl5.a.e(5, this.f243785g);
            }
            ao aoVar2 = this.f243786h;
            if (aoVar2 != null && zArr[6]) {
                iG += gl5.a.i(6, aoVar2.computeSize());
            }
            String str2 = this.f243787i;
            if (str2 != null && zArr[7]) {
                iG += gl5.a.j(7, str2);
            }
            xn xnVar2 = this.f243788m;
            return (xnVar2 == null || !zArr[8]) ? iG : iG + gl5.a.i(8, xnVar2.computeSize());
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
                    sl slVar = new sl();
                    if (bArr2 != null && bArr2.length > 0) {
                        slVar.parseFrom(bArr2);
                    }
                    linkedList.add(slVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f243783e = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243784f = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243785g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ao aoVar3 = new ao();
                    if (bArr3 != null && bArr3.length > 0) {
                        aoVar3.parseFrom(bArr3);
                    }
                    this.f243786h = aoVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f243787i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    xn xnVar3 = new xn();
                    if (bArr4 != null && bArr4.length > 0) {
                        xnVar3.parseFrom(bArr4);
                    }
                    this.f243788m = xnVar3;
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f243789n[1] = true;
        return this;
    }
}
