package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class gt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240442d;

    /* renamed from: e, reason: collision with root package name */
    public String f240443e;

    /* renamed from: f, reason: collision with root package name */
    public String f240444f;

    /* renamed from: g, reason: collision with root package name */
    public String f240445g;

    /* renamed from: h, reason: collision with root package name */
    public String f240446h;

    /* renamed from: i, reason: collision with root package name */
    public int f240447i;

    /* renamed from: m, reason: collision with root package name */
    public int f240448m;

    /* renamed from: n, reason: collision with root package name */
    public xd f240449n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f240450o = new boolean[22];

    static {
        new gt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public gt parseFrom(byte[] bArr) {
        return (gt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gt)) {
            return false;
        }
        gt gtVar = (gt) fVar;
        return oy0.f.a(this.f240442d, gtVar.f240442d) && oy0.f.a(this.f240443e, gtVar.f240443e) && oy0.f.a(this.f240444f, gtVar.f240444f) && oy0.f.a(this.f240445g, gtVar.f240445g) && oy0.f.a(this.f240446h, gtVar.f240446h) && oy0.f.a(Integer.valueOf(this.f240447i), Integer.valueOf(gtVar.f240447i)) && oy0.f.a(Integer.valueOf(this.f240448m), Integer.valueOf(gtVar.f240448m)) && oy0.f.a(this.f240449n, gtVar.f240449n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new gt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f240450o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240442d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f240443e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f240444f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f240445g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            String str5 = this.f240446h;
            if (str5 != null && zArr[5]) {
                aVar.j(5, str5);
            }
            if (zArr[6]) {
                aVar.e(6, this.f240447i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f240448m);
            }
            xd xdVar = this.f240449n;
            if (xdVar != null && zArr[21]) {
                aVar.i(21, xdVar.computeSize());
                this.f240449n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f240442d;
            if (str6 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str6);
            }
            String str7 = this.f240443e;
            if (str7 != null && zArr[2]) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f240444f;
            if (str8 != null && zArr[3]) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f240445g;
            if (str9 != null && zArr[4]) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f240446h;
            if (str10 != null && zArr[5]) {
                iE += gl5.a.j(5, str10);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f240447i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f240448m);
            }
            xd xdVar2 = this.f240449n;
            return (xdVar2 == null || !zArr[21]) ? iE : iE + gl5.a.i(21, xdVar2.computeSize());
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
        if (iIntValue == 21) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                xd xdVar3 = new xd();
                if (bArr != null && bArr.length > 0) {
                    xdVar3.parseFrom(bArr);
                }
                this.f240449n = xdVar3;
            }
            zArr[21] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f240442d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240443e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240444f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240445g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240446h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240447i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240448m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
