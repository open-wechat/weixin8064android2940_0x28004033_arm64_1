package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class zi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f416029d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f416030e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f416031f;

    /* renamed from: g, reason: collision with root package name */
    public String f416032g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zi)) {
            return false;
        }
        zi ziVar = (zi) fVar;
        return oy0.f.a(this.f416029d, ziVar.f416029d) && oy0.f.a(this.f416030e, ziVar.f416030e) && oy0.f.a(this.f416031f, ziVar.f416031f) && oy0.f.a(this.f416032g, ziVar.f416032g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(15, 8, this.f416029d);
            aVar.g(17, 1, this.f416030e);
            String str = this.f416031f;
            if (str != null) {
                aVar.j(18, str);
            }
            String str2 = this.f416032g;
            if (str2 != null) {
                aVar.j(19, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(15, 8, this.f416029d) + 0 + gl5.a.g(17, 1, this.f416030e);
            String str3 = this.f416031f;
            if (str3 != null) {
                iG += gl5.a.j(18, str3);
            }
            String str4 = this.f416032g;
            return str4 != null ? iG + gl5.a.j(19, str4) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f416029d.clear();
            this.f416030e.clear();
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
        zi ziVar = (zi) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 15:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    at6 at6Var = new at6();
                    if (bArr2 != null && bArr2.length > 0) {
                        at6Var.parseFrom(bArr2);
                    }
                    ziVar.f416029d.add(at6Var);
                }
                return 0;
            case 16:
            default:
                return -1;
            case 17:
                ziVar.f416030e.add(aVar3.k(iIntValue));
                return 0;
            case 18:
                ziVar.f416031f = aVar3.k(iIntValue);
                return 0;
            case 19:
                ziVar.f416032g = aVar3.k(iIntValue);
                return 0;
        }
    }
}
