package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l93 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403860d;

    /* renamed from: e, reason: collision with root package name */
    public String f403861e;

    /* renamed from: f, reason: collision with root package name */
    public int f403862f;

    /* renamed from: g, reason: collision with root package name */
    public int f403863g;

    /* renamed from: h, reason: collision with root package name */
    public ir f403864h;

    /* renamed from: i, reason: collision with root package name */
    public mr f403865i;

    /* renamed from: m, reason: collision with root package name */
    public fr f403866m;

    /* renamed from: n, reason: collision with root package name */
    public String f403867n;

    /* renamed from: o, reason: collision with root package name */
    public int f403868o;

    /* renamed from: p, reason: collision with root package name */
    public int f403869p;

    /* renamed from: q, reason: collision with root package name */
    public zr f403870q;

    /* renamed from: r, reason: collision with root package name */
    public lr f403871r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l93)) {
            return false;
        }
        l93 l93Var = (l93) fVar;
        return oy0.f.a(this.BaseResponse, l93Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f403860d), Integer.valueOf(l93Var.f403860d)) && oy0.f.a(this.f403861e, l93Var.f403861e) && oy0.f.a(Integer.valueOf(this.f403862f), Integer.valueOf(l93Var.f403862f)) && oy0.f.a(Integer.valueOf(this.f403863g), Integer.valueOf(l93Var.f403863g)) && oy0.f.a(this.f403864h, l93Var.f403864h) && oy0.f.a(this.f403865i, l93Var.f403865i) && oy0.f.a(this.f403866m, l93Var.f403866m) && oy0.f.a(this.f403867n, l93Var.f403867n) && oy0.f.a(Integer.valueOf(this.f403868o), Integer.valueOf(l93Var.f403868o)) && oy0.f.a(Integer.valueOf(this.f403869p), Integer.valueOf(l93Var.f403869p)) && oy0.f.a(this.f403870q, l93Var.f403870q) && oy0.f.a(this.f403871r, l93Var.f403871r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f403860d);
            String str = this.f403861e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f403862f);
            aVar.e(5, this.f403863g);
            ir irVar = this.f403864h;
            if (irVar != null) {
                aVar.i(6, irVar.computeSize());
                this.f403864h.writeFields(aVar);
            }
            mr mrVar = this.f403865i;
            if (mrVar != null) {
                aVar.i(7, mrVar.computeSize());
                this.f403865i.writeFields(aVar);
            }
            fr frVar = this.f403866m;
            if (frVar != null) {
                aVar.i(8, frVar.computeSize());
                this.f403866m.writeFields(aVar);
            }
            String str2 = this.f403867n;
            if (str2 != null) {
                aVar.j(10, str2);
            }
            aVar.e(11, this.f403868o);
            aVar.e(12, this.f403869p);
            zr zrVar = this.f403870q;
            if (zrVar != null) {
                aVar.i(13, zrVar.computeSize());
                this.f403870q.writeFields(aVar);
            }
            lr lrVar = this.f403871r;
            if (lrVar == null) {
                return 0;
            }
            aVar.i(14, lrVar.computeSize());
            this.f403871r.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403860d);
            String str3 = this.f403861e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f403862f) + gl5.a.e(5, this.f403863g);
            ir irVar2 = this.f403864h;
            if (irVar2 != null) {
                iE += gl5.a.i(6, irVar2.computeSize());
            }
            mr mrVar2 = this.f403865i;
            if (mrVar2 != null) {
                iE += gl5.a.i(7, mrVar2.computeSize());
            }
            fr frVar2 = this.f403866m;
            if (frVar2 != null) {
                iE += gl5.a.i(8, frVar2.computeSize());
            }
            String str4 = this.f403867n;
            if (str4 != null) {
                iE += gl5.a.j(10, str4);
            }
            int iE2 = iE + gl5.a.e(11, this.f403868o) + gl5.a.e(12, this.f403869p);
            zr zrVar2 = this.f403870q;
            if (zrVar2 != null) {
                iE2 += gl5.a.i(13, zrVar2.computeSize());
            }
            lr lrVar2 = this.f403871r;
            return lrVar2 != null ? iE2 + gl5.a.i(14, lrVar2.computeSize()) : iE2;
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
        l93 l93Var = (l93) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    l93Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                l93Var.f403860d = aVar3.g(iIntValue);
                return 0;
            case 3:
                l93Var.f403861e = aVar3.k(iIntValue);
                return 0;
            case 4:
                l93Var.f403862f = aVar3.g(iIntValue);
                return 0;
            case 5:
                l93Var.f403863g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ir irVar3 = new ir();
                    if (bArr2 != null && bArr2.length > 0) {
                        irVar3.parseFrom(bArr2);
                    }
                    l93Var.f403864h = irVar3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    mr mrVar3 = new mr();
                    if (bArr3 != null && bArr3.length > 0) {
                        mrVar3.parseFrom(bArr3);
                    }
                    l93Var.f403865i = mrVar3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    fr frVar3 = new fr();
                    if (bArr4 != null && bArr4.length > 0) {
                        frVar3.parseFrom(bArr4);
                    }
                    l93Var.f403866m = frVar3;
                }
                return 0;
            case 9:
            default:
                return -1;
            case 10:
                l93Var.f403867n = aVar3.k(iIntValue);
                return 0;
            case 11:
                l93Var.f403868o = aVar3.g(iIntValue);
                return 0;
            case 12:
                l93Var.f403869p = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    zr zrVar3 = new zr();
                    if (bArr5 != null && bArr5.length > 0) {
                        zrVar3.parseFrom(bArr5);
                    }
                    l93Var.f403870q = zrVar3;
                }
                return 0;
            case 14:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    lr lrVar3 = new lr();
                    if (bArr6 != null && bArr6.length > 0) {
                        lrVar3.parseFrom(bArr6);
                    }
                    l93Var.f403871r = lrVar3;
                }
                return 0;
        }
    }
}
