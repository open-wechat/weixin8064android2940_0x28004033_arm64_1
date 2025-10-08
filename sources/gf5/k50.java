package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class k50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f241533d;

    /* renamed from: e, reason: collision with root package name */
    public String f241534e;

    /* renamed from: g, reason: collision with root package name */
    public String f241536g;

    /* renamed from: h, reason: collision with root package name */
    public String f241537h;

    /* renamed from: i, reason: collision with root package name */
    public String f241538i;

    /* renamed from: m, reason: collision with root package name */
    public l20 f241539m;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f241535f = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f241540n = new boolean[8];

    static {
        new k50();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public k50 parseFrom(byte[] bArr) {
        return (k50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k50)) {
            return false;
        }
        k50 k50Var = (k50) fVar;
        return oy0.f.a(Long.valueOf(this.f241533d), Long.valueOf(k50Var.f241533d)) && oy0.f.a(this.f241534e, k50Var.f241534e) && oy0.f.a(this.f241535f, k50Var.f241535f) && oy0.f.a(this.f241536g, k50Var.f241536g) && oy0.f.a(this.f241537h, k50Var.f241537h) && oy0.f.a(this.f241538i, k50Var.f241538i) && oy0.f.a(this.f241539m, k50Var.f241539m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241535f;
        boolean[] zArr = this.f241540n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f241533d);
            }
            String str = this.f241534e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, linkedList);
            String str2 = this.f241536g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f241537h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f241538i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            l20 l20Var = this.f241539m;
            if (l20Var != null && zArr[7]) {
                aVar.i(7, l20Var.computeSize());
                this.f241539m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f241533d) : 0;
            String str5 = this.f241534e;
            if (str5 != null && zArr[2]) {
                iH += gl5.a.j(2, str5);
            }
            int iG = iH + gl5.a.g(3, 1, linkedList);
            String str6 = this.f241536g;
            if (str6 != null && zArr[4]) {
                iG += gl5.a.j(4, str6);
            }
            String str7 = this.f241537h;
            if (str7 != null && zArr[5]) {
                iG += gl5.a.j(5, str7);
            }
            String str8 = this.f241538i;
            if (str8 != null && zArr[6]) {
                iG += gl5.a.j(6, str8);
            }
            l20 l20Var2 = this.f241539m;
            return (l20Var2 == null || !zArr[7]) ? iG : iG + gl5.a.i(7, l20Var2.computeSize());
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
                this.f241533d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241534e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                linkedList.add(aVar3.k(iIntValue));
                zArr[3] = true;
                return 0;
            case 4:
                this.f241536g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241537h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241538i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    l20 l20Var3 = new l20();
                    if (bArr != null && bArr.length > 0) {
                        l20Var3.parseFrom(bArr);
                    }
                    this.f241539m = l20Var3;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
