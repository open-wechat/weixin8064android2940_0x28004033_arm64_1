package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class o3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242892d;

    /* renamed from: e, reason: collision with root package name */
    public String f242893e;

    /* renamed from: f, reason: collision with root package name */
    public float f242894f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f242895g;

    /* renamed from: h, reason: collision with root package name */
    public fg f242896h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f242897i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f242898m = new boolean[7];

    static {
        new o3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o3 parseFrom(byte[] bArr) {
        return (o3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) fVar;
        return oy0.f.a(this.f242892d, o3Var.f242892d) && oy0.f.a(this.f242893e, o3Var.f242893e) && oy0.f.a(Float.valueOf(this.f242894f), Float.valueOf(o3Var.f242894f)) && oy0.f.a(Boolean.valueOf(this.f242895g), Boolean.valueOf(o3Var.f242895g)) && oy0.f.a(this.f242896h, o3Var.f242896h) && oy0.f.a(Boolean.valueOf(this.f242897i), Boolean.valueOf(o3Var.f242897i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f242898m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242892d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242893e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.d(3, this.f242894f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f242895g);
            }
            fg fgVar = this.f242896h;
            if (fgVar != null && zArr[5]) {
                aVar.i(5, fgVar.computeSize());
                this.f242896h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.a(6, this.f242897i);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f242892d;
            if (str3 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f242893e;
            if (str4 != null && zArr[2]) {
                i17 += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                i17 += gl5.a.d(3, this.f242894f);
            }
            if (zArr[4]) {
                i17 += gl5.a.a(4, this.f242895g);
            }
            fg fgVar2 = this.f242896h;
            if (fgVar2 != null && zArr[5]) {
                i17 += gl5.a.i(5, fgVar2.computeSize());
            }
            return zArr[6] ? i17 + gl5.a.a(6, this.f242897i) : i17;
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
                this.f242892d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242893e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242894f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f242895g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    fg fgVar3 = new fg();
                    if (bArr != null && bArr.length > 0) {
                        fgVar3.parseFrom(bArr);
                    }
                    this.f242896h = fgVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f242897i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
