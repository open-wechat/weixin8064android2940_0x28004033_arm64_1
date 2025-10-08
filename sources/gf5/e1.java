package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class e1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239464d;

    /* renamed from: e, reason: collision with root package name */
    public String f239465e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239466f;

    /* renamed from: g, reason: collision with root package name */
    public jx f239467g;

    /* renamed from: h, reason: collision with root package name */
    public fz f239468h;

    /* renamed from: i, reason: collision with root package name */
    public int f239469i;

    /* renamed from: m, reason: collision with root package name */
    public f1 f239470m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f239471n = new boolean[8];

    static {
        new e1();
    }

    public jx b() {
        return this.f239471n[4] ? this.f239467g : new jx();
    }

    public fz c() {
        return this.f239471n[5] ? this.f239468h : new fz();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) fVar;
        return oy0.f.a(this.f239464d, e1Var.f239464d) && oy0.f.a(this.f239465e, e1Var.f239465e) && oy0.f.a(this.f239466f, e1Var.f239466f) && oy0.f.a(this.f239467g, e1Var.f239467g) && oy0.f.a(this.f239468h, e1Var.f239468h) && oy0.f.a(Integer.valueOf(this.f239469i), Integer.valueOf(e1Var.f239469i)) && oy0.f.a(this.f239470m, e1Var.f239470m);
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public e1 parseFrom(byte[] bArr) {
        return (e1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f239471n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239464d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239465e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f239466f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            jx jxVar = this.f239467g;
            if (jxVar != null && zArr[4]) {
                aVar.i(4, jxVar.computeSize());
                this.f239467g.writeFields(aVar);
            }
            fz fzVar = this.f239468h;
            if (fzVar != null && zArr[5]) {
                aVar.i(5, fzVar.computeSize());
                this.f239468h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239469i);
            }
            f1 f1Var = this.f239470m;
            if (f1Var != null && zArr[7]) {
                aVar.i(7, f1Var.computeSize());
                this.f239470m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f239464d;
            if (str3 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str3);
            }
            String str4 = this.f239465e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239466f;
            if (gVar2 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar2);
            }
            jx jxVar2 = this.f239467g;
            if (jxVar2 != null && zArr[4]) {
                iE += gl5.a.i(4, jxVar2.computeSize());
            }
            fz fzVar2 = this.f239468h;
            if (fzVar2 != null && zArr[5]) {
                iE += gl5.a.i(5, fzVar2.computeSize());
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f239469i);
            }
            f1 f1Var2 = this.f239470m;
            return (f1Var2 == null || !zArr[7]) ? iE : iE + gl5.a.i(7, f1Var2.computeSize());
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
                this.f239464d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239465e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239466f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jx jxVar3 = new jx();
                    if (bArr != null && bArr.length > 0) {
                        jxVar3.parseFrom(bArr);
                    }
                    this.f239467g = jxVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    fz fzVar3 = new fz();
                    if (bArr2 != null && bArr2.length > 0) {
                        fzVar3.parseFrom(bArr2);
                    }
                    this.f239468h = fzVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f239469i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    f1 f1Var3 = new f1();
                    if (bArr3 != null && bArr3.length > 0) {
                        f1Var3.parseFrom(bArr3);
                    }
                    this.f239470m = f1Var3;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }

    public String v() {
        return this.f239471n[2] ? this.f239465e : "";
    }
}
