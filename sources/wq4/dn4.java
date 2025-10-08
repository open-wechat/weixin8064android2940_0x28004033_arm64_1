package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class dn4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f397448d;

    /* renamed from: e */
    public String f397449e;

    /* renamed from: f */
    public int f397450f;

    /* renamed from: g */
    public int f397451g;

    /* renamed from: h */
    public String f397452h;

    /* renamed from: i */
    public String f397453i;

    /* renamed from: m */
    public int f397454m;

    /* renamed from: n */
    public rg0 f397455n;

    /* renamed from: o */
    public dj0 f397456o;

    /* renamed from: p */
    public final LinkedList f397457p = new LinkedList();

    /* renamed from: q */
    public final LinkedList f397458q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dn4)) {
            return false;
        }
        dn4 dn4Var = (dn4) fVar;
        return oy0.f.a(this.f397448d, dn4Var.f397448d) && oy0.f.a(this.f397449e, dn4Var.f397449e) && oy0.f.a(Integer.valueOf(this.f397450f), Integer.valueOf(dn4Var.f397450f)) && oy0.f.a(Integer.valueOf(this.f397451g), Integer.valueOf(dn4Var.f397451g)) && oy0.f.a(this.f397452h, dn4Var.f397452h) && oy0.f.a(this.f397453i, dn4Var.f397453i) && oy0.f.a(Integer.valueOf(this.f397454m), Integer.valueOf(dn4Var.f397454m)) && oy0.f.a(this.f397455n, dn4Var.f397455n) && oy0.f.a(this.f397456o, dn4Var.f397456o) && oy0.f.a(this.f397457p, dn4Var.f397457p) && oy0.f.a(this.f397458q, dn4Var.f397458q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397458q;
        LinkedList linkedList2 = this.f397457p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397448d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397449e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f397450f);
            aVar.e(4, this.f397451g);
            String str3 = this.f397452h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f397453i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.e(7, this.f397454m);
            rg0 rg0Var = this.f397455n;
            if (rg0Var != null) {
                aVar.i(8, rg0Var.computeSize());
                this.f397455n.writeFields(aVar);
            }
            dj0 dj0Var = this.f397456o;
            if (dj0Var != null) {
                aVar.i(9, dj0Var.computeSize());
                this.f397456o.writeFields(aVar);
            }
            aVar.g(10, 8, linkedList2);
            aVar.g(11, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f397448d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f397449e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f397450f) + gl5.a.e(4, this.f397451g);
            String str7 = this.f397452h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f397453i;
            if (str8 != null) {
                iE += gl5.a.j(6, str8);
            }
            int iE2 = iE + gl5.a.e(7, this.f397454m);
            rg0 rg0Var2 = this.f397455n;
            if (rg0Var2 != null) {
                iE2 += gl5.a.i(8, rg0Var2.computeSize());
            }
            dj0 dj0Var2 = this.f397456o;
            if (dj0Var2 != null) {
                iE2 += gl5.a.i(9, dj0Var2.computeSize());
            }
            return iE2 + gl5.a.g(10, 8, linkedList2) + gl5.a.g(11, 8, linkedList);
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
        dn4 dn4Var = (dn4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                dn4Var.f397448d = aVar3.k(iIntValue);
                return 0;
            case 2:
                dn4Var.f397449e = aVar3.k(iIntValue);
                return 0;
            case 3:
                dn4Var.f397450f = aVar3.g(iIntValue);
                return 0;
            case 4:
                dn4Var.f397451g = aVar3.g(iIntValue);
                return 0;
            case 5:
                dn4Var.f397452h = aVar3.k(iIntValue);
                return 0;
            case 6:
                dn4Var.f397453i = aVar3.k(iIntValue);
                return 0;
            case 7:
                dn4Var.f397454m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    rg0 rg0Var3 = new rg0();
                    if (bArr2 != null && bArr2.length > 0) {
                        rg0Var3.parseFrom(bArr2);
                    }
                    dn4Var.f397455n = rg0Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    dj0 dj0Var3 = new dj0();
                    if (bArr3 != null && bArr3.length > 0) {
                        dj0Var3.parseFrom(bArr3);
                    }
                    dn4Var.f397456o = dj0Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    xf5 xf5Var = new xf5();
                    if (bArr4 != null && bArr4.length > 0) {
                        xf5Var.parseFrom(bArr4);
                    }
                    dn4Var.f397457p.add(xf5Var);
                }
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    xf5 xf5Var2 = new xf5();
                    if (bArr5 != null && bArr5.length > 0) {
                        xf5Var2.parseFrom(bArr5);
                    }
                    dn4Var.f397458q.add(xf5Var2);
                }
                return 0;
            default:
                return -1;
        }
    }
}
