package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public k90 f239922d;

    /* renamed from: f, reason: collision with root package name */
    public boolean f239924f;

    /* renamed from: g, reason: collision with root package name */
    public int f239925g;

    /* renamed from: h, reason: collision with root package name */
    public ga0 f239926h;

    /* renamed from: i, reason: collision with root package name */
    public String f239927i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f239928m;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f239923e = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f239929n = new boolean[8];

    static {
        new fa0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fa0)) {
            return false;
        }
        fa0 fa0Var = (fa0) fVar;
        return oy0.f.a(this.f239922d, fa0Var.f239922d) && oy0.f.a(this.f239923e, fa0Var.f239923e) && oy0.f.a(Boolean.valueOf(this.f239924f), Boolean.valueOf(fa0Var.f239924f)) && oy0.f.a(Integer.valueOf(this.f239925g), Integer.valueOf(fa0Var.f239925g)) && oy0.f.a(this.f239926h, fa0Var.f239926h) && oy0.f.a(this.f239927i, fa0Var.f239927i) && oy0.f.a(Boolean.valueOf(this.f239928m), Boolean.valueOf(fa0Var.f239928m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fa0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239923e;
        int i17 = 0;
        boolean[] zArr = this.f239929n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            k90 k90Var = this.f239922d;
            if (k90Var != null && zArr[1]) {
                aVar.i(1, k90Var.computeSize());
                this.f239922d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            if (zArr[3]) {
                aVar.a(3, this.f239924f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239925g);
            }
            ga0 ga0Var = this.f239926h;
            if (ga0Var != null && zArr[5]) {
                aVar.e(5, ga0Var.f240287d);
            }
            String str = this.f239927i;
            if (str != null && zArr[6]) {
                aVar.j(6, str);
            }
            if (zArr[7]) {
                aVar.a(7, this.f239928m);
            }
            return 0;
        }
        if (i16 == 1) {
            k90 k90Var2 = this.f239922d;
            if (k90Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, k90Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(2, 8, linkedList);
            if (zArr[3]) {
                iG += gl5.a.a(3, this.f239924f);
            }
            if (zArr[4]) {
                iG += gl5.a.e(4, this.f239925g);
            }
            ga0 ga0Var2 = this.f239926h;
            if (ga0Var2 != null && zArr[5]) {
                iG += gl5.a.e(5, ga0Var2.f240287d);
            }
            String str2 = this.f239927i;
            if (str2 != null && zArr[6]) {
                iG += gl5.a.j(6, str2);
            }
            return zArr[7] ? iG + gl5.a.a(7, this.f239928m) : iG;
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
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    k90 k90Var3 = new k90();
                    if (bArr != null && bArr.length > 0) {
                        k90Var3.parseFrom(bArr);
                    }
                    this.f239922d = k90Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ea0 ea0Var = new ea0();
                    if (bArr2 != null && bArr2.length > 0) {
                        ea0Var.parseFrom(bArr2);
                    }
                    linkedList.add(ea0Var);
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f239924f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239925g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                int iG2 = aVar3.g(iIntValue);
                this.f239926h = iG2 != 1 ? iG2 != 2 ? null : ga0.Modify : ga0.New;
                zArr[5] = true;
                return 0;
            case 6:
                this.f239927i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f239928m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (fa0) super.parseFrom(bArr);
    }
}
