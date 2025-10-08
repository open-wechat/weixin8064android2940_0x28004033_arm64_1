package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class sc6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409799d;

    /* renamed from: e, reason: collision with root package name */
    public String f409800e;

    /* renamed from: f, reason: collision with root package name */
    public int f409801f;

    /* renamed from: g, reason: collision with root package name */
    public String f409802g;

    /* renamed from: h, reason: collision with root package name */
    public nh5 f409803h;

    /* renamed from: i, reason: collision with root package name */
    public int f409804i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sc6)) {
            return false;
        }
        sc6 sc6Var = (sc6) fVar;
        return oy0.f.a(Integer.valueOf(this.f409799d), Integer.valueOf(sc6Var.f409799d)) && oy0.f.a(this.f409800e, sc6Var.f409800e) && oy0.f.a(Integer.valueOf(this.f409801f), Integer.valueOf(sc6Var.f409801f)) && oy0.f.a(this.f409802g, sc6Var.f409802g) && oy0.f.a(this.f409803h, sc6Var.f409803h) && oy0.f.a(Integer.valueOf(this.f409804i), Integer.valueOf(sc6Var.f409804i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409799d);
            String str = this.f409800e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f409801f);
            String str2 = this.f409802g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            nh5 nh5Var = this.f409803h;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f409803h.writeFields(aVar);
            }
            aVar.e(6, this.f409804i);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409799d) + 0;
            String str3 = this.f409800e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            int iE2 = iE + gl5.a.e(3, this.f409801f);
            String str4 = this.f409802g;
            if (str4 != null) {
                iE2 += gl5.a.j(4, str4);
            }
            nh5 nh5Var2 = this.f409803h;
            if (nh5Var2 != null) {
                iE2 += gl5.a.i(5, nh5Var2.computeSize());
            }
            return iE2 + gl5.a.e(6, this.f409804i);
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
        sc6 sc6Var = (sc6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sc6Var.f409799d = aVar3.g(iIntValue);
                return 0;
            case 2:
                sc6Var.f409800e = aVar3.k(iIntValue);
                return 0;
            case 3:
                sc6Var.f409801f = aVar3.g(iIntValue);
                return 0;
            case 4:
                sc6Var.f409802g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    sc6Var.f409803h = nh5Var3;
                }
                return 0;
            case 6:
                sc6Var.f409804i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
