package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class wu extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f245916d;

    /* renamed from: e, reason: collision with root package name */
    public qu f245917e;

    /* renamed from: f, reason: collision with root package name */
    public String f245918f;

    /* renamed from: g, reason: collision with root package name */
    public int f245919g;

    /* renamed from: h, reason: collision with root package name */
    public ru f245920h;

    /* renamed from: i, reason: collision with root package name */
    public xu f245921i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f245922m = new boolean[7];

    static {
        new wu();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wu)) {
            return false;
        }
        wu wuVar = (wu) fVar;
        return oy0.f.a(this.f245916d, wuVar.f245916d) && oy0.f.a(this.f245917e, wuVar.f245917e) && oy0.f.a(this.f245918f, wuVar.f245918f) && oy0.f.a(Integer.valueOf(this.f245919g), Integer.valueOf(wuVar.f245919g)) && oy0.f.a(this.f245920h, wuVar.f245920h) && oy0.f.a(this.f245921i, wuVar.f245921i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wu();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f245922m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f245916d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            qu quVar = this.f245917e;
            if (quVar != null && zArr[2]) {
                aVar.e(2, quVar.f243806d);
            }
            String str2 = this.f245918f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245919g);
            }
            ru ruVar = this.f245920h;
            if (ruVar != null && zArr[5]) {
                aVar.i(5, ruVar.computeSize());
                this.f245920h.writeFields(aVar);
            }
            xu xuVar = this.f245921i;
            if (xuVar != null && zArr[6]) {
                aVar.e(6, xuVar.f246216d);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f245916d;
            if (str3 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str3);
            }
            qu quVar2 = this.f245917e;
            if (quVar2 != null && zArr[2]) {
                i17 += gl5.a.e(2, quVar2.f243806d);
            }
            String str4 = this.f245918f;
            if (str4 != null && zArr[3]) {
                i17 += gl5.a.j(3, str4);
            }
            if (zArr[4]) {
                i17 += gl5.a.e(4, this.f245919g);
            }
            ru ruVar2 = this.f245920h;
            if (ruVar2 != null && zArr[5]) {
                i17 += gl5.a.i(5, ruVar2.computeSize());
            }
            xu xuVar2 = this.f245921i;
            return (xuVar2 == null || !zArr[6]) ? i17 : i17 + gl5.a.e(6, xuVar2.f246216d);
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
        switch (iIntValue) {
            case 1:
                this.f245916d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f245917e = qu.a(aVar3.g(iIntValue));
                zArr[2] = true;
                return 0;
            case 3:
                this.f245918f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f245919g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    ru ruVar3 = new ru();
                    if (bArr != null && bArr.length > 0) {
                        ruVar3.parseFrom(bArr);
                    }
                    this.f245920h = ruVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                int iG = aVar3.g(iIntValue);
                this.f245921i = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? null : xu.HybridRouterPageStatePageDisappear : xu.HybridRouterPageStatePageAppear : xu.HybridRouterPageStatePageExit : xu.HybridRouterPageStatePageEnter : xu.HybridRouterPageStateDefault;
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (wu) super.parseFrom(bArr);
    }
}
