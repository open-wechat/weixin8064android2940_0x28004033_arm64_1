package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239457d;

    /* renamed from: e, reason: collision with root package name */
    public String f239458e;

    /* renamed from: g, reason: collision with root package name */
    public String f239460g;

    /* renamed from: h, reason: collision with root package name */
    public String f239461h;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f239459f = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f239462i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f239463m = new boolean[7];

    static {
        new e00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public e00 parseFrom(byte[] bArr) {
        return (e00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e00)) {
            return false;
        }
        e00 e00Var = (e00) fVar;
        return oy0.f.a(this.f239457d, e00Var.f239457d) && oy0.f.a(this.f239458e, e00Var.f239458e) && oy0.f.a(this.f239459f, e00Var.f239459f) && oy0.f.a(this.f239460g, e00Var.f239460g) && oy0.f.a(this.f239461h, e00Var.f239461h) && oy0.f.a(this.f239462i, e00Var.f239462i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239462i;
        LinkedList linkedList2 = this.f239459f;
        int iJ = 0;
        boolean[] zArr = this.f239463m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239457d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239458e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList2);
            String str3 = this.f239460g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f239461h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            aVar.g(6, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f239457d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f239458e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList2);
            String str7 = this.f239460g;
            if (str7 != null && zArr[4]) {
                iG += gl5.a.j(4, str7);
            }
            String str8 = this.f239461h;
            if (str8 != null && zArr[5]) {
                iG += gl5.a.j(5, str8);
            }
            return iG + gl5.a.g(6, 1, linkedList);
        }
        if (i16 == 2) {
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
                this.f239457d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239458e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    d00 d00Var = new d00();
                    if (bArr != null && bArr.length > 0) {
                        d00Var.parseFrom(bArr);
                    }
                    linkedList2.add(d00Var);
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f239460g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239461h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                linkedList.add(aVar3.k(iIntValue));
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
