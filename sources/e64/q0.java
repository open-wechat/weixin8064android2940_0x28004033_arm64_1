package e64;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class q0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f219307d;

    /* renamed from: e, reason: collision with root package name */
    public String f219308e;

    /* renamed from: f, reason: collision with root package name */
    public String f219309f;

    /* renamed from: g, reason: collision with root package name */
    public String f219310g;

    /* renamed from: h, reason: collision with root package name */
    public String f219311h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f219312i;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f219313m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public String f219314n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q0)) {
            return false;
        }
        q0 q0Var = (q0) fVar;
        return oy0.f.a(this.f219307d, q0Var.f219307d) && oy0.f.a(this.f219308e, q0Var.f219308e) && oy0.f.a(this.f219309f, q0Var.f219309f) && oy0.f.a(this.f219310g, q0Var.f219310g) && oy0.f.a(this.f219311h, q0Var.f219311h) && oy0.f.a(Boolean.valueOf(this.f219312i), Boolean.valueOf(q0Var.f219312i)) && oy0.f.a(this.f219313m, q0Var.f219313m) && oy0.f.a(this.f219314n, q0Var.f219314n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f219313m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f219307d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f219308e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f219309f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f219310g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f219311h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.a(6, this.f219312i);
            aVar.g(7, 8, linkedList);
            String str6 = this.f219314n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f219307d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f219308e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f219309f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f219310g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f219311h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            int iA = iJ + gl5.a.a(6, this.f219312i) + gl5.a.g(7, 8, linkedList);
            String str12 = this.f219314n;
            return str12 != null ? iA + gl5.a.j(8, str12) : iA;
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
        q0 q0Var = (q0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q0Var.f219307d = aVar3.k(iIntValue);
                return 0;
            case 2:
                q0Var.f219308e = aVar3.k(iIntValue);
                return 0;
            case 3:
                q0Var.f219309f = aVar3.k(iIntValue);
                return 0;
            case 4:
                q0Var.f219310g = aVar3.k(iIntValue);
                return 0;
            case 5:
                q0Var.f219311h = aVar3.k(iIntValue);
                return 0;
            case 6:
                q0Var.f219312i = aVar3.c(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    j0 j0Var = new j0();
                    if (bArr2 != null && bArr2.length > 0) {
                        j0Var.parseFrom(bArr2);
                    }
                    q0Var.f219313m.add(j0Var);
                }
                return 0;
            case 8:
                q0Var.f219314n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
