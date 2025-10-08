package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i90 extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final i90 f240938i = new i90();

    /* renamed from: d, reason: collision with root package name */
    public boolean f240939d;

    /* renamed from: e, reason: collision with root package name */
    public int f240940e;

    /* renamed from: f, reason: collision with root package name */
    public String f240941f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f240942g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240943h = new boolean[5];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i90)) {
            return false;
        }
        i90 i90Var = (i90) fVar;
        return oy0.f.a(Boolean.valueOf(this.f240939d), Boolean.valueOf(i90Var.f240939d)) && oy0.f.a(Integer.valueOf(this.f240940e), Integer.valueOf(i90Var.f240940e)) && oy0.f.a(this.f240941f, i90Var.f240941f) && oy0.f.a(this.f240942g, i90Var.f240942g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240942g;
        boolean[] zArr = this.f240943h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f240939d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240940e);
            }
            String str = this.f240941f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f240939d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f240940e);
            }
            String str2 = this.f240941f;
            if (str2 != null && zArr[3]) {
                iA += gl5.a.j(3, str2);
            }
            return iA + gl5.a.g(4, 8, linkedList);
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
            this.f240939d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240940e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240941f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            b90 b90Var = new b90();
            if (bArr != null && bArr.length > 0) {
                b90Var.parseFrom(bArr);
            }
            linkedList.add(b90Var);
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (i90) super.parseFrom(bArr);
    }
}
