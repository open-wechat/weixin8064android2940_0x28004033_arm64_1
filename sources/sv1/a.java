package sv1;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class a extends i {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f359310e;

    /* renamed from: f, reason: collision with root package name */
    public int f359311f;

    /* renamed from: g, reason: collision with root package name */
    public int f359312g;

    /* renamed from: h, reason: collision with root package name */
    public int f359313h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f359314i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f359315m;

    /* renamed from: n, reason: collision with root package name */
    public String f359316n;

    /* renamed from: o, reason: collision with root package name */
    public String f359317o;

    /* renamed from: p, reason: collision with root package name */
    public String f359318p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a)) {
            return false;
        }
        a aVar = (a) fVar;
        return oy0.f.a(this.f359341d, aVar.f359341d) && oy0.f.a(this.f359310e, aVar.f359310e) && oy0.f.a(Integer.valueOf(this.f359311f), Integer.valueOf(aVar.f359311f)) && oy0.f.a(Integer.valueOf(this.f359312g), Integer.valueOf(aVar.f359312g)) && oy0.f.a(Integer.valueOf(this.f359313h), Integer.valueOf(aVar.f359313h)) && oy0.f.a(this.f359314i, aVar.f359314i) && oy0.f.a(this.f359315m, aVar.f359315m) && oy0.f.a(this.f359316n, aVar.f359316n) && oy0.f.a(this.f359317o, aVar.f359317o) && oy0.f.a(this.f359318p, aVar.f359318p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            d dVar = this.f359341d;
            if (dVar != null) {
                aVar.i(1, dVar.computeSize());
                this.f359341d.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f359310e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f359311f);
            aVar.e(4, this.f359312g);
            aVar.e(5, this.f359313h);
            com.tencent.mm.protobuf.g gVar2 = this.f359314i;
            if (gVar2 != null) {
                aVar.b(6, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f359315m;
            if (gVar3 != null) {
                aVar.b(7, gVar3);
            }
            String str = this.f359316n;
            if (str != null) {
                aVar.j(10, str);
            }
            String str2 = this.f359317o;
            if (str2 != null) {
                aVar.j(11, str2);
            }
            String str3 = this.f359318p;
            if (str3 != null) {
                aVar.j(12, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            d dVar2 = this.f359341d;
            int i17 = dVar2 != null ? 0 + gl5.a.i(1, dVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f359310e;
            if (gVar4 != null) {
                i17 += gl5.a.b(2, gVar4);
            }
            int iE = i17 + gl5.a.e(3, this.f359311f) + gl5.a.e(4, this.f359312g) + gl5.a.e(5, this.f359313h);
            com.tencent.mm.protobuf.g gVar5 = this.f359314i;
            if (gVar5 != null) {
                iE += gl5.a.b(6, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f359315m;
            if (gVar6 != null) {
                iE += gl5.a.b(7, gVar6);
            }
            String str4 = this.f359316n;
            if (str4 != null) {
                iE += gl5.a.j(10, str4);
            }
            String str5 = this.f359317o;
            if (str5 != null) {
                iE += gl5.a.j(11, str5);
            }
            String str6 = this.f359318p;
            return str6 != null ? iE + gl5.a.j(12, str6) : iE;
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
        a aVar4 = (a) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    d dVar3 = new d();
                    if (bArr != null && bArr.length > 0) {
                        dVar3.parseFrom(bArr);
                    }
                    aVar4.f359341d = dVar3;
                }
                return 0;
            case 2:
                aVar4.f359310e = aVar3.d(iIntValue);
                return 0;
            case 3:
                aVar4.f359311f = aVar3.g(iIntValue);
                return 0;
            case 4:
                aVar4.f359312g = aVar3.g(iIntValue);
                return 0;
            case 5:
                aVar4.f359313h = aVar3.g(iIntValue);
                return 0;
            case 6:
                aVar4.f359314i = aVar3.d(iIntValue);
                return 0;
            case 7:
                aVar4.f359315m = aVar3.d(iIntValue);
                return 0;
            case 8:
            case 9:
            default:
                return -1;
            case 10:
                aVar4.f359316n = aVar3.k(iIntValue);
                return 0;
            case 11:
                aVar4.f359317o = aVar3.k(iIntValue);
                return 0;
            case 12:
                aVar4.f359318p = aVar3.k(iIntValue);
                return 0;
        }
    }
}
