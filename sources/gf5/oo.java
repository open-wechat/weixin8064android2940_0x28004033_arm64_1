package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class oo extends com.tencent.mm.protobuf.f {

    /* renamed from: i */
    public static final oo f243107i = new oo();

    /* renamed from: d */
    public String f243108d;

    /* renamed from: e */
    public String f243109e;

    /* renamed from: f */
    public final LinkedList f243110f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f243111g = new LinkedList();

    /* renamed from: h */
    public final boolean[] f243112h = new boolean[5];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oo)) {
            return false;
        }
        oo ooVar = (oo) fVar;
        return oy0.f.a(this.f243108d, ooVar.f243108d) && oy0.f.a(this.f243109e, ooVar.f243109e) && oy0.f.a(this.f243110f, ooVar.f243110f) && oy0.f.a(this.f243111g, ooVar.f243111g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new oo();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243111g;
        LinkedList linkedList2 = this.f243110f;
        boolean[] zArr = this.f243112h;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243108d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f243109e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, linkedList2);
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f243108d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f243109e;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 1, linkedList2) + gl5.a.g(4, 1, linkedList);
        }
        if (i16 == 2) {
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
        if (iIntValue == 1) {
            this.f243108d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243109e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            linkedList2.add(aVar3.k(iIntValue));
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        linkedList.add(aVar3.k(iIntValue));
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (oo) super.parseFrom(bArr);
    }
}
