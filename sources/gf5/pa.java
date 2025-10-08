package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class pa extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243321d;

    /* renamed from: f, reason: collision with root package name */
    public String f243323f;

    /* renamed from: g, reason: collision with root package name */
    public int f243324g;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f243322e = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f243325h = new boolean[5];

    static {
        new pa();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public pa parseFrom(byte[] bArr) {
        return (pa) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pa)) {
            return false;
        }
        pa paVar = (pa) fVar;
        return oy0.f.a(Integer.valueOf(this.f243321d), Integer.valueOf(paVar.f243321d)) && oy0.f.a(this.f243322e, paVar.f243322e) && oy0.f.a(this.f243323f, paVar.f243323f) && oy0.f.a(Integer.valueOf(this.f243324g), Integer.valueOf(paVar.f243324g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pa();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243322e;
        boolean[] zArr = this.f243325h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243321d);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f243323f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.e(4, this.f243324g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = (zArr[1] ? 0 + gl5.a.e(1, this.f243321d) : 0) + gl5.a.g(2, 8, linkedList);
            String str2 = this.f243323f;
            if (str2 != null && zArr[3]) {
                iE += gl5.a.j(3, str2);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f243324g) : iE;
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
            this.f243321d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f243323f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f243324g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            sl slVar = new sl();
            if (bArr != null && bArr.length > 0) {
                slVar.parseFrom(bArr);
            }
            linkedList.add(slVar);
        }
        zArr[2] = true;
        return 0;
    }
}
