package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v54 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f412269d;

    /* renamed from: e */
    public String f412270e;

    /* renamed from: f */
    public String f412271f;

    /* renamed from: g */
    public long f412272g;

    /* renamed from: h */
    public w54 f412273h;

    /* renamed from: i */
    public String f412274i;

    /* renamed from: m */
    public int f412275m;

    /* renamed from: n */
    public int f412276n;

    /* renamed from: o */
    public String f412277o;

    /* renamed from: p */
    public String f412278p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v54)) {
            return false;
        }
        v54 v54Var = (v54) fVar;
        return oy0.f.a(this.f412269d, v54Var.f412269d) && oy0.f.a(this.f412270e, v54Var.f412270e) && oy0.f.a(this.f412271f, v54Var.f412271f) && oy0.f.a(Long.valueOf(this.f412272g), Long.valueOf(v54Var.f412272g)) && oy0.f.a(this.f412273h, v54Var.f412273h) && oy0.f.a(this.f412274i, v54Var.f412274i) && oy0.f.a(Integer.valueOf(this.f412275m), Integer.valueOf(v54Var.f412275m)) && oy0.f.a(Integer.valueOf(this.f412276n), Integer.valueOf(v54Var.f412276n)) && oy0.f.a(this.f412277o, v54Var.f412277o) && oy0.f.a(this.f412278p, v54Var.f412278p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412269d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412270e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f412271f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.h(4, this.f412272g);
            w54 w54Var = this.f412273h;
            if (w54Var != null) {
                aVar.i(7, w54Var.computeSize());
                this.f412273h.writeFields(aVar);
            }
            String str4 = this.f412274i;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            aVar.e(11, this.f412275m);
            aVar.e(12, this.f412276n);
            String str5 = this.f412277o;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            String str6 = this.f412278p;
            if (str6 != null) {
                aVar.j(15, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f412269d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f412270e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f412271f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            int iH = iJ + gl5.a.h(4, this.f412272g);
            w54 w54Var2 = this.f412273h;
            if (w54Var2 != null) {
                iH += gl5.a.i(7, w54Var2.computeSize());
            }
            String str10 = this.f412274i;
            if (str10 != null) {
                iH += gl5.a.j(10, str10);
            }
            int iE = iH + gl5.a.e(11, this.f412275m) + gl5.a.e(12, this.f412276n);
            String str11 = this.f412277o;
            if (str11 != null) {
                iE += gl5.a.j(14, str11);
            }
            String str12 = this.f412278p;
            return str12 != null ? iE + gl5.a.j(15, str12) : iE;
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
        v54 v54Var = (v54) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                v54Var.f412269d = aVar3.k(iIntValue);
                return 0;
            case 2:
                v54Var.f412270e = aVar3.k(iIntValue);
                return 0;
            case 3:
                v54Var.f412271f = aVar3.k(iIntValue);
                return 0;
            case 4:
                v54Var.f412272g = aVar3.i(iIntValue);
                return 0;
            case 5:
            case 6:
            case 8:
            case 9:
            case 13:
            default:
                return -1;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    w54 w54Var3 = new w54();
                    if (bArr != null && bArr.length > 0) {
                        w54Var3.parseFrom(bArr);
                    }
                    v54Var.f412273h = w54Var3;
                }
                return 0;
            case 10:
                v54Var.f412274i = aVar3.k(iIntValue);
                return 0;
            case 11:
                v54Var.f412275m = aVar3.g(iIntValue);
                return 0;
            case 12:
                v54Var.f412276n = aVar3.g(iIntValue);
                return 0;
            case 14:
                v54Var.f412277o = aVar3.k(iIntValue);
                return 0;
            case 15:
                v54Var.f412278p = aVar3.k(iIntValue);
                return 0;
        }
    }
}
