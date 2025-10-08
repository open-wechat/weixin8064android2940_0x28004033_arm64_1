package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class yk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415284d;

    /* renamed from: e, reason: collision with root package name */
    public int f415285e;

    /* renamed from: f, reason: collision with root package name */
    public String f415286f;

    /* renamed from: g, reason: collision with root package name */
    public String f415287g;

    /* renamed from: h, reason: collision with root package name */
    public String f415288h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f415289i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public int f415290m;

    /* renamed from: n, reason: collision with root package name */
    public String f415291n;

    /* renamed from: o, reason: collision with root package name */
    public int f415292o;

    /* renamed from: p, reason: collision with root package name */
    public gf5.h50 f415293p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yk)) {
            return false;
        }
        yk ykVar = (yk) fVar;
        return oy0.f.a(Integer.valueOf(this.f415284d), Integer.valueOf(ykVar.f415284d)) && oy0.f.a(Integer.valueOf(this.f415285e), Integer.valueOf(ykVar.f415285e)) && oy0.f.a(this.f415286f, ykVar.f415286f) && oy0.f.a(this.f415287g, ykVar.f415287g) && oy0.f.a(this.f415288h, ykVar.f415288h) && oy0.f.a(this.f415289i, ykVar.f415289i) && oy0.f.a(Integer.valueOf(this.f415290m), Integer.valueOf(ykVar.f415290m)) && oy0.f.a(this.f415291n, ykVar.f415291n) && oy0.f.a(Integer.valueOf(this.f415292o), Integer.valueOf(ykVar.f415292o)) && oy0.f.a(this.f415293p, ykVar.f415293p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415289i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415284d);
            aVar.e(2, this.f415285e);
            String str = this.f415286f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f415287g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f415288h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.g(6, 8, linkedList);
            aVar.e(7, this.f415290m);
            String str4 = this.f415291n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f415292o);
            gf5.h50 h50Var = this.f415293p;
            if (h50Var != null) {
                aVar.i(10, h50Var.computeSize());
                this.f415293p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415284d) + 0 + gl5.a.e(2, this.f415285e);
            String str5 = this.f415286f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f415287g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f415288h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            int iG = iE + gl5.a.g(6, 8, linkedList) + gl5.a.e(7, this.f415290m);
            String str8 = this.f415291n;
            if (str8 != null) {
                iG += gl5.a.j(8, str8);
            }
            int iE2 = iG + gl5.a.e(9, this.f415292o);
            gf5.h50 h50Var2 = this.f415293p;
            return h50Var2 != null ? iE2 + gl5.a.i(10, h50Var2.computeSize()) : iE2;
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
        yk ykVar = (yk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ykVar.f415284d = aVar3.g(iIntValue);
                return 0;
            case 2:
                ykVar.f415285e = aVar3.g(iIntValue);
                return 0;
            case 3:
                ykVar.f415286f = aVar3.k(iIntValue);
                return 0;
            case 4:
                ykVar.f415287g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ykVar.f415288h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    yk ykVar2 = new yk();
                    if (bArr2 != null && bArr2.length > 0) {
                        ykVar2.parseFrom(bArr2);
                    }
                    ykVar.f415289i.add(ykVar2);
                }
                return 0;
            case 7:
                ykVar.f415290m = aVar3.g(iIntValue);
                return 0;
            case 8:
                ykVar.f415291n = aVar3.k(iIntValue);
                return 0;
            case 9:
                ykVar.f415292o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    gf5.h50 h50Var3 = new gf5.h50();
                    if (bArr3 != null && bArr3.length > 0) {
                        h50Var3.parseFrom(bArr3);
                    }
                    ykVar.f415293p = h50Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
