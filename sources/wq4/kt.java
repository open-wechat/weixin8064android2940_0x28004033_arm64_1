package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class kt extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403428d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403429e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403430f;

    /* renamed from: g, reason: collision with root package name */
    public String f403431g;

    /* renamed from: h, reason: collision with root package name */
    public int f403432h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kt)) {
            return false;
        }
        kt ktVar = (kt) fVar;
        return oy0.f.a(this.BaseRequest, ktVar.BaseRequest) && oy0.f.a(Integer.valueOf(this.f403428d), Integer.valueOf(ktVar.f403428d)) && oy0.f.a(this.f403429e, ktVar.f403429e) && oy0.f.a(this.f403430f, ktVar.f403430f) && oy0.f.a(this.f403431g, ktVar.f403431g) && oy0.f.a(Integer.valueOf(this.f403432h), Integer.valueOf(ktVar.f403432h));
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
            aVar.e(2, this.f403428d);
            com.tencent.mm.protobuf.g gVar = this.f403429e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f403430f;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            String str = this.f403431g;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f403432h);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403428d);
            com.tencent.mm.protobuf.g gVar3 = this.f403429e;
            if (gVar3 != null) {
                i17 += gl5.a.b(3, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f403430f;
            if (gVar4 != null) {
                i17 += gl5.a.b(4, gVar4);
            }
            String str2 = this.f403431g;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            return i17 + gl5.a.e(6, this.f403432h);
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
        kt ktVar = (kt) objArr[1];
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
                    ktVar.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ktVar.f403428d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ktVar.f403429e = aVar3.d(iIntValue);
                return 0;
            case 4:
                ktVar.f403430f = aVar3.d(iIntValue);
                return 0;
            case 5:
                ktVar.f403431g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ktVar.f403432h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
