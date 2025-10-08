package fl5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class f extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f231598d;

    /* renamed from: e */
    public String f231599e;

    /* renamed from: f */
    public String f231600f;

    /* renamed from: g */
    public String f231601g;

    /* renamed from: h */
    public String f231602h;

    /* renamed from: i */
    public int f231603i;

    /* renamed from: m */
    public e f231604m;

    /* renamed from: n */
    public com.tencent.mm.protobuf.g f231605n;

    /* renamed from: o */
    public com.tencent.mm.protobuf.g f231606o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f)) {
            return false;
        }
        f fVar2 = (f) fVar;
        return oy0.f.a(this.f231598d, fVar2.f231598d) && oy0.f.a(this.f231599e, fVar2.f231599e) && oy0.f.a(this.f231600f, fVar2.f231600f) && oy0.f.a(this.f231601g, fVar2.f231601g) && oy0.f.a(this.f231602h, fVar2.f231602h) && oy0.f.a(Integer.valueOf(this.f231603i), Integer.valueOf(fVar2.f231603i)) && oy0.f.a(this.f231604m, fVar2.f231604m) && oy0.f.a(this.f231605n, fVar2.f231605n) && oy0.f.a(this.f231606o, fVar2.f231606o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f231598d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f231599e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f231600f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f231601g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f231602h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f231603i);
            e eVar = this.f231604m;
            if (eVar != null) {
                aVar.i(7, eVar.computeSize());
                this.f231604m.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f231605n;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f231606o;
            if (gVar2 != null) {
                aVar.b(9, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f231598d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f231599e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f231600f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f231601g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f231602h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            int iE = iJ + gl5.a.e(6, this.f231603i);
            e eVar2 = this.f231604m;
            if (eVar2 != null) {
                iE += gl5.a.i(7, eVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar3 = this.f231605n;
            if (gVar3 != null) {
                iE += gl5.a.b(8, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f231606o;
            return gVar4 != null ? iE + gl5.a.b(9, gVar4) : iE;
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
        f fVar = (f) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fVar.f231598d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fVar.f231599e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fVar.f231600f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fVar.f231601g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fVar.f231602h = aVar3.k(iIntValue);
                return 0;
            case 6:
                fVar.f231603i = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e eVar3 = new e();
                    if (bArr != null && bArr.length > 0) {
                        eVar3.parseFrom(bArr);
                    }
                    fVar.f231604m = eVar3;
                }
                return 0;
            case 8:
                fVar.f231605n = aVar3.d(iIntValue);
                return 0;
            case 9:
                fVar.f231606o = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
