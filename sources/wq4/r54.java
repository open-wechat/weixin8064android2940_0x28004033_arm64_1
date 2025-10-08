package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class r54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f408768d;

    /* renamed from: e */
    public String f408769e;

    /* renamed from: f */
    public final LinkedList f408770f = new LinkedList();

    /* renamed from: g */
    public String f408771g;

    /* renamed from: h */
    public com.tencent.mm.protobuf.g f408772h;

    /* renamed from: i */
    public String f408773i;

    /* renamed from: m */
    public String f408774m;

    /* renamed from: n */
    public int f408775n;

    /* renamed from: o */
    public boolean f408776o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r54)) {
            return false;
        }
        r54 r54Var = (r54) fVar;
        return oy0.f.a(Integer.valueOf(this.f408768d), Integer.valueOf(r54Var.f408768d)) && oy0.f.a(this.f408769e, r54Var.f408769e) && oy0.f.a(this.f408770f, r54Var.f408770f) && oy0.f.a(this.f408771g, r54Var.f408771g) && oy0.f.a(this.f408772h, r54Var.f408772h) && oy0.f.a(this.f408773i, r54Var.f408773i) && oy0.f.a(this.f408774m, r54Var.f408774m) && oy0.f.a(Integer.valueOf(this.f408775n), Integer.valueOf(r54Var.f408775n)) && oy0.f.a(Boolean.valueOf(this.f408776o), Boolean.valueOf(r54Var.f408776o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408770f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408768d);
            String str = this.f408769e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            String str2 = this.f408771g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f408772h;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            String str3 = this.f408773i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f408774m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f408775n);
            aVar.a(9, this.f408776o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408768d) + 0;
            String str5 = this.f408769e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            int iG = iE + gl5.a.g(3, 8, linkedList);
            String str6 = this.f408771g;
            if (str6 != null) {
                iG += gl5.a.j(4, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f408772h;
            if (gVar2 != null) {
                iG += gl5.a.b(5, gVar2);
            }
            String str7 = this.f408773i;
            if (str7 != null) {
                iG += gl5.a.j(6, str7);
            }
            String str8 = this.f408774m;
            if (str8 != null) {
                iG += gl5.a.j(7, str8);
            }
            return iG + gl5.a.e(8, this.f408775n) + gl5.a.a(9, this.f408776o);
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
        r54 r54Var = (r54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r54Var.f408768d = aVar3.g(iIntValue);
                return 0;
            case 2:
                r54Var.f408769e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ji6 ji6Var = new ji6();
                    if (bArr2 != null && bArr2.length > 0) {
                        ji6Var.parseFrom(bArr2);
                    }
                    r54Var.f408770f.add(ji6Var);
                }
                return 0;
            case 4:
                r54Var.f408771g = aVar3.k(iIntValue);
                return 0;
            case 5:
                r54Var.f408772h = aVar3.d(iIntValue);
                return 0;
            case 6:
                r54Var.f408773i = aVar3.k(iIntValue);
                return 0;
            case 7:
                r54Var.f408774m = aVar3.k(iIntValue);
                return 0;
            case 8:
                r54Var.f408775n = aVar3.g(iIntValue);
                return 0;
            case 9:
                r54Var.f408776o = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
