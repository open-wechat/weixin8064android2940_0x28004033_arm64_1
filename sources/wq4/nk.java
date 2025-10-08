package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f405708d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405709e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f405710f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public long f405711g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nk)) {
            return false;
        }
        nk nkVar = (nk) fVar;
        return oy0.f.a(Integer.valueOf(this.f405708d), Integer.valueOf(nkVar.f405708d)) && oy0.f.a(this.f405709e, nkVar.f405709e) && oy0.f.a(this.f405710f, nkVar.f405710f) && oy0.f.a(Long.valueOf(this.f405711g), Long.valueOf(nkVar.f405711g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f405708d);
            com.tencent.mm.protobuf.g gVar = this.f405709e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.g(3, 8, this.f405710f);
            aVar.h(4, this.f405711g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f405708d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f405709e;
            if (gVar2 != null) {
                iE += gl5.a.b(2, gVar2);
            }
            return iE + gl5.a.g(3, 8, this.f405710f) + gl5.a.h(4, this.f405711g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405710f.clear();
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
        nk nkVar = (nk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nkVar.f405708d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            nkVar.f405709e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            nkVar.f405711g = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            e65 e65Var = new e65();
            if (bArr2 != null && bArr2.length > 0) {
                e65Var.parseFrom(bArr2);
            }
            nkVar.f405710f.add(e65Var);
        }
        return 0;
    }
}
