package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fv3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399419d;

    /* renamed from: e, reason: collision with root package name */
    public String f399420e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f399421f;

    /* renamed from: g, reason: collision with root package name */
    public String f399422g;

    /* renamed from: h, reason: collision with root package name */
    public String f399423h;

    /* renamed from: i, reason: collision with root package name */
    public d27 f399424i;

    /* renamed from: m, reason: collision with root package name */
    public String f399425m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fv3)) {
            return false;
        }
        fv3 fv3Var = (fv3) fVar;
        return oy0.f.a(Integer.valueOf(this.f399419d), Integer.valueOf(fv3Var.f399419d)) && oy0.f.a(this.f399420e, fv3Var.f399420e) && oy0.f.a(Boolean.valueOf(this.f399421f), Boolean.valueOf(fv3Var.f399421f)) && oy0.f.a(this.f399422g, fv3Var.f399422g) && oy0.f.a(this.f399423h, fv3Var.f399423h) && oy0.f.a(this.f399424i, fv3Var.f399424i) && oy0.f.a(this.f399425m, fv3Var.f399425m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399419d);
            String str = this.f399420e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f399421f);
            String str2 = this.f399422g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f399423h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            d27 d27Var = this.f399424i;
            if (d27Var != null) {
                aVar.i(6, d27Var.computeSize());
                this.f399424i.writeFields(aVar);
            }
            String str4 = this.f399425m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399419d) + 0;
            String str5 = this.f399420e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            int iA = iE + gl5.a.a(3, this.f399421f);
            String str6 = this.f399422g;
            if (str6 != null) {
                iA += gl5.a.j(4, str6);
            }
            String str7 = this.f399423h;
            if (str7 != null) {
                iA += gl5.a.j(5, str7);
            }
            d27 d27Var2 = this.f399424i;
            if (d27Var2 != null) {
                iA += gl5.a.i(6, d27Var2.computeSize());
            }
            String str8 = this.f399425m;
            return str8 != null ? iA + gl5.a.j(7, str8) : iA;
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
        fv3 fv3Var = (fv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fv3Var.f399419d = aVar3.g(iIntValue);
                return 0;
            case 2:
                fv3Var.f399420e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fv3Var.f399421f = aVar3.c(iIntValue);
                return 0;
            case 4:
                fv3Var.f399422g = aVar3.k(iIntValue);
                return 0;
            case 5:
                fv3Var.f399423h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    d27 d27Var3 = new d27();
                    if (bArr != null && bArr.length > 0) {
                        d27Var3.parseFrom(bArr);
                    }
                    fv3Var.f399424i = d27Var3;
                }
                return 0;
            case 7:
                fv3Var.f399425m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
