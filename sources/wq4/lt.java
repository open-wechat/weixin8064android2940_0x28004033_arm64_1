package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class lt extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404384d;

    /* renamed from: e, reason: collision with root package name */
    public String f404385e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f404386f;

    /* renamed from: g, reason: collision with root package name */
    public int f404387g;

    /* renamed from: h, reason: collision with root package name */
    public int f404388h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lt)) {
            return false;
        }
        lt ltVar = (lt) fVar;
        return oy0.f.a(this.BaseResponse, ltVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f404384d), Integer.valueOf(ltVar.f404384d)) && oy0.f.a(this.f404385e, ltVar.f404385e) && oy0.f.a(this.f404386f, ltVar.f404386f) && oy0.f.a(Integer.valueOf(this.f404387g), Integer.valueOf(ltVar.f404387g)) && oy0.f.a(Integer.valueOf(this.f404388h), Integer.valueOf(ltVar.f404388h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f404384d);
            String str = this.f404385e;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f404386f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f404387g);
            aVar.e(6, this.f404388h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404384d);
            String str2 = this.f404385e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f404386f;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            return i17 + gl5.a.e(5, this.f404387g) + gl5.a.e(6, this.f404388h);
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
        lt ltVar = (lt) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    ltVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ltVar.f404384d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ltVar.f404385e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ltVar.f404386f = aVar3.d(iIntValue);
                return 0;
            case 5:
                ltVar.f404387g = aVar3.g(iIntValue);
                return 0;
            case 6:
                ltVar.f404388h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
