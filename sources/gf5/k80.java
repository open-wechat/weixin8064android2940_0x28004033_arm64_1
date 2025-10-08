package gf5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class k80 extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final k80 f241562i = new k80();

    /* renamed from: d, reason: collision with root package name */
    public boolean f241563d;

    /* renamed from: e, reason: collision with root package name */
    public int f241564e;

    /* renamed from: f, reason: collision with root package name */
    public String f241565f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f241566g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241567h = new boolean[5];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k80)) {
            return false;
        }
        k80 k80Var = (k80) fVar;
        return oy0.f.a(Boolean.valueOf(this.f241563d), Boolean.valueOf(k80Var.f241563d)) && oy0.f.a(Integer.valueOf(this.f241564e), Integer.valueOf(k80Var.f241564e)) && oy0.f.a(this.f241565f, k80Var.f241565f) && oy0.f.a(this.f241566g, k80Var.f241566g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241566g;
        boolean[] zArr = this.f241567h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f241563d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241564e);
            }
            String str = this.f241565f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f241563d) : 0;
            if (zArr[2]) {
                iA += gl5.a.e(2, this.f241564e);
            }
            String str2 = this.f241565f;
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
            this.f241563d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241564e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241565f = aVar3.k(iIntValue);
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
            h80 h80Var = new h80();
            if (bArr != null && bArr.length > 0) {
                h80Var.parseFrom(bArr);
            }
            linkedList.add(h80Var);
        }
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (k80) super.parseFrom(bArr);
    }
}
