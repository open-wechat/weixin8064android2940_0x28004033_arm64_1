package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class kb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: q */
    public static final kb0 f241598q = new kb0();

    /* renamed from: d */
    public fz f241599d;

    /* renamed from: e */
    public String f241600e;

    /* renamed from: f */
    public dc0 f241601f;

    /* renamed from: g */
    public cc0 f241602g;

    /* renamed from: h */
    public String f241603h;

    /* renamed from: i */
    public int f241604i;

    /* renamed from: m */
    public mx f241605m;

    /* renamed from: n */
    public String f241606n;

    /* renamed from: o */
    public qx f241607o;

    /* renamed from: p */
    public final boolean[] f241608p = new boolean[13];

    public String b() {
        return this.f241608p[2] ? this.f241600e : "";
    }

    public cc0 c() {
        return this.f241608p[7] ? this.f241602g : new cc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kb0)) {
            return false;
        }
        kb0 kb0Var = (kb0) fVar;
        return oy0.f.a(this.f241599d, kb0Var.f241599d) && oy0.f.a(this.f241600e, kb0Var.f241600e) && oy0.f.a(this.f241601f, kb0Var.f241601f) && oy0.f.a(this.f241602g, kb0Var.f241602g) && oy0.f.a(this.f241603h, kb0Var.f241603h) && oy0.f.a(Integer.valueOf(this.f241604i), Integer.valueOf(kb0Var.f241604i)) && oy0.f.a(this.f241605m, kb0Var.f241605m) && oy0.f.a(this.f241606n, kb0Var.f241606n) && oy0.f.a(this.f241607o, kb0Var.f241607o);
    }

    public fz d() {
        return this.f241608p[1] ? this.f241599d : new fz();
    }

    public dc0 e() {
        return this.f241608p[4] ? this.f241601f : new dc0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: f */
    public kb0 parseFrom(byte[] bArr) {
        return (kb0) super.parseFrom(bArr);
    }

    public kb0 g(String str) {
        this.f241600e = str;
        this.f241608p[2] = true;
        return this;
    }

    public kb0 i(cc0 cc0Var) {
        this.f241602g = cc0Var;
        this.f241608p[7] = true;
        return this;
    }

    public kb0 j(fz fzVar) {
        this.f241599d = fzVar;
        this.f241608p[1] = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new kb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f241608p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            fz fzVar = this.f241599d;
            if (fzVar != null && zArr[1]) {
                aVar.i(1, fzVar.computeSize());
                this.f241599d.writeFields(aVar);
            }
            String str = this.f241600e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            dc0 dc0Var = this.f241601f;
            if (dc0Var != null && zArr[4]) {
                aVar.i(4, dc0Var.computeSize());
                this.f241601f.writeFields(aVar);
            }
            cc0 cc0Var = this.f241602g;
            if (cc0Var != null && zArr[7]) {
                aVar.i(7, cc0Var.computeSize());
                this.f241602g.writeFields(aVar);
            }
            String str2 = this.f241603h;
            if (str2 != null && zArr[8]) {
                aVar.j(8, str2);
            }
            if (zArr[9]) {
                aVar.e(9, this.f241604i);
            }
            mx mxVar = this.f241605m;
            if (mxVar != null && zArr[10]) {
                aVar.i(10, mxVar.computeSize());
                this.f241605m.writeFields(aVar);
            }
            String str3 = this.f241606n;
            if (str3 != null && zArr[11]) {
                aVar.j(11, str3);
            }
            qx qxVar = this.f241607o;
            if (qxVar != null && zArr[12]) {
                aVar.i(12, qxVar.computeSize());
                this.f241607o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            fz fzVar2 = this.f241599d;
            if (fzVar2 != null && zArr[1]) {
                iJ = 0 + gl5.a.i(1, fzVar2.computeSize());
            }
            String str4 = this.f241600e;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            dc0 dc0Var2 = this.f241601f;
            if (dc0Var2 != null && zArr[4]) {
                iJ += gl5.a.i(4, dc0Var2.computeSize());
            }
            cc0 cc0Var2 = this.f241602g;
            if (cc0Var2 != null && zArr[7]) {
                iJ += gl5.a.i(7, cc0Var2.computeSize());
            }
            String str5 = this.f241603h;
            if (str5 != null && zArr[8]) {
                iJ += gl5.a.j(8, str5);
            }
            if (zArr[9]) {
                iJ += gl5.a.e(9, this.f241604i);
            }
            mx mxVar2 = this.f241605m;
            if (mxVar2 != null && zArr[10]) {
                iJ += gl5.a.i(10, mxVar2.computeSize());
            }
            String str6 = this.f241606n;
            if (str6 != null && zArr[11]) {
                iJ += gl5.a.j(11, str6);
            }
            qx qxVar2 = this.f241607o;
            return (qxVar2 == null || !zArr[12]) ? iJ : iJ + gl5.a.i(12, qxVar2.computeSize());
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                fz fzVar3 = new fz();
                if (bArr != null && bArr.length > 0) {
                    fzVar3.parseFrom(bArr);
                }
                this.f241599d = fzVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241600e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                dc0 dc0Var3 = new dc0();
                if (bArr2 != null && bArr2.length > 0) {
                    dc0Var3.parseFrom(bArr2);
                }
                this.f241601f = dc0Var3;
            }
            zArr[4] = true;
            return 0;
        }
        switch (iIntValue) {
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    cc0 cc0Var3 = new cc0();
                    if (bArr3 != null && bArr3.length > 0) {
                        cc0Var3.parseFrom(bArr3);
                    }
                    this.f241602g = cc0Var3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f241603h = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241604i = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    mx mxVar3 = new mx();
                    if (bArr4 != null && bArr4.length > 0) {
                        mxVar3.parseFrom(bArr4);
                    }
                    this.f241605m = mxVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f241606n = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    qx qxVar3 = new qx();
                    if (bArr5 != null && bArr5.length > 0) {
                        qxVar3.parseFrom(bArr5);
                    }
                    this.f241607o = qxVar3;
                }
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }
}
