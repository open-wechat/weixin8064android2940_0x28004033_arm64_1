package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240809d;

    /* renamed from: e, reason: collision with root package name */
    public String f240810e;

    /* renamed from: f, reason: collision with root package name */
    public oz f240811f;

    /* renamed from: g, reason: collision with root package name */
    public String f240812g;

    /* renamed from: h, reason: collision with root package name */
    public String f240813h;

    /* renamed from: i, reason: collision with root package name */
    public int f240814i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f240815m = new boolean[7];

    static {
        new hy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hy parseFrom(byte[] bArr) {
        return (hy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hy)) {
            return false;
        }
        hy hyVar = (hy) fVar;
        return oy0.f.a(this.f240809d, hyVar.f240809d) && oy0.f.a(this.f240810e, hyVar.f240810e) && oy0.f.a(this.f240811f, hyVar.f240811f) && oy0.f.a(this.f240812g, hyVar.f240812g) && oy0.f.a(this.f240813h, hyVar.f240813h) && oy0.f.a(Integer.valueOf(this.f240814i), Integer.valueOf(hyVar.f240814i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f240815m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240809d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240810e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            oz ozVar = this.f240811f;
            if (ozVar != null && zArr[3]) {
                aVar.i(3, ozVar.computeSize());
                this.f240811f.writeFields(aVar);
            }
            String str3 = this.f240812g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            String str4 = this.f240813h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240814i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f240809d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f240810e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            oz ozVar2 = this.f240811f;
            if (ozVar2 != null && zArr[3]) {
                iJ += gl5.a.i(3, ozVar2.computeSize());
            }
            String str7 = this.f240812g;
            if (str7 != null && zArr[4]) {
                iJ += gl5.a.j(4, str7);
            }
            String str8 = this.f240813h;
            if (str8 != null && zArr[5]) {
                iJ += gl5.a.j(5, str8);
            }
            return zArr[6] ? iJ + gl5.a.e(6, this.f240814i) : iJ;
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
                this.f240809d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240810e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    oz ozVar3 = new oz();
                    if (bArr != null && bArr.length > 0) {
                        ozVar3.parseFrom(bArr);
                    }
                    this.f240811f = ozVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                this.f240812g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240813h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240814i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
