package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class uh extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245054d;

    /* renamed from: i, reason: collision with root package name */
    public int f245059i;

    /* renamed from: m, reason: collision with root package name */
    public int f245060m;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f245055e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f245056f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f245057g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f245058h = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f245061n = new boolean[8];

    static {
        new uh();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public uh parseFrom(byte[] bArr) {
        return (uh) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uh)) {
            return false;
        }
        uh uhVar = (uh) fVar;
        return oy0.f.a(Integer.valueOf(this.f245054d), Integer.valueOf(uhVar.f245054d)) && oy0.f.a(this.f245055e, uhVar.f245055e) && oy0.f.a(this.f245056f, uhVar.f245056f) && oy0.f.a(this.f245057g, uhVar.f245057g) && oy0.f.a(this.f245058h, uhVar.f245058h) && oy0.f.a(Integer.valueOf(this.f245059i), Integer.valueOf(uhVar.f245059i)) && oy0.f.a(Integer.valueOf(this.f245060m), Integer.valueOf(uhVar.f245060m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uh();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f245058h;
        LinkedList linkedList2 = this.f245057g;
        LinkedList linkedList3 = this.f245056f;
        LinkedList linkedList4 = this.f245055e;
        boolean[] zArr = this.f245061n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245054d);
            }
            aVar.g(2, 1, linkedList4);
            aVar.g(3, 1, linkedList3);
            aVar.g(4, 1, linkedList2);
            aVar.g(5, 1, linkedList);
            if (zArr[6]) {
                aVar.e(6, this.f245059i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f245060m);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = (zArr[1] ? 0 + gl5.a.e(1, this.f245054d) : 0) + gl5.a.g(2, 1, linkedList4) + gl5.a.g(3, 1, linkedList3) + gl5.a.g(4, 1, linkedList2) + gl5.a.g(5, 1, linkedList);
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f245059i);
            }
            return zArr[7] ? iE + gl5.a.e(7, this.f245060m) : iE;
        }
        if (i16 == 2) {
            linkedList4.clear();
            linkedList3.clear();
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
        switch (iIntValue) {
            case 1:
                this.f245054d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                linkedList4.add(aVar3.k(iIntValue));
                zArr[2] = true;
                return 0;
            case 3:
                linkedList3.add(aVar3.k(iIntValue));
                zArr[3] = true;
                return 0;
            case 4:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[4] = true;
                return 0;
            case 5:
                linkedList.add(aVar3.k(iIntValue));
                zArr[5] = true;
                return 0;
            case 6:
                this.f245059i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f245060m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
