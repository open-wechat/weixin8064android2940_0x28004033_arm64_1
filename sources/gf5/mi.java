package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mi extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f242481d;

    /* renamed from: e, reason: collision with root package name */
    public long f242482e;

    /* renamed from: f, reason: collision with root package name */
    public long f242483f;

    /* renamed from: g, reason: collision with root package name */
    public String f242484g;

    /* renamed from: h, reason: collision with root package name */
    public String f242485h;

    /* renamed from: m, reason: collision with root package name */
    public String f242487m;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f242486i = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f242488n = new boolean[8];

    static {
        new mi();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mi parseFrom(byte[] bArr) {
        return (mi) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mi)) {
            return false;
        }
        mi miVar = (mi) fVar;
        return oy0.f.a(Boolean.valueOf(this.f242481d), Boolean.valueOf(miVar.f242481d)) && oy0.f.a(Long.valueOf(this.f242482e), Long.valueOf(miVar.f242482e)) && oy0.f.a(Long.valueOf(this.f242483f), Long.valueOf(miVar.f242483f)) && oy0.f.a(this.f242484g, miVar.f242484g) && oy0.f.a(this.f242485h, miVar.f242485h) && oy0.f.a(this.f242486i, miVar.f242486i) && oy0.f.a(this.f242487m, miVar.f242487m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mi();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242486i;
        boolean[] zArr = this.f242488n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f242481d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f242482e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f242483f);
            }
            String str = this.f242484g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f242485h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            aVar.g(6, 8, linkedList);
            String str3 = this.f242487m;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f242481d) : 0;
            if (zArr[2]) {
                iA += gl5.a.h(2, this.f242482e);
            }
            if (zArr[3]) {
                iA += gl5.a.h(3, this.f242483f);
            }
            String str4 = this.f242484g;
            if (str4 != null && zArr[4]) {
                iA += gl5.a.j(4, str4);
            }
            String str5 = this.f242485h;
            if (str5 != null && zArr[5]) {
                iA += gl5.a.j(5, str5);
            }
            int iG = iA + gl5.a.g(6, 8, linkedList);
            String str6 = this.f242487m;
            return (str6 == null || !zArr[7]) ? iG : iG + gl5.a.j(7, str6);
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
                this.f242481d = aVar3.c(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242482e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242483f = aVar3.i(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242484g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f242485h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    yv yvVar = new yv();
                    if (bArr != null && bArr.length > 0) {
                        yvVar.parseFrom(bArr);
                    }
                    linkedList.add(yvVar);
                }
                zArr[6] = true;
                return 0;
            case 7:
                this.f242487m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
