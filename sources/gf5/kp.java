package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kp extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f241720d = new LinkedList();

    /* renamed from: e */
    public final LinkedList f241721e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f241722f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f241723g = new LinkedList();

    /* renamed from: h */
    public final boolean[] f241724h = new boolean[5];

    static {
        new kp();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public kp parseFrom(byte[] bArr) {
        return (kp) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kp)) {
            return false;
        }
        kp kpVar = (kp) fVar;
        return oy0.f.a(this.f241720d, kpVar.f241720d) && oy0.f.a(this.f241721e, kpVar.f241721e) && oy0.f.a(this.f241722f, kpVar.f241722f) && oy0.f.a(this.f241723g, kpVar.f241723g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kp();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241723g;
        LinkedList linkedList2 = this.f241722f;
        LinkedList linkedList3 = this.f241721e;
        LinkedList linkedList4 = this.f241720d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList4);
            aVar.g(2, 8, linkedList3);
            aVar.g(3, 3, linkedList2);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, linkedList4) + 0 + gl5.a.g(2, 8, linkedList3) + gl5.a.g(3, 3, linkedList2) + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        boolean[] zArr = this.f241724h;
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ip ipVar = new ip();
                if (bArr != null && bArr.length > 0) {
                    ipVar.parseFrom(bArr);
                }
                linkedList4.add(ipVar);
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                fp fpVar = new fp();
                if (bArr2 != null && bArr2.length > 0) {
                    fpVar.parseFrom(bArr2);
                }
                linkedList3.add(fpVar);
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            linkedList2.add(Long.valueOf(aVar3.i(iIntValue)));
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            ti tiVar = new ti();
            if (bArr3 != null && bArr3.length > 0) {
                tiVar.parseFrom(bArr3);
            }
            linkedList.add(tiVar);
        }
        zArr[4] = true;
        return 0;
    }
}
