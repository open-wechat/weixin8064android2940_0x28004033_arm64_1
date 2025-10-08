package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class oz extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243184d;

    /* renamed from: e, reason: collision with root package name */
    public String f243185e;

    /* renamed from: f, reason: collision with root package name */
    public mz f243186f;

    /* renamed from: g, reason: collision with root package name */
    public nz f243187g;

    /* renamed from: h, reason: collision with root package name */
    public String f243188h;

    /* renamed from: i, reason: collision with root package name */
    public m20 f243189i;

    /* renamed from: m, reason: collision with root package name */
    public pz f243190m;

    /* renamed from: n, reason: collision with root package name */
    public String f243191n;

    /* renamed from: o, reason: collision with root package name */
    public l20 f243192o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f243193p = new boolean[10];

    static {
        new oz();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public oz parseFrom(byte[] bArr) {
        return (oz) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oz)) {
            return false;
        }
        oz ozVar = (oz) fVar;
        return oy0.f.a(Integer.valueOf(this.f243184d), Integer.valueOf(ozVar.f243184d)) && oy0.f.a(this.f243185e, ozVar.f243185e) && oy0.f.a(this.f243186f, ozVar.f243186f) && oy0.f.a(this.f243187g, ozVar.f243187g) && oy0.f.a(this.f243188h, ozVar.f243188h) && oy0.f.a(this.f243189i, ozVar.f243189i) && oy0.f.a(this.f243190m, ozVar.f243190m) && oy0.f.a(this.f243191n, ozVar.f243191n) && oy0.f.a(this.f243192o, ozVar.f243192o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new oz();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243193p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243184d);
            }
            String str = this.f243185e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            mz mzVar = this.f243186f;
            if (mzVar != null && zArr[3]) {
                aVar.i(3, mzVar.computeSize());
                this.f243186f.writeFields(aVar);
            }
            nz nzVar = this.f243187g;
            if (nzVar != null && zArr[4]) {
                aVar.i(4, nzVar.computeSize());
                this.f243187g.writeFields(aVar);
            }
            String str2 = this.f243188h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            m20 m20Var = this.f243189i;
            if (m20Var != null && zArr[6]) {
                aVar.i(6, m20Var.computeSize());
                this.f243189i.writeFields(aVar);
            }
            pz pzVar = this.f243190m;
            if (pzVar != null && zArr[7]) {
                aVar.i(7, pzVar.computeSize());
                this.f243190m.writeFields(aVar);
            }
            String str3 = this.f243191n;
            if (str3 != null && zArr[8]) {
                aVar.j(8, str3);
            }
            l20 l20Var = this.f243192o;
            if (l20Var != null && zArr[9]) {
                aVar.i(9, l20Var.computeSize());
                this.f243192o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243184d) : 0;
            String str4 = this.f243185e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            mz mzVar2 = this.f243186f;
            if (mzVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, mzVar2.computeSize());
            }
            nz nzVar2 = this.f243187g;
            if (nzVar2 != null && zArr[4]) {
                iE += gl5.a.i(4, nzVar2.computeSize());
            }
            String str5 = this.f243188h;
            if (str5 != null && zArr[5]) {
                iE += gl5.a.j(5, str5);
            }
            m20 m20Var2 = this.f243189i;
            if (m20Var2 != null && zArr[6]) {
                iE += gl5.a.i(6, m20Var2.computeSize());
            }
            pz pzVar2 = this.f243190m;
            if (pzVar2 != null && zArr[7]) {
                iE += gl5.a.i(7, pzVar2.computeSize());
            }
            String str6 = this.f243191n;
            if (str6 != null && zArr[8]) {
                iE += gl5.a.j(8, str6);
            }
            l20 l20Var2 = this.f243192o;
            return (l20Var2 == null || !zArr[9]) ? iE : iE + gl5.a.i(9, l20Var2.computeSize());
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
                this.f243184d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f243185e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    mz mzVar3 = new mz();
                    if (bArr != null && bArr.length > 0) {
                        mzVar3.parseFrom(bArr);
                    }
                    this.f243186f = mzVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    nz nzVar3 = new nz();
                    if (bArr2 != null && bArr2.length > 0) {
                        nzVar3.parseFrom(bArr2);
                    }
                    this.f243187g = nzVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f243188h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    m20 m20Var3 = new m20();
                    if (bArr3 != null && bArr3.length > 0) {
                        m20Var3.parseFrom(bArr3);
                    }
                    this.f243189i = m20Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    pz pzVar3 = new pz();
                    if (bArr4 != null && bArr4.length > 0) {
                        pzVar3.parseFrom(bArr4);
                    }
                    this.f243190m = pzVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f243191n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    l20 l20Var3 = new l20();
                    if (bArr5 != null && bArr5.length > 0) {
                        l20Var3.parseFrom(bArr5);
                    }
                    this.f243192o = l20Var3;
                }
                zArr[9] = true;
                return 0;
            default:
                return -1;
        }
    }
}
