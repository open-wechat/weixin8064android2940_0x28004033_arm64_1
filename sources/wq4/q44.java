package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class q44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f407997d;

    /* renamed from: e */
    public String f407998e;

    /* renamed from: f */
    public String f407999f;

    /* renamed from: g */
    public String f408000g;

    /* renamed from: h */
    public LinkedList f408001h = new LinkedList();

    /* renamed from: i */
    public p44 f408002i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q44)) {
            return false;
        }
        q44 q44Var = (q44) fVar;
        return oy0.f.a(Integer.valueOf(this.f407997d), Integer.valueOf(q44Var.f407997d)) && oy0.f.a(this.f407998e, q44Var.f407998e) && oy0.f.a(this.f407999f, q44Var.f407999f) && oy0.f.a(this.f408000g, q44Var.f408000g) && oy0.f.a(this.f408001h, q44Var.f408001h) && oy0.f.a(this.f408002i, q44Var.f408002i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407997d);
            String str = this.f407998e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f407999f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f408000g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.g(5, 2, this.f408001h);
            p44 p44Var = this.f408002i;
            if (p44Var != null) {
                aVar.i(6, p44Var.computeSize());
                this.f408002i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407997d) + 0;
            String str4 = this.f407998e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f407999f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f408000g;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            int iG = iE + gl5.a.g(5, 2, this.f408001h);
            p44 p44Var2 = this.f408002i;
            return p44Var2 != null ? iG + gl5.a.i(6, p44Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408001h.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        q44 q44Var = (q44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                q44Var.f407997d = aVar3.g(iIntValue);
                return 0;
            case 2:
                q44Var.f407998e = aVar3.k(iIntValue);
                return 0;
            case 3:
                q44Var.f407999f = aVar3.k(iIntValue);
                return 0;
            case 4:
                q44Var.f408000g = aVar3.k(iIntValue);
                return 0;
            case 5:
                q44Var.f408001h.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    p44 p44Var3 = new p44();
                    if (bArr2 != null && bArr2.length > 0) {
                        p44Var3.parseFrom(bArr2);
                    }
                    q44Var.f408002i = p44Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
