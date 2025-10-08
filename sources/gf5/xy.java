package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f246237d;

    /* renamed from: e, reason: collision with root package name */
    public String f246238e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f246239f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246240g = new boolean[4];

    static {
        new xy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xy parseFrom(byte[] bArr) {
        return (xy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xy)) {
            return false;
        }
        xy xyVar = (xy) fVar;
        return oy0.f.a(Integer.valueOf(this.f246237d), Integer.valueOf(xyVar.f246237d)) && oy0.f.a(this.f246238e, xyVar.f246238e) && oy0.f.a(this.f246239f, xyVar.f246239f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246239f;
        boolean[] zArr = this.f246240g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f246237d);
            }
            String str = this.f246238e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f246237d) : 0;
            String str2 = this.f246238e;
            if (str2 != null && zArr[2]) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.g(3, 1, linkedList);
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
            this.f246237d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246238e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        linkedList.add(aVar3.k(iIntValue));
        zArr[3] = true;
        return 0;
    }
}
