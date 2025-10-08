package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class v20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f245208d;

    /* renamed from: e */
    public String f245209e;

    /* renamed from: f */
    public jx f245210f;

    /* renamed from: g */
    public ay f245211g;

    /* renamed from: h */
    public String f245212h;

    /* renamed from: i */
    public final boolean[] f245213i = new boolean[6];

    static {
        new v20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public v20 parseFrom(byte[] bArr) {
        return (v20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v20)) {
            return false;
        }
        v20 v20Var = (v20) fVar;
        return oy0.f.a(Integer.valueOf(this.f245208d), Integer.valueOf(v20Var.f245208d)) && oy0.f.a(this.f245209e, v20Var.f245209e) && oy0.f.a(this.f245210f, v20Var.f245210f) && oy0.f.a(this.f245211g, v20Var.f245211g) && oy0.f.a(this.f245212h, v20Var.f245212h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new v20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245213i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245208d);
            }
            String str = this.f245209e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            jx jxVar = this.f245210f;
            if (jxVar != null && zArr[3]) {
                aVar.i(3, jxVar.computeSize());
                this.f245210f.writeFields(aVar);
            }
            ay ayVar = this.f245211g;
            if (ayVar != null && zArr[4]) {
                aVar.i(4, ayVar.computeSize());
                this.f245211g.writeFields(aVar);
            }
            String str2 = this.f245212h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245208d) : 0;
            String str3 = this.f245209e;
            if (str3 != null && zArr[2]) {
                iE += gl5.a.j(2, str3);
            }
            jx jxVar2 = this.f245210f;
            if (jxVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, jxVar2.computeSize());
            }
            ay ayVar2 = this.f245211g;
            if (ayVar2 != null && zArr[4]) {
                iE += gl5.a.i(4, ayVar2.computeSize());
            }
            String str4 = this.f245212h;
            return (str4 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str4);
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
        if (iIntValue == 1) {
            this.f245208d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245209e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                jx jxVar3 = new jx();
                if (bArr != null && bArr.length > 0) {
                    jxVar3.parseFrom(bArr);
                }
                this.f245210f = jxVar3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            this.f245212h = aVar3.k(iIntValue);
            zArr[5] = true;
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ay ayVar3 = new ay();
            if (bArr2 != null && bArr2.length > 0) {
                ayVar3.parseFrom(bArr2);
            }
            this.f245211g = ayVar3;
        }
        zArr[4] = true;
        return 0;
    }
}
