package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class gh4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public eh4 f399906d;

    /* renamed from: e */
    public String f399907e;

    /* renamed from: f */
    public String f399908f;

    /* renamed from: g */
    public long f399909g;

    /* renamed from: h */
    public String f399910h;

    /* renamed from: i */
    public String f399911i;

    /* renamed from: m */
    public int f399912m;

    /* renamed from: n */
    public int f399913n;

    /* renamed from: o */
    public long f399914o;

    /* renamed from: p */
    public String f399915p;

    /* renamed from: q */
    public String f399916q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gh4)) {
            return false;
        }
        gh4 gh4Var = (gh4) fVar;
        return oy0.f.a(this.f399906d, gh4Var.f399906d) && oy0.f.a(this.f399907e, gh4Var.f399907e) && oy0.f.a(this.f399908f, gh4Var.f399908f) && oy0.f.a(Long.valueOf(this.f399909g), Long.valueOf(gh4Var.f399909g)) && oy0.f.a(this.f399910h, gh4Var.f399910h) && oy0.f.a(this.f399911i, gh4Var.f399911i) && oy0.f.a(Integer.valueOf(this.f399912m), Integer.valueOf(gh4Var.f399912m)) && oy0.f.a(Integer.valueOf(this.f399913n), Integer.valueOf(gh4Var.f399913n)) && oy0.f.a(Long.valueOf(this.f399914o), Long.valueOf(gh4Var.f399914o)) && oy0.f.a(this.f399915p, gh4Var.f399915p) && oy0.f.a(this.f399916q, gh4Var.f399916q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            eh4 eh4Var = this.f399906d;
            if (eh4Var != null) {
                aVar.i(2, eh4Var.computeSize());
                this.f399906d.writeFields(aVar);
            }
            String str = this.f399907e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f399908f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f399909g);
            String str3 = this.f399910h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f399911i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(9, this.f399912m);
            aVar.e(13, this.f399913n);
            aVar.h(14, this.f399914o);
            String str5 = this.f399915p;
            if (str5 != null) {
                aVar.j(15, str5);
            }
            String str6 = this.f399916q;
            if (str6 != null) {
                aVar.j(16, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            eh4 eh4Var2 = this.f399906d;
            int i17 = eh4Var2 != null ? 0 + gl5.a.i(2, eh4Var2.computeSize()) : 0;
            String str7 = this.f399907e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f399908f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            int iH = i17 + gl5.a.h(5, this.f399909g);
            String str9 = this.f399910h;
            if (str9 != null) {
                iH += gl5.a.j(6, str9);
            }
            String str10 = this.f399911i;
            if (str10 != null) {
                iH += gl5.a.j(7, str10);
            }
            int iE = iH + gl5.a.e(9, this.f399912m) + gl5.a.e(13, this.f399913n) + gl5.a.h(14, this.f399914o);
            String str11 = this.f399915p;
            if (str11 != null) {
                iE += gl5.a.j(15, str11);
            }
            String str12 = this.f399916q;
            return str12 != null ? iE + gl5.a.j(16, str12) : iE;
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
        gh4 gh4Var = (gh4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    eh4 eh4Var3 = new eh4();
                    if (bArr != null && bArr.length > 0) {
                        eh4Var3.parseFrom(bArr);
                    }
                    gh4Var.f399906d = eh4Var3;
                }
                return 0;
            case 3:
                gh4Var.f399907e = aVar3.k(iIntValue);
                return 0;
            case 4:
                gh4Var.f399908f = aVar3.k(iIntValue);
                return 0;
            case 5:
                gh4Var.f399909g = aVar3.i(iIntValue);
                return 0;
            case 6:
                gh4Var.f399910h = aVar3.k(iIntValue);
                return 0;
            case 7:
                gh4Var.f399911i = aVar3.k(iIntValue);
                return 0;
            case 8:
            case 10:
            case 11:
            case 12:
            default:
                return -1;
            case 9:
                gh4Var.f399912m = aVar3.g(iIntValue);
                return 0;
            case 13:
                gh4Var.f399913n = aVar3.g(iIntValue);
                return 0;
            case 14:
                gh4Var.f399914o = aVar3.i(iIntValue);
                return 0;
            case 15:
                gh4Var.f399915p = aVar3.k(iIntValue);
                return 0;
            case 16:
                gh4Var.f399916q = aVar3.k(iIntValue);
                return 0;
        }
    }
}
