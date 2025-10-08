package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class im4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401720d;

    /* renamed from: e, reason: collision with root package name */
    public oy4 f401721e;

    /* renamed from: f, reason: collision with root package name */
    public double f401722f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f401723g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof im4)) {
            return false;
        }
        im4 im4Var = (im4) fVar;
        return oy0.f.a(this.f401720d, im4Var.f401720d) && oy0.f.a(this.f401721e, im4Var.f401721e) && oy0.f.a(Double.valueOf(this.f401722f), Double.valueOf(im4Var.f401722f)) && oy0.f.a(this.f401723g, im4Var.f401723g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401723g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401720d;
            if (str != null) {
                aVar.j(1, str);
            }
            oy4 oy4Var = this.f401721e;
            if (oy4Var != null) {
                aVar.i(2, oy4Var.computeSize());
                this.f401721e.writeFields(aVar);
            }
            aVar.c(3, this.f401722f);
            aVar.g(4, 4, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f401720d;
            int iJ = str2 != null ? 0 + gl5.a.j(1, str2) : 0;
            oy4 oy4Var2 = this.f401721e;
            if (oy4Var2 != null) {
                iJ += gl5.a.i(2, oy4Var2.computeSize());
            }
            return iJ + gl5.a.c(3, this.f401722f) + gl5.a.g(4, 4, linkedList);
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
        im4 im4Var = (im4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            im4Var.f401720d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                im4Var.f401722f = aVar3.e(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            im4Var.f401723g.add(Double.valueOf(aVar3.e(iIntValue)));
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            oy4 oy4Var3 = new oy4();
            if (bArr2 != null && bArr2.length > 0) {
                oy4Var3.parseFrom(bArr2);
            }
            im4Var.f401721e = oy4Var3;
        }
        return 0;
    }
}
