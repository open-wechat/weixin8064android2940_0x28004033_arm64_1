package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class yv2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public q96 f415555d;

    /* renamed from: e */
    public String f415556e = "";

    /* renamed from: f */
    public boolean f415557f = false;

    /* renamed from: g */
    public String f415558g = "";

    /* renamed from: h */
    public boolean f415559h = false;

    /* renamed from: i */
    public long f415560i = 0;

    /* renamed from: m */
    public int f415561m = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yv2)) {
            return false;
        }
        yv2 yv2Var = (yv2) fVar;
        return oy0.f.a(this.f415555d, yv2Var.f415555d) && oy0.f.a(this.f415556e, yv2Var.f415556e) && oy0.f.a(Boolean.valueOf(this.f415557f), Boolean.valueOf(yv2Var.f415557f)) && oy0.f.a(this.f415558g, yv2Var.f415558g) && oy0.f.a(Boolean.valueOf(this.f415559h), Boolean.valueOf(yv2Var.f415559h)) && oy0.f.a(Long.valueOf(this.f415560i), Long.valueOf(yv2Var.f415560i)) && oy0.f.a(Integer.valueOf(this.f415561m), Integer.valueOf(yv2Var.f415561m));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            q96 q96Var = this.f415555d;
            if (q96Var != null) {
                aVar.i(1, q96Var.computeSize());
                this.f415555d.writeFields(aVar);
            }
            String str = this.f415556e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f415557f);
            String str2 = this.f415558g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(5, this.f415559h);
            aVar.h(6, this.f415560i);
            aVar.e(7, this.f415561m);
            return 0;
        }
        if (i16 == 1) {
            q96 q96Var2 = this.f415555d;
            int i17 = q96Var2 != null ? 0 + gl5.a.i(1, q96Var2.computeSize()) : 0;
            String str3 = this.f415556e;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iA = i17 + gl5.a.a(3, this.f415557f);
            String str4 = this.f415558g;
            if (str4 != null) {
                iA += gl5.a.j(4, str4);
            }
            return iA + gl5.a.a(5, this.f415559h) + gl5.a.h(6, this.f415560i) + gl5.a.e(7, this.f415561m);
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
        yv2 yv2Var = (yv2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    q96 q96Var3 = new q96();
                    if (bArr != null && bArr.length > 0) {
                        q96Var3.parseFrom(bArr);
                    }
                    yv2Var.f415555d = q96Var3;
                }
                return 0;
            case 2:
                yv2Var.f415556e = aVar3.k(iIntValue);
                return 0;
            case 3:
                yv2Var.f415557f = aVar3.c(iIntValue);
                return 0;
            case 4:
                yv2Var.f415558g = aVar3.k(iIntValue);
                return 0;
            case 5:
                yv2Var.f415559h = aVar3.c(iIntValue);
                return 0;
            case 6:
                yv2Var.f415560i = aVar3.i(iIntValue);
                return 0;
            case 7:
                yv2Var.f415561m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
