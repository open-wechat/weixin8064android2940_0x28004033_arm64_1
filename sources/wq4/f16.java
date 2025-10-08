package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398697d;

    /* renamed from: e, reason: collision with root package name */
    public String f398698e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398699f;

    /* renamed from: g, reason: collision with root package name */
    public int f398700g;

    /* renamed from: h, reason: collision with root package name */
    public int f398701h;

    /* renamed from: i, reason: collision with root package name */
    public xe0 f398702i;

    /* renamed from: m, reason: collision with root package name */
    public we0 f398703m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f16)) {
            return false;
        }
        f16 f16Var = (f16) fVar;
        return oy0.f.a(Integer.valueOf(this.f398697d), Integer.valueOf(f16Var.f398697d)) && oy0.f.a(this.f398698e, f16Var.f398698e) && oy0.f.a(this.f398699f, f16Var.f398699f) && oy0.f.a(Integer.valueOf(this.f398700g), Integer.valueOf(f16Var.f398700g)) && oy0.f.a(Integer.valueOf(this.f398701h), Integer.valueOf(f16Var.f398701h)) && oy0.f.a(this.f398702i, f16Var.f398702i) && oy0.f.a(this.f398703m, f16Var.f398703m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398697d);
            String str = this.f398698e;
            if (str != null) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f398699f;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f398700g);
            aVar.e(5, this.f398701h);
            xe0 xe0Var = this.f398702i;
            if (xe0Var != null) {
                aVar.i(6, xe0Var.computeSize());
                this.f398702i.writeFields(aVar);
            }
            we0 we0Var = this.f398703m;
            if (we0Var != null) {
                aVar.i(7, we0Var.computeSize());
                this.f398703m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398697d) + 0;
            String str2 = this.f398698e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f398699f;
            if (gVar2 != null) {
                iE += gl5.a.b(3, gVar2);
            }
            int iE2 = iE + gl5.a.e(4, this.f398700g) + gl5.a.e(5, this.f398701h);
            xe0 xe0Var2 = this.f398702i;
            if (xe0Var2 != null) {
                iE2 += gl5.a.i(6, xe0Var2.computeSize());
            }
            we0 we0Var2 = this.f398703m;
            return we0Var2 != null ? iE2 + gl5.a.i(7, we0Var2.computeSize()) : iE2;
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
        f16 f16Var = (f16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                f16Var.f398697d = aVar3.g(iIntValue);
                return 0;
            case 2:
                f16Var.f398698e = aVar3.k(iIntValue);
                return 0;
            case 3:
                f16Var.f398699f = aVar3.d(iIntValue);
                return 0;
            case 4:
                f16Var.f398700g = aVar3.g(iIntValue);
                return 0;
            case 5:
                f16Var.f398701h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    xe0 xe0Var3 = new xe0();
                    if (bArr != null && bArr.length > 0) {
                        xe0Var3.parseFrom(bArr);
                    }
                    f16Var.f398702i = xe0Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    we0 we0Var3 = new we0();
                    if (bArr2 != null && bArr2.length > 0) {
                        we0Var3.parseFrom(bArr2);
                    }
                    f16Var.f398703m = we0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
