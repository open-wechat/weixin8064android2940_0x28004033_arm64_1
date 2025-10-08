package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243381d;

    /* renamed from: f, reason: collision with root package name */
    public String f243383f;

    /* renamed from: g, reason: collision with root package name */
    public sl f243384g;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f243382e = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243385h = new boolean[54];

    static {
        new pk();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pk parseFrom(byte[] bArr) {
        return (pk) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pk)) {
            return false;
        }
        pk pkVar = (pk) fVar;
        return oy0.f.a(Integer.valueOf(this.f243381d), Integer.valueOf(pkVar.f243381d)) && oy0.f.a(this.f243382e, pkVar.f243382e) && oy0.f.a(this.f243383f, pkVar.f243383f) && oy0.f.a(this.f243384g, pkVar.f243384g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pk();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243382e;
        boolean[] zArr = this.f243385h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243381d);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f243383f;
            if (str != null && zArr[51]) {
                aVar.j(51, str);
            }
            sl slVar = this.f243384g;
            if (slVar != null && zArr[53]) {
                aVar.i(53, slVar.computeSize());
                this.f243384g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = (zArr[1] ? 0 + gl5.a.e(1, this.f243381d) : 0) + gl5.a.g(2, 8, linkedList);
            String str2 = this.f243383f;
            if (str2 != null && zArr[51]) {
                iE += gl5.a.j(51, str2);
            }
            sl slVar2 = this.f243384g;
            return (slVar2 == null || !zArr[53]) ? iE : iE + gl5.a.i(53, slVar2.computeSize());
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
            this.f243381d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                ok okVar = new ok();
                if (bArr != null && bArr.length > 0) {
                    okVar.parseFrom(bArr);
                }
                linkedList.add(okVar);
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 51) {
            this.f243383f = aVar3.k(iIntValue);
            zArr[51] = true;
            return 0;
        }
        if (iIntValue != 53) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            sl slVar3 = new sl();
            if (bArr2 != null && bArr2.length > 0) {
                slVar3.parseFrom(bArr2);
            }
            this.f243384g = slVar3;
        }
        zArr[53] = true;
        return 0;
    }
}
