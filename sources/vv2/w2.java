package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386864d;

    /* renamed from: e, reason: collision with root package name */
    public String f386865e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f386866f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public String f386867g;

    /* renamed from: h, reason: collision with root package name */
    public String f386868h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w2)) {
            return false;
        }
        w2 w2Var = (w2) fVar;
        return oy0.f.a(this.f386864d, w2Var.f386864d) && oy0.f.a(this.f386865e, w2Var.f386865e) && oy0.f.a(this.f386866f, w2Var.f386866f) && oy0.f.a(this.f386867g, w2Var.f386867g) && oy0.f.a(this.f386868h, w2Var.f386868h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386866f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386864d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386865e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            String str3 = this.f386867g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f386868h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f386864d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f386865e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList);
            String str7 = this.f386867g;
            if (str7 != null) {
                iG += gl5.a.j(4, str7);
            }
            String str8 = this.f386868h;
            return str8 != null ? iG + gl5.a.j(5, str8) : iG;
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
        w2 w2Var = (w2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            w2Var.f386864d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            w2Var.f386865e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                w2Var.f386867g = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            w2Var.f386868h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            l3 l3Var = new l3();
            if (bArr2 != null && bArr2.length > 0) {
                l3Var.parseFrom(bArr2);
            }
            w2Var.f386866f.add(l3Var);
        }
        return 0;
    }
}
