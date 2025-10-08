package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e40 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public String f239516e;

    /* renamed from: f, reason: collision with root package name */
    public long f239517f;

    /* renamed from: g, reason: collision with root package name */
    public String f239518g;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f239515d = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239519h = new boolean[5];

    static {
        new e40();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e40 parseFrom(byte[] bArr) {
        return (e40) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e40)) {
            return false;
        }
        e40 e40Var = (e40) fVar;
        return oy0.f.a(this.f239515d, e40Var.f239515d) && oy0.f.a(this.f239516e, e40Var.f239516e) && oy0.f.a(Long.valueOf(this.f239517f), Long.valueOf(e40Var.f239517f)) && oy0.f.a(this.f239518g, e40Var.f239518g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239515d;
        boolean[] zArr = this.f239519h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f239516e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.h(3, this.f239517f);
            }
            String str2 = this.f239518g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str3 = this.f239516e;
            if (str3 != null && zArr[2]) {
                iG += gl5.a.j(2, str3);
            }
            if (zArr[3]) {
                iG += gl5.a.h(3, this.f239517f);
            }
            String str4 = this.f239518g;
            return (str4 == null || !zArr[4]) ? iG : iG + gl5.a.j(4, str4);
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f239516e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue == 3) {
                this.f239517f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f239518g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            d40 d40Var = new d40();
            if (bArr != null && bArr.length > 0) {
                d40Var.parseFrom(bArr);
            }
            linkedList.add(d40Var);
        }
        zArr[1] = true;
        return 0;
    }
}
