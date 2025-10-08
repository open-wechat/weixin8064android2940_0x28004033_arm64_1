package fl5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f231592d;

    /* renamed from: e, reason: collision with root package name */
    public String f231593e;

    /* renamed from: f, reason: collision with root package name */
    public int f231594f;

    /* renamed from: g, reason: collision with root package name */
    public String f231595g;

    /* renamed from: h, reason: collision with root package name */
    public String f231596h;

    /* renamed from: i, reason: collision with root package name */
    public g f231597i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(this.f231592d, eVar.f231592d) && oy0.f.a(this.f231593e, eVar.f231593e) && oy0.f.a(Integer.valueOf(this.f231594f), Integer.valueOf(eVar.f231594f)) && oy0.f.a(this.f231595g, eVar.f231595g) && oy0.f.a(this.f231596h, eVar.f231596h) && oy0.f.a(this.f231597i, eVar.f231597i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f231592d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f231593e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f231594f);
            String str3 = this.f231595g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f231596h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            g gVar = this.f231597i;
            if (gVar != null) {
                aVar.i(6, gVar.computeSize());
                this.f231597i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f231592d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f231593e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f231594f);
            String str7 = this.f231595g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f231596h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            g gVar2 = this.f231597i;
            return gVar2 != null ? iE + gl5.a.i(6, gVar2.computeSize()) : iE;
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
        e eVar = (e) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                eVar.f231592d = aVar3.k(iIntValue);
                return 0;
            case 2:
                eVar.f231593e = aVar3.k(iIntValue);
                return 0;
            case 3:
                eVar.f231594f = aVar3.g(iIntValue);
                return 0;
            case 4:
                eVar.f231595g = aVar3.k(iIntValue);
                return 0;
            case 5:
                eVar.f231596h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    g gVar3 = new g();
                    if (bArr != null && bArr.length > 0) {
                        gVar3.parseFrom(bArr);
                    }
                    eVar.f231597i = gVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
