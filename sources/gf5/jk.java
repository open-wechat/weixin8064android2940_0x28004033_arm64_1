package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class jk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f241344d;

    /* renamed from: f, reason: collision with root package name */
    public int f241346f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f241345e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f241347g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241348h = new boolean[5];

    static {
        new jk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jk parseFrom(byte[] bArr) {
        return (jk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jk)) {
            return false;
        }
        jk jkVar = (jk) fVar;
        return oy0.f.a(this.f241344d, jkVar.f241344d) && oy0.f.a(this.f241345e, jkVar.f241345e) && oy0.f.a(Integer.valueOf(this.f241346f), Integer.valueOf(jkVar.f241346f)) && oy0.f.a(this.f241347g, jkVar.f241347g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241347g;
        LinkedList linkedList2 = this.f241345e;
        boolean[] zArr = this.f241348h;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f241344d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, linkedList2);
            if (zArr[3]) {
                aVar.e(3, this.f241346f);
            }
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f241344d;
            if (str2 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str2);
            }
            int iG = iJ + gl5.a.g(2, 1, linkedList2);
            if (zArr[3]) {
                iG += gl5.a.e(3, this.f241346f);
            }
            return iG + gl5.a.g(4, 1, linkedList);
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
            this.f241344d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            linkedList2.add(aVar3.k(iIntValue));
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241346f = aVar3.g(iIntValue);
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
}
