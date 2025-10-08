package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public h f386534d;

    /* renamed from: e, reason: collision with root package name */
    public String f386535e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f386536f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f386537g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j4)) {
            return false;
        }
        j4 j4Var = (j4) fVar;
        return oy0.f.a(this.f386534d, j4Var.f386534d) && oy0.f.a(this.f386535e, j4Var.f386535e) && oy0.f.a(Boolean.valueOf(this.f386536f), Boolean.valueOf(j4Var.f386536f)) && oy0.f.a(this.f386537g, j4Var.f386537g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386537g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h hVar = this.f386534d;
            if (hVar != null) {
                aVar.i(1, hVar.computeSize());
                this.f386534d.writeFields(aVar);
            }
            String str = this.f386535e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f386536f);
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            h hVar2 = this.f386534d;
            int i17 = hVar2 != null ? 0 + gl5.a.i(1, hVar2.computeSize()) : 0;
            String str2 = this.f386535e;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.a(3, this.f386536f) + gl5.a.g(4, 1, linkedList);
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
        j4 j4Var = (j4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                j4Var.f386535e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                j4Var.f386536f = aVar3.c(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            j4Var.f386537g.add(aVar3.k(iIntValue));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i18 = 0; i18 < size; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i18);
            h hVar3 = new h();
            if (bArr2 != null && bArr2.length > 0) {
                hVar3.parseFrom(bArr2);
            }
            j4Var.f386534d = hVar3;
        }
        return 0;
    }
}
