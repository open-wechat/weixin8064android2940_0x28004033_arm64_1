package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class ls4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f404369d;

    /* renamed from: e */
    public String f404370e;

    /* renamed from: m */
    public String f404375m;

    /* renamed from: n */
    public String f404376n;

    /* renamed from: q */
    public String f404379q;

    /* renamed from: r */
    public String f404380r;

    /* renamed from: f */
    public int f404371f = 0;

    /* renamed from: g */
    public long f404372g = 0;

    /* renamed from: h */
    public long f404373h = 0;

    /* renamed from: i */
    public long f404374i = 0;

    /* renamed from: o */
    public int f404377o = 0;

    /* renamed from: p */
    public final LinkedList f404378p = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ls4)) {
            return false;
        }
        ls4 ls4Var = (ls4) fVar;
        return oy0.f.a(this.f404369d, ls4Var.f404369d) && oy0.f.a(this.f404370e, ls4Var.f404370e) && oy0.f.a(Integer.valueOf(this.f404371f), Integer.valueOf(ls4Var.f404371f)) && oy0.f.a(Long.valueOf(this.f404372g), Long.valueOf(ls4Var.f404372g)) && oy0.f.a(Long.valueOf(this.f404373h), Long.valueOf(ls4Var.f404373h)) && oy0.f.a(Long.valueOf(this.f404374i), Long.valueOf(ls4Var.f404374i)) && oy0.f.a(this.f404375m, ls4Var.f404375m) && oy0.f.a(this.f404376n, ls4Var.f404376n) && oy0.f.a(Integer.valueOf(this.f404377o), Integer.valueOf(ls4Var.f404377o)) && oy0.f.a(this.f404378p, ls4Var.f404378p) && oy0.f.a(this.f404379q, ls4Var.f404379q) && oy0.f.a(this.f404380r, ls4Var.f404380r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404378p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404369d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404370e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f404371f);
            aVar.h(4, this.f404372g);
            aVar.h(5, this.f404373h);
            aVar.h(6, this.f404374i);
            String str3 = this.f404375m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f404376n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f404377o);
            aVar.g(10, 3, linkedList);
            String str5 = this.f404379q;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            String str6 = this.f404380r;
            if (str6 == null) {
                return 0;
            }
            aVar.j(12, str6);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f404369d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f404370e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            int iE = iJ + gl5.a.e(3, this.f404371f) + gl5.a.h(4, this.f404372g) + gl5.a.h(5, this.f404373h) + gl5.a.h(6, this.f404374i);
            String str9 = this.f404375m;
            if (str9 != null) {
                iE += gl5.a.j(7, str9);
            }
            String str10 = this.f404376n;
            if (str10 != null) {
                iE += gl5.a.j(8, str10);
            }
            int iE2 = iE + gl5.a.e(9, this.f404377o) + gl5.a.g(10, 3, linkedList);
            String str11 = this.f404379q;
            if (str11 != null) {
                iE2 += gl5.a.j(11, str11);
            }
            String str12 = this.f404380r;
            return str12 != null ? iE2 + gl5.a.j(12, str12) : iE2;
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
        ls4 ls4Var = (ls4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ls4Var.f404369d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ls4Var.f404370e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ls4Var.f404371f = aVar3.g(iIntValue);
                return 0;
            case 4:
                ls4Var.f404372g = aVar3.i(iIntValue);
                return 0;
            case 5:
                ls4Var.f404373h = aVar3.i(iIntValue);
                return 0;
            case 6:
                ls4Var.f404374i = aVar3.i(iIntValue);
                return 0;
            case 7:
                ls4Var.f404375m = aVar3.k(iIntValue);
                return 0;
            case 8:
                ls4Var.f404376n = aVar3.k(iIntValue);
                return 0;
            case 9:
                ls4Var.f404377o = aVar3.g(iIntValue);
                return 0;
            case 10:
                ls4Var.f404378p.add(Long.valueOf(aVar3.i(iIntValue)));
                return 0;
            case 11:
                ls4Var.f404379q = aVar3.k(iIntValue);
                return 0;
            case 12:
                ls4Var.f404380r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
