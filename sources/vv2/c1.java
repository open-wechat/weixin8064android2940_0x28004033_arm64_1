package vv2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386306d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386307e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f386308f;

    /* renamed from: g, reason: collision with root package name */
    public String f386309g;

    /* renamed from: h, reason: collision with root package name */
    public String f386310h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) fVar;
        return oy0.f.a(this.f386306d, c1Var.f386306d) && oy0.f.a(this.f386307e, c1Var.f386307e) && oy0.f.a(this.f386308f, c1Var.f386308f) && oy0.f.a(this.f386309g, c1Var.f386309g) && oy0.f.a(this.f386310h, c1Var.f386310h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386307e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386306d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f386308f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f386309g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f386310h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f386306d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.g(2, 8, linkedList);
            String str6 = this.f386308f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.f386309g;
            if (str7 != null) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f386310h;
            return str8 != null ? iJ + gl5.a.j(5, str8) : iJ;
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
        c1 c1Var = (c1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c1Var.f386306d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                c1Var.f386308f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                c1Var.f386309g = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            c1Var.f386310h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            u4 u4Var = new u4();
            if (bArr2 != null && bArr2.length > 0) {
                u4Var.parseFrom(bArr2);
            }
            c1Var.f386307e.add(u4Var);
        }
        return 0;
    }
}
