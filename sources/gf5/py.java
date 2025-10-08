package gf5;

import java.util.LinkedList;
import wq4.mo3;
import wq4.yf5;

/* loaded from: classes2.dex */
public class py extends yf5 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f243496e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f243497f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f243498g;

    /* renamed from: h, reason: collision with root package name */
    public String f243499h;

    /* renamed from: i, reason: collision with root package name */
    public ow f243500i;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f243495d = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f243501m = new boolean[8];

    static {
        new py();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public py parseFrom(byte[] bArr) {
        return (py) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof py)) {
            return false;
        }
        py pyVar = (py) fVar;
        return oy0.f.a(this.BaseResponse, pyVar.BaseResponse) && oy0.f.a(this.f243495d, pyVar.f243495d) && oy0.f.a(this.f243496e, pyVar.f243496e) && oy0.f.a(Boolean.valueOf(this.f243497f), Boolean.valueOf(pyVar.f243497f)) && oy0.f.a(Boolean.valueOf(this.f243498g), Boolean.valueOf(pyVar.f243498g)) && oy0.f.a(this.f243499h, pyVar.f243499h) && oy0.f.a(this.f243500i, pyVar.f243500i);
    }

    @Override // wq4.yf5, wq4.mo3
    public wq4.kd getBaseResponse() {
        return this.f243501m[1] ? this.BaseResponse : new wq4.kd();
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new py();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243495d;
        int i17 = 0;
        boolean[] zArr = this.f243501m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            wq4.kd kdVar = this.BaseResponse;
            if (kdVar != null && zArr[1]) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f243496e;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            if (zArr[4]) {
                aVar.a(4, this.f243497f);
            }
            if (zArr[5]) {
                aVar.a(5, this.f243498g);
            }
            String str = this.f243499h;
            if (str != null && zArr[6]) {
                aVar.j(6, str);
            }
            ow owVar = this.f243500i;
            if (owVar != null && zArr[7]) {
                aVar.i(7, owVar.computeSize());
                this.f243500i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            wq4.kd kdVar2 = this.BaseResponse;
            if (kdVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kdVar2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f243496e;
            if (gVar2 != null && zArr[3]) {
                iG += gl5.a.b(3, gVar2);
            }
            if (zArr[4]) {
                iG += gl5.a.a(4, this.f243497f);
            }
            if (zArr[5]) {
                iG += gl5.a.a(5, this.f243498g);
            }
            String str2 = this.f243499h;
            if (str2 != null && zArr[6]) {
                iG += gl5.a.j(6, str2);
            }
            ow owVar2 = this.f243500i;
            return (owVar2 == null || !zArr[7]) ? iG : iG + gl5.a.i(7, owVar2.computeSize());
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
                    zw zwVar = new zw();
                    if (bArr2 != null && bArr2.length > 0) {
                        zwVar.parseFrom(bArr2);
                    }
                    linkedList.add(zwVar);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f243496e = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f243497f = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243498g = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243499h = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    ow owVar3 = new ow();
                    if (bArr3 != null && bArr3.length > 0) {
                        owVar3.parseFrom(bArr3);
                    }
                    this.f243500i = owVar3;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(wq4.kd kdVar) {
        this.BaseResponse = kdVar;
        this.f243501m[1] = true;
        return this;
    }
}
