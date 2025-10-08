package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class gl3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f400019d;

    /* renamed from: e */
    public String f400020e;

    /* renamed from: f */
    public String f400021f;

    /* renamed from: g */
    public boolean f400022g;

    /* renamed from: h */
    public int f400023h;

    /* renamed from: i */
    public fl3 f400024i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gl3)) {
            return false;
        }
        gl3 gl3Var = (gl3) fVar;
        return oy0.f.a(this.f400019d, gl3Var.f400019d) && oy0.f.a(this.f400020e, gl3Var.f400020e) && oy0.f.a(this.f400021f, gl3Var.f400021f) && oy0.f.a(Boolean.valueOf(this.f400022g), Boolean.valueOf(gl3Var.f400022g)) && oy0.f.a(Integer.valueOf(this.f400023h), Integer.valueOf(gl3Var.f400023h)) && oy0.f.a(this.f400024i, gl3Var.f400024i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400019d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400020e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400021f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.a(4, this.f400022g);
            aVar.e(5, this.f400023h);
            fl3 fl3Var = this.f400024i;
            if (fl3Var != null) {
                aVar.i(6, fl3Var.computeSize());
                this.f400024i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f400019d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f400020e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f400021f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            int iA = iJ + gl5.a.a(4, this.f400022g) + gl5.a.e(5, this.f400023h);
            fl3 fl3Var2 = this.f400024i;
            return fl3Var2 != null ? iA + gl5.a.i(6, fl3Var2.computeSize()) : iA;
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
        gl3 gl3Var = (gl3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gl3Var.f400019d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gl3Var.f400020e = aVar3.k(iIntValue);
                return 0;
            case 3:
                gl3Var.f400021f = aVar3.k(iIntValue);
                return 0;
            case 4:
                gl3Var.f400022g = aVar3.c(iIntValue);
                return 0;
            case 5:
                gl3Var.f400023h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fl3 fl3Var3 = new fl3();
                    if (bArr != null && bArr.length > 0) {
                        fl3Var3.parseFrom(bArr);
                    }
                    gl3Var.f400024i = fl3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
