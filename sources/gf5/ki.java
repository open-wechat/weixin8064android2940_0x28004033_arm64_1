package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ki extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f241663e;

    /* renamed from: f, reason: collision with root package name */
    public int f241664f;

    /* renamed from: g, reason: collision with root package name */
    public long f241665g;

    /* renamed from: h, reason: collision with root package name */
    public String f241666h;

    /* renamed from: i, reason: collision with root package name */
    public int f241667i;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f241662d = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f241668m = new boolean[7];

    static {
        new ki();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ki parseFrom(byte[] bArr) {
        return (ki) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ki)) {
            return false;
        }
        ki kiVar = (ki) fVar;
        return oy0.f.a(this.f241662d, kiVar.f241662d) && oy0.f.a(Integer.valueOf(this.f241663e), Integer.valueOf(kiVar.f241663e)) && oy0.f.a(Integer.valueOf(this.f241664f), Integer.valueOf(kiVar.f241664f)) && oy0.f.a(Long.valueOf(this.f241665g), Long.valueOf(kiVar.f241665g)) && oy0.f.a(this.f241666h, kiVar.f241666h) && oy0.f.a(Integer.valueOf(this.f241667i), Integer.valueOf(kiVar.f241667i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ki();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241662d;
        boolean[] zArr = this.f241668m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            if (zArr[2]) {
                aVar.e(2, this.f241663e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f241664f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f241665g);
            }
            String str = this.f241666h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            if (zArr[6]) {
                aVar.e(6, this.f241667i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            if (zArr[2]) {
                iG += gl5.a.e(2, this.f241663e);
            }
            if (zArr[3]) {
                iG += gl5.a.e(3, this.f241664f);
            }
            if (zArr[4]) {
                iG += gl5.a.h(4, this.f241665g);
            }
            String str2 = this.f241666h;
            if (str2 != null && zArr[5]) {
                iG += gl5.a.j(5, str2);
            }
            return zArr[6] ? iG + gl5.a.e(6, this.f241667i) : iG;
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
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    l2 l2Var = new l2();
                    if (bArr != null && bArr.length > 0) {
                        l2Var.parseFrom(bArr);
                    }
                    linkedList.add(l2Var);
                }
                zArr[1] = true;
                return 0;
            case 2:
                this.f241663e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241664f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241665g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241666h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241667i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
