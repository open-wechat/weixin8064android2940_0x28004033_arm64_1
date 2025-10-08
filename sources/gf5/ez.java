package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ez extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239758d;

    /* renamed from: e, reason: collision with root package name */
    public a20 f239759e;

    /* renamed from: f, reason: collision with root package name */
    public String f239760f;

    /* renamed from: g, reason: collision with root package name */
    public String f239761g;

    /* renamed from: h, reason: collision with root package name */
    public fz f239762h;

    /* renamed from: i, reason: collision with root package name */
    public fz f239763i;

    /* renamed from: m, reason: collision with root package name */
    public i20 f239764m;

    /* renamed from: n, reason: collision with root package name */
    public l20 f239765n;

    /* renamed from: o, reason: collision with root package name */
    public mx f239766o;

    /* renamed from: p, reason: collision with root package name */
    public String f239767p;

    /* renamed from: q, reason: collision with root package name */
    public qx f239768q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean[] f239769r = new boolean[13];

    static {
        new ez();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ez parseFrom(byte[] bArr) {
        return (ez) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ez)) {
            return false;
        }
        ez ezVar = (ez) fVar;
        return oy0.f.a(this.f239758d, ezVar.f239758d) && oy0.f.a(this.f239759e, ezVar.f239759e) && oy0.f.a(this.f239760f, ezVar.f239760f) && oy0.f.a(this.f239761g, ezVar.f239761g) && oy0.f.a(this.f239762h, ezVar.f239762h) && oy0.f.a(this.f239763i, ezVar.f239763i) && oy0.f.a(this.f239764m, ezVar.f239764m) && oy0.f.a(this.f239765n, ezVar.f239765n) && oy0.f.a(this.f239766o, ezVar.f239766o) && oy0.f.a(this.f239767p, ezVar.f239767p) && oy0.f.a(this.f239768q, ezVar.f239768q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ez();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239769r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239758d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            a20 a20Var = this.f239759e;
            if (a20Var != null && zArr[2]) {
                aVar.i(2, a20Var.computeSize());
                this.f239759e.writeFields(aVar);
            }
            String str2 = this.f239760f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f239761g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            fz fzVar = this.f239762h;
            if (fzVar != null && zArr[6]) {
                aVar.i(6, fzVar.computeSize());
                this.f239762h.writeFields(aVar);
            }
            fz fzVar2 = this.f239763i;
            if (fzVar2 != null && zArr[7]) {
                aVar.i(7, fzVar2.computeSize());
                this.f239763i.writeFields(aVar);
            }
            i20 i20Var = this.f239764m;
            if (i20Var != null && zArr[8]) {
                aVar.i(8, i20Var.computeSize());
                this.f239764m.writeFields(aVar);
            }
            l20 l20Var = this.f239765n;
            if (l20Var != null && zArr[9]) {
                aVar.i(9, l20Var.computeSize());
                this.f239765n.writeFields(aVar);
            }
            mx mxVar = this.f239766o;
            if (mxVar != null && zArr[10]) {
                aVar.i(10, mxVar.computeSize());
                this.f239766o.writeFields(aVar);
            }
            String str4 = this.f239767p;
            if (str4 != null && zArr[11]) {
                aVar.j(11, str4);
            }
            qx qxVar = this.f239768q;
            if (qxVar != null && zArr[12]) {
                aVar.i(12, qxVar.computeSize());
                this.f239768q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f239758d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            a20 a20Var2 = this.f239759e;
            if (a20Var2 != null && zArr[2]) {
                iJ += gl5.a.i(2, a20Var2.computeSize());
            }
            String str6 = this.f239760f;
            if (str6 != null && zArr[3]) {
                iJ += gl5.a.j(3, str6);
            }
            String str7 = this.f239761g;
            if (str7 != null && zArr[4]) {
                iJ += gl5.a.j(4, str7);
            }
            fz fzVar3 = this.f239762h;
            if (fzVar3 != null && zArr[6]) {
                iJ += gl5.a.i(6, fzVar3.computeSize());
            }
            fz fzVar4 = this.f239763i;
            if (fzVar4 != null && zArr[7]) {
                iJ += gl5.a.i(7, fzVar4.computeSize());
            }
            i20 i20Var2 = this.f239764m;
            if (i20Var2 != null && zArr[8]) {
                iJ += gl5.a.i(8, i20Var2.computeSize());
            }
            l20 l20Var2 = this.f239765n;
            if (l20Var2 != null && zArr[9]) {
                iJ += gl5.a.i(9, l20Var2.computeSize());
            }
            mx mxVar2 = this.f239766o;
            if (mxVar2 != null && zArr[10]) {
                iJ += gl5.a.i(10, mxVar2.computeSize());
            }
            String str8 = this.f239767p;
            if (str8 != null && zArr[11]) {
                iJ += gl5.a.j(11, str8);
            }
            qx qxVar2 = this.f239768q;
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
        switch (iIntValue) {
            case 1:
                this.f239758d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    a20 a20Var3 = new a20();
                    if (bArr != null && bArr.length > 0) {
                        a20Var3.parseFrom(bArr);
                    }
                    this.f239759e = a20Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                this.f239760f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239761g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    fz fzVar5 = new fz();
                    if (bArr2 != null && bArr2.length > 0) {
                        fzVar5.parseFrom(bArr2);
                    }
                    this.f239762h = fzVar5;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    fz fzVar6 = new fz();
                    if (bArr3 != null && bArr3.length > 0) {
                        fzVar6.parseFrom(bArr3);
                    }
                    this.f239763i = fzVar6;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    i20 i20Var3 = new i20();
                    if (bArr4 != null && bArr4.length > 0) {
                        i20Var3.parseFrom(bArr4);
                    }
                    this.f239764m = i20Var3;
                }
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
                    this.f239765n = l20Var3;
                }
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    mx mxVar3 = new mx();
                    if (bArr6 != null && bArr6.length > 0) {
                        mxVar3.parseFrom(bArr6);
                    }
                    this.f239766o = mxVar3;
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f239767p = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    qx qxVar3 = new qx();
                    if (bArr7 != null && bArr7.length > 0) {
                        qxVar3.parseFrom(bArr7);
                    }
                    this.f239768q = qxVar3;
                }
                zArr[12] = true;
                return 0;
        }
    }
}
