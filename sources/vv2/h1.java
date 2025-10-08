package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class h1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386455d;

    /* renamed from: e, reason: collision with root package name */
    public String f386456e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f386457f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public h6 f386458g;

    /* renamed from: h, reason: collision with root package name */
    public String f386459h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) fVar;
        return oy0.f.a(this.f386455d, h1Var.f386455d) && oy0.f.a(this.f386456e, h1Var.f386456e) && oy0.f.a(this.f386457f, h1Var.f386457f) && oy0.f.a(this.f386458g, h1Var.f386458g) && oy0.f.a(this.f386459h, h1Var.f386459h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386457f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386455d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386456e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            h6 h6Var = this.f386458g;
            if (h6Var != null) {
                aVar.i(4, h6Var.computeSize());
                this.f386458g.writeFields(aVar);
            }
            String str3 = this.f386459h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f386455d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f386456e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList);
            h6 h6Var2 = this.f386458g;
            if (h6Var2 != null) {
                iG += gl5.a.i(4, h6Var2.computeSize());
            }
            String str6 = this.f386459h;
            return str6 != null ? iG + gl5.a.j(5, str6) : iG;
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
        h1 h1Var = (h1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h1Var.f386455d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h1Var.f386456e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                l4 l4Var = new l4();
                if (bArr2 != null && bArr2.length > 0) {
                    l4Var.parseFrom(bArr2);
                }
                h1Var.f386457f.add(l4Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            h1Var.f386459h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            h6 h6Var3 = new h6();
            if (bArr3 != null && bArr3.length > 0) {
                h6Var3.parseFrom(bArr3);
            }
            h1Var.f386458g = h6Var3;
        }
        return 0;
    }
}
