package ew2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class o extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f224390d;

    /* renamed from: e */
    public n f224391e;

    /* renamed from: f */
    public String f224392f;

    /* renamed from: g */
    public String f224393g;

    /* renamed from: h */
    public a f224394h;

    /* renamed from: i */
    public c f224395i;

    /* renamed from: m */
    public int f224396m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o)) {
            return false;
        }
        o oVar = (o) fVar;
        return oy0.f.a(this.f224390d, oVar.f224390d) && oy0.f.a(this.f224391e, oVar.f224391e) && oy0.f.a(this.f224392f, oVar.f224392f) && oy0.f.a(this.f224393g, oVar.f224393g) && oy0.f.a(this.f224394h, oVar.f224394h) && oy0.f.a(this.f224395i, oVar.f224395i) && oy0.f.a(Integer.valueOf(this.f224396m), Integer.valueOf(oVar.f224396m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f224390d;
            if (str != null) {
                aVar.j(1, str);
            }
            n nVar = this.f224391e;
            if (nVar != null) {
                aVar.i(2, nVar.computeSize());
                this.f224391e.writeFields(aVar);
            }
            String str2 = this.f224392f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f224393g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            a aVar2 = this.f224394h;
            if (aVar2 != null) {
                aVar.i(5, aVar2.computeSize());
                this.f224394h.writeFields(aVar);
            }
            c cVar = this.f224395i;
            if (cVar != null) {
                aVar.i(6, cVar.computeSize());
                this.f224395i.writeFields(aVar);
            }
            aVar.e(7, this.f224396m);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f224390d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            n nVar2 = this.f224391e;
            if (nVar2 != null) {
                iJ += gl5.a.i(2, nVar2.computeSize());
            }
            String str5 = this.f224392f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f224393g;
            if (str6 != null) {
                iJ += gl5.a.j(4, str6);
            }
            a aVar3 = this.f224394h;
            if (aVar3 != null) {
                iJ += gl5.a.i(5, aVar3.computeSize());
            }
            c cVar2 = this.f224395i;
            if (cVar2 != null) {
                iJ += gl5.a.i(6, cVar2.computeSize());
            }
            return iJ + gl5.a.e(7, this.f224396m);
        }
        if (i16 == 2) {
            hl5.a aVar4 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        o oVar = (o) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                oVar.f224390d = aVar5.k(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    n nVar3 = new n();
                    if (bArr != null && bArr.length > 0) {
                        nVar3.parseFrom(bArr);
                    }
                    oVar.f224391e = nVar3;
                }
                return 0;
            case 3:
                oVar.f224392f = aVar5.k(iIntValue);
                return 0;
            case 4:
                oVar.f224393g = aVar5.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a aVar6 = new a();
                    if (bArr2 != null && bArr2.length > 0) {
                        aVar6.parseFrom(bArr2);
                    }
                    oVar.f224394h = aVar6;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar5.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    c cVar3 = new c();
                    if (bArr3 != null && bArr3.length > 0) {
                        cVar3.parseFrom(bArr3);
                    }
                    oVar.f224395i = cVar3;
                }
                return 0;
            case 7:
                oVar.f224396m = aVar5.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
