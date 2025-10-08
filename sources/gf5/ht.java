package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ht extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f240788d;

    /* renamed from: e, reason: collision with root package name */
    public gt f240789e;

    /* renamed from: f, reason: collision with root package name */
    public int f240790f;

    /* renamed from: g, reason: collision with root package name */
    public int f240791g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240792h = new boolean[5];

    static {
        new ht();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ht parseFrom(byte[] bArr) {
        return (ht) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ht)) {
            return false;
        }
        ht htVar = (ht) fVar;
        return oy0.f.a(Boolean.valueOf(this.f240788d), Boolean.valueOf(htVar.f240788d)) && oy0.f.a(this.f240789e, htVar.f240789e) && oy0.f.a(Integer.valueOf(this.f240790f), Integer.valueOf(htVar.f240790f)) && oy0.f.a(Integer.valueOf(this.f240791g), Integer.valueOf(htVar.f240791g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ht();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240792h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f240788d);
            }
            gt gtVar = this.f240789e;
            if (gtVar != null && zArr[2]) {
                aVar.i(2, gtVar.computeSize());
                this.f240789e.writeFields(aVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f240790f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f240791g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f240788d) : 0;
            gt gtVar2 = this.f240789e;
            if (gtVar2 != null && zArr[2]) {
                iA += gl5.a.i(2, gtVar2.computeSize());
            }
            if (zArr[3]) {
                iA += gl5.a.e(3, this.f240790f);
            }
            return zArr[4] ? iA + gl5.a.e(4, this.f240791g) : iA;
        }
        if (i16 == 2) {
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
            this.f240788d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f240790f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f240791g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            gt gtVar3 = new gt();
            if (bArr != null && bArr.length > 0) {
                gtVar3.parseFrom(bArr);
            }
            this.f240789e = gtVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
