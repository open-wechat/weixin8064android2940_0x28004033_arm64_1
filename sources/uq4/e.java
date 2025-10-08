package uq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class e extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f375095d;

    /* renamed from: e, reason: collision with root package name */
    public int f375096e;

    /* renamed from: f, reason: collision with root package name */
    public int f375097f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f375098g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public String f375099h;

    /* renamed from: i, reason: collision with root package name */
    public String f375100i;

    /* renamed from: m, reason: collision with root package name */
    public String f375101m;

    /* renamed from: n, reason: collision with root package name */
    public String f375102n;

    /* renamed from: o, reason: collision with root package name */
    public String f375103o;

    /* renamed from: p, reason: collision with root package name */
    public int f375104p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e)) {
            return false;
        }
        e eVar = (e) fVar;
        return oy0.f.a(Integer.valueOf(this.f375095d), Integer.valueOf(eVar.f375095d)) && oy0.f.a(Integer.valueOf(this.f375096e), Integer.valueOf(eVar.f375096e)) && oy0.f.a(Integer.valueOf(this.f375097f), Integer.valueOf(eVar.f375097f)) && oy0.f.a(this.f375098g, eVar.f375098g) && oy0.f.a(this.f375099h, eVar.f375099h) && oy0.f.a(this.f375100i, eVar.f375100i) && oy0.f.a(this.f375101m, eVar.f375101m) && oy0.f.a(this.f375102n, eVar.f375102n) && oy0.f.a(this.f375103o, eVar.f375103o) && oy0.f.a(Integer.valueOf(this.f375104p), Integer.valueOf(eVar.f375104p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f375098g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f375095d);
            aVar.e(2, this.f375096e);
            aVar.e(3, this.f375097f);
            aVar.g(4, 8, linkedList);
            String str = this.f375099h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f375100i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f375101m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f375102n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f375103o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f375104p);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f375095d) + 0 + gl5.a.e(2, this.f375096e) + gl5.a.e(3, this.f375097f) + gl5.a.g(4, 8, linkedList);
            String str6 = this.f375099h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            String str7 = this.f375100i;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            String str8 = this.f375101m;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            String str9 = this.f375102n;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f375103o;
            if (str10 != null) {
                iE += gl5.a.j(9, str10);
            }
            return iE + gl5.a.e(10, this.f375104p);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
                eVar.f375095d = aVar3.g(iIntValue);
                return 0;
            case 2:
                eVar.f375096e = aVar3.g(iIntValue);
                return 0;
            case 3:
                eVar.f375097f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    d dVar = new d();
                    if (bArr2 != null && bArr2.length > 0) {
                        dVar.parseFrom(bArr2);
                    }
                    eVar.f375098g.add(dVar);
                }
                return 0;
            case 5:
                eVar.f375099h = aVar3.k(iIntValue);
                return 0;
            case 6:
                eVar.f375100i = aVar3.k(iIntValue);
                return 0;
            case 7:
                eVar.f375101m = aVar3.k(iIntValue);
                return 0;
            case 8:
                eVar.f375102n = aVar3.k(iIntValue);
                return 0;
            case 9:
                eVar.f375103o = aVar3.k(iIntValue);
                return 0;
            case 10:
                eVar.f375104p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
