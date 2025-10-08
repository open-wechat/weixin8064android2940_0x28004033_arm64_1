package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f386476d;

    /* renamed from: e, reason: collision with root package name */
    public String f386477e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f386478f;

    /* renamed from: g, reason: collision with root package name */
    public int f386479g;

    /* renamed from: h, reason: collision with root package name */
    public r3 f386480h;

    /* renamed from: i, reason: collision with root package name */
    public String f386481i;

    /* renamed from: n, reason: collision with root package name */
    public String f386483n;

    /* renamed from: o, reason: collision with root package name */
    public String f386484o;

    /* renamed from: q, reason: collision with root package name */
    public int f386486q;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f386482m = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f386485p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(Integer.valueOf(this.f386476d), Integer.valueOf(iVar.f386476d)) && oy0.f.a(this.f386477e, iVar.f386477e) && oy0.f.a(Boolean.valueOf(this.f386478f), Boolean.valueOf(iVar.f386478f)) && oy0.f.a(Integer.valueOf(this.f386479g), Integer.valueOf(iVar.f386479g)) && oy0.f.a(this.f386480h, iVar.f386480h) && oy0.f.a(this.f386481i, iVar.f386481i) && oy0.f.a(this.f386482m, iVar.f386482m) && oy0.f.a(this.f386483n, iVar.f386483n) && oy0.f.a(this.f386484o, iVar.f386484o) && oy0.f.a(this.f386485p, iVar.f386485p) && oy0.f.a(Integer.valueOf(this.f386486q), Integer.valueOf(iVar.f386486q));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386485p;
        LinkedList linkedList2 = this.f386482m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f386476d);
            String str = this.f386477e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f386478f);
            aVar.e(4, this.f386479g);
            r3 r3Var = this.f386480h;
            if (r3Var != null) {
                aVar.i(5, r3Var.computeSize());
                this.f386480h.writeFields(aVar);
            }
            String str2 = this.f386481i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.g(7, 8, linkedList2);
            String str3 = this.f386483n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f386484o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.g(10, 8, linkedList);
            aVar.e(11, this.f386486q);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f386476d) + 0;
            String str5 = this.f386477e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            int iA = iE + gl5.a.a(3, this.f386478f) + gl5.a.e(4, this.f386479g);
            r3 r3Var2 = this.f386480h;
            if (r3Var2 != null) {
                iA += gl5.a.i(5, r3Var2.computeSize());
            }
            String str6 = this.f386481i;
            if (str6 != null) {
                iA += gl5.a.j(6, str6);
            }
            int iG = iA + gl5.a.g(7, 8, linkedList2);
            String str7 = this.f386483n;
            if (str7 != null) {
                iG += gl5.a.j(8, str7);
            }
            String str8 = this.f386484o;
            if (str8 != null) {
                iG += gl5.a.j(9, str8);
            }
            return iG + gl5.a.g(10, 8, linkedList) + gl5.a.e(11, this.f386486q);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        i iVar = (i) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                iVar.f386476d = aVar3.g(iIntValue);
                return 0;
            case 2:
                iVar.f386477e = aVar3.k(iIntValue);
                return 0;
            case 3:
                iVar.f386478f = aVar3.c(iIntValue);
                return 0;
            case 4:
                iVar.f386479g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    r3 r3Var3 = new r3();
                    if (bArr2 != null && bArr2.length > 0) {
                        r3Var3.parseFrom(bArr2);
                    }
                    iVar.f386480h = r3Var3;
                }
                return 0;
            case 6:
                iVar.f386481i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    f0 f0Var = new f0();
                    if (bArr3 != null && bArr3.length > 0) {
                        f0Var.parseFrom(bArr3);
                    }
                    iVar.f386482m.add(f0Var);
                }
                return 0;
            case 8:
                iVar.f386483n = aVar3.k(iIntValue);
                return 0;
            case 9:
                iVar.f386484o = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    z zVar = new z();
                    if (bArr4 != null && bArr4.length > 0) {
                        zVar.parseFrom(bArr4);
                    }
                    iVar.f386485p.add(zVar);
                }
                return 0;
            case 11:
                iVar.f386486q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
