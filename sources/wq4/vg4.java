package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class vg4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412500d;

    /* renamed from: e, reason: collision with root package name */
    public String f412501e;

    /* renamed from: f, reason: collision with root package name */
    public tg4 f412502f;

    /* renamed from: g, reason: collision with root package name */
    public String f412503g;

    /* renamed from: h, reason: collision with root package name */
    public int f412504h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f412505i;

    /* renamed from: m, reason: collision with root package name */
    public String f412506m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vg4)) {
            return false;
        }
        vg4 vg4Var = (vg4) fVar;
        return oy0.f.a(Integer.valueOf(this.f412500d), Integer.valueOf(vg4Var.f412500d)) && oy0.f.a(this.f412501e, vg4Var.f412501e) && oy0.f.a(this.f412502f, vg4Var.f412502f) && oy0.f.a(this.f412503g, vg4Var.f412503g) && oy0.f.a(Integer.valueOf(this.f412504h), Integer.valueOf(vg4Var.f412504h)) && oy0.f.a(Boolean.valueOf(this.f412505i), Boolean.valueOf(vg4Var.f412505i)) && oy0.f.a(this.f412506m, vg4Var.f412506m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412500d);
            String str = this.f412501e;
            if (str != null) {
                aVar.j(2, str);
            }
            tg4 tg4Var = this.f412502f;
            if (tg4Var != null) {
                aVar.i(3, tg4Var.computeSize());
                this.f412502f.writeFields(aVar);
            }
            String str2 = this.f412503g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.e(5, this.f412504h);
            aVar.a(6, this.f412505i);
            String str3 = this.f412506m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412500d) + 0;
            String str4 = this.f412501e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            tg4 tg4Var2 = this.f412502f;
            if (tg4Var2 != null) {
                iE += gl5.a.i(3, tg4Var2.computeSize());
            }
            String str5 = this.f412503g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            int iE2 = iE + gl5.a.e(5, this.f412504h) + gl5.a.a(6, this.f412505i);
            String str6 = this.f412506m;
            return str6 != null ? iE2 + gl5.a.j(7, str6) : iE2;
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
        vg4 vg4Var = (vg4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vg4Var.f412500d = aVar3.g(iIntValue);
                return 0;
            case 2:
                vg4Var.f412501e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    tg4 tg4Var3 = new tg4();
                    if (bArr != null && bArr.length > 0) {
                        tg4Var3.parseFrom(bArr);
                    }
                    vg4Var.f412502f = tg4Var3;
                }
                return 0;
            case 4:
                vg4Var.f412503g = aVar3.k(iIntValue);
                return 0;
            case 5:
                vg4Var.f412504h = aVar3.g(iIntValue);
                return 0;
            case 6:
                vg4Var.f412505i = aVar3.c(iIntValue);
                return 0;
            case 7:
                vg4Var.f412506m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
