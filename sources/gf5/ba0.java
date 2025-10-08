package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ba0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238543d;

    /* renamed from: f, reason: collision with root package name */
    public String f238545f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f238544e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238546g = new boolean[4];

    static {
        new ba0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ba0 parseFrom(byte[] bArr) {
        return (ba0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ba0)) {
            return false;
        }
        ba0 ba0Var = (ba0) fVar;
        return oy0.f.a(this.f238543d, ba0Var.f238543d) && oy0.f.a(this.f238544e, ba0Var.f238544e) && oy0.f.a(this.f238545f, ba0Var.f238545f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ba0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238544e;
        boolean[] zArr = this.f238546g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238543d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f238545f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f238543d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            String str4 = this.f238545f;
            return (str4 == null || !zArr[3]) ? iG : iG + gl5.a.j(3, str4);
        }
        if (i16 == 2) {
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
            this.f238543d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f238545f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            aa0 aa0Var = new aa0();
            if (bArr != null && bArr.length > 0) {
                aa0Var.parseFrom(bArr);
            }
            linkedList.add(aa0Var);
        }
        zArr[2] = true;
        return 0;
    }
}
