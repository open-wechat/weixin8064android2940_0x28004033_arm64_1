package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class dm extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f397423d;

    /* renamed from: e, reason: collision with root package name */
    public int f397424e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f397425f;

    /* renamed from: g, reason: collision with root package name */
    public int f397426g;

    /* renamed from: h, reason: collision with root package name */
    public String f397427h;

    /* renamed from: i, reason: collision with root package name */
    public int f397428i;

    /* renamed from: m, reason: collision with root package name */
    public int f397429m;

    /* renamed from: n, reason: collision with root package name */
    public oa5 f397430n;

    /* renamed from: o, reason: collision with root package name */
    public long f397431o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dm)) {
            return false;
        }
        dm dmVar = (dm) fVar;
        return oy0.f.a(Long.valueOf(this.f397423d), Long.valueOf(dmVar.f397423d)) && oy0.f.a(Integer.valueOf(this.f397424e), Integer.valueOf(dmVar.f397424e)) && oy0.f.a(Boolean.valueOf(this.f397425f), Boolean.valueOf(dmVar.f397425f)) && oy0.f.a(Integer.valueOf(this.f397426g), Integer.valueOf(dmVar.f397426g)) && oy0.f.a(this.f397427h, dmVar.f397427h) && oy0.f.a(Integer.valueOf(this.f397428i), Integer.valueOf(dmVar.f397428i)) && oy0.f.a(Integer.valueOf(this.f397429m), Integer.valueOf(dmVar.f397429m)) && oy0.f.a(this.f397430n, dmVar.f397430n) && oy0.f.a(Long.valueOf(this.f397431o), Long.valueOf(dmVar.f397431o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f397423d);
            aVar.e(2, this.f397424e);
            aVar.a(3, this.f397425f);
            aVar.e(4, this.f397426g);
            String str = this.f397427h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f397428i);
            aVar.e(7, this.f397429m);
            oa5 oa5Var = this.f397430n;
            if (oa5Var != null) {
                aVar.i(8, oa5Var.computeSize());
                this.f397430n.writeFields(aVar);
            }
            aVar.h(9, this.f397431o);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f397423d) + 0 + gl5.a.e(2, this.f397424e) + gl5.a.a(3, this.f397425f) + gl5.a.e(4, this.f397426g);
            String str2 = this.f397427h;
            if (str2 != null) {
                iH += gl5.a.j(5, str2);
            }
            int iE = iH + gl5.a.e(6, this.f397428i) + gl5.a.e(7, this.f397429m);
            oa5 oa5Var2 = this.f397430n;
            if (oa5Var2 != null) {
                iE += gl5.a.i(8, oa5Var2.computeSize());
            }
            return iE + gl5.a.h(9, this.f397431o);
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
        dm dmVar = (dm) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                dmVar.f397423d = aVar3.i(iIntValue);
                return 0;
            case 2:
                dmVar.f397424e = aVar3.g(iIntValue);
                return 0;
            case 3:
                dmVar.f397425f = aVar3.c(iIntValue);
                return 0;
            case 4:
                dmVar.f397426g = aVar3.g(iIntValue);
                return 0;
            case 5:
                dmVar.f397427h = aVar3.k(iIntValue);
                return 0;
            case 6:
                dmVar.f397428i = aVar3.g(iIntValue);
                return 0;
            case 7:
                dmVar.f397429m = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oa5 oa5Var3 = new oa5();
                    if (bArr != null && bArr.length > 0) {
                        oa5Var3.parseFrom(bArr);
                    }
                    dmVar.f397430n = oa5Var3;
                }
                return 0;
            case 9:
                dmVar.f397431o = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
